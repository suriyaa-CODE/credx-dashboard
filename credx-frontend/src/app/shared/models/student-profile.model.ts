export interface StudentProfile {
  uid: string;
  name: string;
  email: string;
  skills: string[];
  gpa: number;
  workAuthorization: string;
  resumeUrl?: string;
  preferredLocations: string[];
  preferredWorkMode: string;
}
