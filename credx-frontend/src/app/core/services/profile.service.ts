import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { StudentProfile } from '../../shared/models/student-profile.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class ProfileService {
  private http = inject(HttpClient);
  private apiUrl = environment.apiUrl + '/profiles';

  getProfile(uid: string): Observable<StudentProfile> {
    return this.http.get<StudentProfile>(`${this.apiUrl}/${uid}`);
  }

  saveProfile(profile: StudentProfile): Observable<string> {
    return this.http.post(this.apiUrl, profile, { responseType: 'text' });
  }
}
