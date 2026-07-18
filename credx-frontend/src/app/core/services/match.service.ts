import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MatchResult } from '../../shared/models/match-result.model';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class MatchService {
  private http = inject(HttpClient);
  private apiUrl = environment.apiUrl + '/matches';

  getMatches(uid: string): Observable<MatchResult[]> {
    return this.http.get<MatchResult[]>(`${this.apiUrl}/${uid}`);
  }
}
