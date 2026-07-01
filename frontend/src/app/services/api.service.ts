import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, BehaviorSubject } from 'rxjs';
import { Car, RecommendationRequest, RecommendationResponse } from '../models/car.model';

@Injectable({
  providedIn: 'root'
})
export class ApiService {
  private apiUrl = 'http://localhost:8080/api';

  private currentRecommendationsSource = new BehaviorSubject<RecommendationResponse[]>([]);
  currentRecommendations$ = this.currentRecommendationsSource.asObservable();

  constructor(private http: HttpClient) { }

  getRecommendations(request: RecommendationRequest): Observable<RecommendationResponse[]> {
    return this.http.post<RecommendationResponse[]>(`${this.apiUrl}/recommend`, request);
  }

  setRecommendations(recommendations: RecommendationResponse[]) {
    this.currentRecommendationsSource.next(recommendations);
  }
}
