import { Component, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule, Router } from '@angular/router';
import { Auth, createUserWithEmailAndPassword } from '@angular/fire/auth';
import { ProfileService } from '../../../core/services/profile.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.css']
})
export class RegisterComponent {
  private auth = inject(Auth);
  private profileService = inject(ProfileService);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  name = '';
  email = '';
  password = '';
  confirmPassword = '';
  errorMessage = '';
  isLoading = false;

  onRegister() {
    if (!this.name || !this.email || !this.password || !this.confirmPassword) {
      this.errorMessage = 'Please fill in all fields';
      return;
    }

    if (this.password.length < 6) {
      this.errorMessage = 'Password must be at least 6 characters';
      return;
    }

    if (this.password !== this.confirmPassword) {
      this.errorMessage = 'Passwords do not match';
      return;
    }

    this.isLoading = true;
    this.errorMessage = '';
    this.cdr.detectChanges();
    
    createUserWithEmailAndPassword(this.auth, this.email, this.password)
      .then((userCredential) => {
        console.log('Registration success:', userCredential.user.email);
        
        // Fire-and-forget profile save
        if (userCredential.user) {
          this.profileService.saveProfile({
            uid: userCredential.user.uid,
            name: this.name,
            email: this.email,
            skills: [],
            gpa: 0,
            workAuthorization: '',
            preferredLocations: [],
            preferredWorkMode: 'Hybrid'
          }).subscribe({
            next: () => console.log('Profile saved'),
            error: (err) => console.warn('Profile save skipped:', err)
          });
        }

        this.router.navigate(['/profile']);
        this.cdr.detectChanges();
      })
      .catch((error) => {
        console.error('Register error:', error.code, error.message);
        this.isLoading = false;
        this.errorMessage = this.getErrorMessage(error.code);
        this.cdr.detectChanges();
      });
  }

  private getErrorMessage(code: string): string {
    switch (code) {
      case 'auth/email-already-in-use':
        return 'Email already registered. Go to Login instead.';
      case 'auth/weak-password':
        return 'Password too weak. Use at least 6 characters.';
      case 'auth/invalid-email':
        return 'Please enter a valid email address.';
      case 'auth/invalid-api-key':
        return 'Firebase API key is invalid.';
      default:
        return `Registration failed: ${code}`;
    }
  }
}
