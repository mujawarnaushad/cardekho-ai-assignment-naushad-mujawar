import { Component, OnInit, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ApiService } from '../../services/api.service';
import { RecommendationRequest } from '../../models/car.model';

@Component({
  selector: 'app-quiz',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './quiz.component.html',
  styleUrl: './quiz.component.css'
})
export class QuizComponent implements OnInit {
  @Output() quizCompleted = new EventEmitter<void>();

  request: RecommendationRequest = {
    budget: 1500000,
    fuel: 'PETROL',
    priority: 'MILEAGE',
    usage: 'City Driving',
    members: 2
  };
  isLoading = false;
  currentStep = 1;
  totalSteps = 5;

  constructor(private apiService: ApiService, private router: Router) {}

  ngOnInit() {
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  nextStep() {
    if (this.currentStep < this.totalSteps) {
      this.currentStep++;
      // We don't want to scroll to top of window, maybe scroll to top of quiz-section?
      // window.scrollTo({ top: 0, behavior: 'smooth' });
    }
  }

  prevStep() {
    if (this.currentStep > 1) {
      this.currentStep--;
      // window.scrollTo({ top: 0, behavior: 'smooth' });
    }
  }

  selectOptionAndNext(delay: number = 400) {
    setTimeout(() => {
      this.nextStep();
    }, delay);
  }



  onSubmit() {
    this.isLoading = true;
    this.apiService.getRecommendations(this.request).subscribe({
      next: (res) => {
        this.apiService.setRecommendations(res);
        this.isLoading = false;
        this.quizCompleted.emit();
      },
      error: (err) => {
        console.error(err);
        this.isLoading = false;
        alert('An error occurred while finding recommendations. Please ensure the backend is running.');
      }
    });
  }
}
