import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { StudentProfile } from '../../shared/models/student-profile.model';

@Injectable({
  providedIn: 'root'
})
export class ProfileService {
  private http = inject(HttpClient);

  getProfile(uid: string): Observable<StudentProfile> {
    return this.http.get<StudentProfile>(`/api/profiles/${uid}`);
  }

  saveProfile(profile: StudentProfile): Observable<string> {
    return this.http.post(`/api/profiles`, profile, { responseType: 'text' });
  }
}
