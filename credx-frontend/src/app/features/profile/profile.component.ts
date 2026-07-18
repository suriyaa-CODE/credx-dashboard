import { Component, OnInit, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { ProfileService } from '../../core/services/profile.service';
import { StudentProfile } from '../../shared/models/student-profile.model';
import { firstValueFrom } from 'rxjs';

@Component({
  selector: 'app-profile',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './profile.component.html',
  styleUrls: ['./profile.component.css']
})
export class ProfileComponent implements OnInit {
  private authService = inject(AuthService);
  private profileService = inject(ProfileService);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  profile: StudentProfile = {
    uid: '',
    name: '',
    email: '',
    skills: [],
    gpa: 0,
    workAuthorization: '',
    preferredLocations: [],
    preferredWorkMode: 'Hybrid'
  };

  newSkill = '';
  isSaving = false;
  saveSuccess = false;
  isLoading = true;

  locations = ['Bangalore', 'Hyderabad', 'Pune', 'Chennai', 'Mumbai', 'Delhi NCR', 'Remote'];

  async ngOnInit() {
    const user = this.authService.getCurrentUser();
    if (!user) {
      this.router.navigate(['/login']);
      return;
    }

    try {
      this.profile = await firstValueFrom(this.profileService.getProfile(user.uid)) as StudentProfile;
    } catch (error) {
      // Profile might not exist yet, use default with user info
      this.profile.uid = user.uid;
      this.profile.email = user.email || '';
    } finally {
      this.isLoading = false;
      this.cdr.detectChanges();
    }
  }

  addSkill() {
    if (this.newSkill.trim() && !this.profile.skills.includes(this.newSkill.trim())) {
      this.profile.skills.push(this.newSkill.trim());
      this.newSkill = '';
    }
  }

  removeSkill(index: number) {
    this.profile.skills.splice(index, 1);
  }

  toggleLocation(location: string) {
    const index = this.profile.preferredLocations.indexOf(location);
    if (index > -1) {
      this.profile.preferredLocations.splice(index, 1);
    } else {
      this.profile.preferredLocations.push(location);
    }
  }

  async saveProfile() {
    this.isSaving = true;
    this.saveSuccess = false;
    this.cdr.detectChanges();
    
    try {
      await firstValueFrom(this.profileService.saveProfile(this.profile) as any);
      this.saveSuccess = true;
      this.cdr.detectChanges();
      setTimeout(() => {
        this.saveSuccess = false;
        this.cdr.detectChanges();
      }, 3000);
    } catch (error: any) {
      console.error('Failed to save profile', error);
      alert('Failed to save profile. Error: ' + (error.message || 'Unknown error. Check console.'));
    } finally {
      this.isSaving = false;
      this.cdr.detectChanges();
    }
  }
}
