export interface JobPosting {
  id: string;
  title: string;
  company: string;
  description: string;
  requiredSkills: string[];
  location: string;
  workMode: string;
  minGpa: number;
  visaSponsorshipAvailable: boolean;
  salary: string;
  postedDate: string;
}
