import { JobPosting } from './job-posting.model';

export interface MatchResult {
  jobId: string;
  studentId: string;
  matchScore: number;
  matchBreakdown: Record<string, number>;
  job: JobPosting;
}
