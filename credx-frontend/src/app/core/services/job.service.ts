import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { JobPosting } from '../../shared/models/job-posting.model';

@Injectable({
  providedIn: 'root'
})
export class JobService {
  private http = inject(HttpClient);

  getJobs(): Observable<JobPosting[]> {
    return this.http.get<JobPosting[]>('/api/jobs');
  }

  getJob(id: string): Observable<JobPosting> {
    return this.http.get<JobPosting>(`/api/jobs/${id}`);
  }
}
