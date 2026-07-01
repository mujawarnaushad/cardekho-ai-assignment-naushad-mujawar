import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { QuizComponent } from './components/quiz/quiz.component';
import { ResultComponent } from './components/result/result.component';
import { CompareComponent } from './components/compare/compare.component';

export const routes: Routes = [
    { path: '', component: HomeComponent },
    { path: 'compare', component: CompareComponent },
    { path: '**', redirectTo: '' }
];
