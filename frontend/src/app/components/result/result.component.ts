import { Component, OnInit, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { RecommendationResponse } from '../../models/car.model';
import { CompareComponent } from '../compare/compare.component';

@Component({
  selector: 'app-result',
  standalone: true,
  imports: [CommonModule, RouterLink, CompareComponent],
  templateUrl: './result.component.html',
  styleUrl: './result.component.css'
})
export class ResultComponent implements OnInit {
  @Output() restart = new EventEmitter<void>();
  recommendations: RecommendationResponse[] = [];

  constructor(private apiService: ApiService, private router: Router) {}

  ngOnInit() {
    this.apiService.currentRecommendations$.subscribe(recs => {
      this.recommendations = recs;
      if (this.recommendations.length === 0) {
        // Optional: redirect to quiz if no data
        // this.router.navigate(['/quiz']);
      }
    });
  }

  compare() {
    this.router.navigate(['/compare']);
  }

  selectRecommendation(rec: RecommendationResponse) {
    const index = this.recommendations.findIndex(r => r === rec);
    if (index > -1) {
      // Swap with the top recommendation
      const temp = this.recommendations[0];
      this.recommendations[0] = this.recommendations[index];
      this.recommendations[index] = temp;
      
      // Scroll to the header smoothly so the user sees the details without going to the very top
      const header = document.querySelector('.header');
      if (header) {
        header.scrollIntoView({ behavior: 'smooth', block: 'start' });
      } else {
        window.scrollTo({ top: 0, behavior: 'smooth' });
      }
    }
  }

  getCategoryIcon(bodyType: string): string {
    const type = bodyType?.toLowerCase() || '';
    if (type.includes('suv')) return '🚙';
    if (type.includes('hatchback')) return '🚗';
    if (type.includes('sedan')) return '🚕';
    if (type.includes('truck') || type.includes('pickup')) return '🛻';
    return '🚘';
  }

  onRestart() {
    this.restart.emit();
  }
}
