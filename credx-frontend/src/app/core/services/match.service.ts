import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MatchResult } from '../../shared/models/match-result.model';

@Injectable({
  providedIn: 'root'
})
export class MatchService {
  private http = inject(HttpClient);

  getMatches(uid: string): Observable<MatchResult[]> {
    return this.http.get<MatchResult[]>(`/api/matches/${uid}`);
  }
}
