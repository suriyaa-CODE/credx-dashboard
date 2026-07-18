import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { MatchService } from '../../core/services/match.service';
import { AuthService } from '../../core/services/auth.service';
import { MatchResult } from '../../shared/models/match-result.model';
import { MatchGaugeComponent } from '../../shared/components/match-gauge/match-gauge.component';
import { firstValueFrom } from 'rxjs';

@Component({
  selector: 'app-job-detail',
  standalone: true,
  imports: [CommonModule, RouterModule, MatchGaugeComponent],
  templateUrl: './job-detail.component.html',
  styleUrls: ['./job-detail.component.css']
})
export class JobDetailComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private matchService = inject(MatchService);
  private authService = inject(AuthService);

  match?: MatchResult;
  isLoading = true;

  // For iteration in template
  breakdownKeys: string[] = [];

  async ngOnInit() {
    const jobId = this.route.snapshot.paramMap.get('id');
    
    this.authService.user$.subscribe(async (user: any) => {
      if (user && jobId) {
        try {
          const matches = await firstValueFrom(this.matchService.getMatches(user.uid)) as MatchResult[];
          this.match = matches.find((m: MatchResult) => m.job.id === jobId);
          if (this.match) {
            this.breakdownKeys = Object.keys(this.match.matchBreakdown);
          }
        } catch (error) {
          console.error('Failed to load job details', error);
        } finally {
          this.isLoading = false;
        }
      }
    });
  }

  getFactorColor(score: number): string {
    if (score >= 70) return '#22c55e'; // green
    if (score >= 40) return '#eab308'; // yellow
    return '#ef4444'; // red
  }

  isMatchingSkill(skill: string): boolean {
    // Basic mock implementation: in reality, would compare against user profile skills
    // For demo purposes, we randomly highlight skills if match score is high
    return Math.random() < ((this.match?.matchScore || 0) / 100);
  }
}
