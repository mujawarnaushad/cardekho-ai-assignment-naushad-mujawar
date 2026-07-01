import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { RecommendationResponse } from '../../models/car.model';

@Component({
  selector: 'app-compare',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './compare.component.html',
  styleUrl: './compare.component.css'
})
export class CompareComponent implements OnInit {
  recommendations: RecommendationResponse[] = [];

  constructor(private apiService: ApiService) {}

  ngOnInit() {
    this.apiService.currentRecommendations$.subscribe(recs => {
      this.recommendations = recs;
    });
  }
}
