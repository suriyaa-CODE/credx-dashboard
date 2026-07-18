import { Component, OnInit, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { MatchService } from '../../core/services/match.service';
import { AuthService } from '../../core/services/auth.service';
import { ProfileService } from '../../core/services/profile.service';
import { MatchResult } from '../../shared/models/match-result.model';
import { JobCardComponent } from '../../shared/components/job-card/job-card.component';
import { FilterBarComponent } from '../../shared/components/filter-bar/filter-bar.component';
import { firstValueFrom } from 'rxjs';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule, JobCardComponent, FilterBarComponent],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  private authService = inject(AuthService);
  private matchService = inject(MatchService);
  private profileService = inject(ProfileService);
  private cdr = inject(ChangeDetectorRef);

  matches: MatchResult[] = [];
  filteredMatches: MatchResult[] = [];
  isLoading = true;
  hasProfile = true;
  userName = 'User';

  totalMatches = 0;
  bestScore = 0;
  averageScore = 0;

  async ngOnInit() {
    const user = this.authService.getCurrentUser();
    if (!user) {
      this.isLoading = false;
      this.cdr.detectChanges();
      return;
    }

    // Try to load profile name
    try {
      const profile = await firstValueFrom(this.profileService.getProfile(user.uid)) as any;
      this.userName = profile?.name || 'User';
    } catch (e) {
      console.warn('No profile found, please set up your profile first');
      this.userName = user.email?.split('@')[0] || 'User';
      this.hasProfile = false;
    }

    // Try to load matches
    try {
      this.matches = await firstValueFrom(this.matchService.getMatches(user.uid)) as MatchResult[];
      this.filteredMatches = [...this.matches];
      this.calculateStats();
    } catch (e) {
      console.warn('No matches yet. Fill in your profile to see job matches.');
      this.matches = [];
      this.filteredMatches = [];
    }

    this.isLoading = false;
    this.cdr.detectChanges();
  }

  calculateStats() {
    this.totalMatches = this.matches.length;
    if (this.totalMatches > 0) {
      this.bestScore = Math.max(...this.matches.map(m => m.matchScore));
      const sum = this.matches.reduce((acc, m) => acc + m.matchScore, 0);
      this.averageScore = Math.round(sum / this.totalMatches);
    }
  }

  applyFilters(filters: any) {
    let result = [...this.matches];

    if (filters.searchTerm) {
      const term = filters.searchTerm.toLowerCase();
      result = result.filter(m => 
        m.job.title.toLowerCase().includes(term) || 
        m.job.company.toLowerCase().includes(term) ||
        m.job.requiredSkills.some((s: string) => s.toLowerCase().includes(term))
      );
    }

    if (filters.workMode && filters.workMode !== 'All') {
      result = result.filter(m => m.job.workMode === filters.workMode);
    }

    if (filters.location && filters.location !== 'All') {
      result = result.filter(m => m.job.location === filters.location);
    }

    if (filters.visaSponsorshipOnly) {
      result = result.filter(m => m.job.visaSponsorshipAvailable);
    }

    if (filters.sortBy === 'score') {
      result.sort((a, b) => b.matchScore - a.matchScore);
    } else if (filters.sortBy === 'date') {
      result.sort((a, b) => new Date(b.job.postedDate).getTime() - new Date(a.job.postedDate).getTime());
    } else if (filters.sortBy === 'company') {
      result.sort((a, b) => a.job.company.localeCompare(b.job.company));
    }

    this.filteredMatches = result;
  }
}
