import { Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';

export const appRoutes: Routes = [
  {
    path: '',
    redirectTo: '/login',
    pathMatch: 'full'
  },
  {
    path: 'login',
    loadComponent: () => import('./pages/login/login.component').then(m => m.LoginComponent)
  },
  {
    path: 'register',
    loadComponent: () => import('./pages/register/register.component').then(m => m.RegisterComponent)
  },
  {
    path: 'dashboard',
    canActivate: [AuthGuard],
    loadComponent: () => import('./pages/dashboard/dashboard.component').then(m => m.DashboardComponent)
  },
  {
    path: 'chit-funds',
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        loadComponent: () => import('./pages/chit-fund-list/chit-fund-list.component').then(m => m.ChitFundListComponent)
      },
      {
        path: 'create',
        canActivate: [AuthGuard],
        data: { roles: ['ADMIN'] },
        loadComponent: () => import('./pages/chit-fund-form/chit-fund-form.component').then(m => m.ChitFundFormComponent)
      },
      {
        path: ':id',
        loadComponent: () => import('./pages/chit-fund-detail/chit-fund-detail.component').then(m => m.ChitFundDetailComponent)
      },
      {
        path: ':id/edit',
        canActivate: [AuthGuard],
        data: { roles: ['ADMIN'] },
        loadComponent: () => import('./pages/chit-fund-form/chit-fund-form.component').then(m => m.ChitFundFormComponent)
      }
    ]
  },
  {
    path: 'participants',
    canActivate: [AuthGuard],
    loadComponent: () => import('./pages/participant-list/participant-list.component').then(m => m.ParticipantListComponent)
  },
  {
    path: 'payments',
    canActivate: [AuthGuard],
    loadComponent: () => import('./pages/payment-tracking/payment-tracking.component').then(m => m.PaymentTrackingComponent)
  },
  {
    path: 'reports',
    canActivate: [AuthGuard],
    loadComponent: () => import('./pages/reports-analytics/reports-analytics.component').then(m => m.ReportsAnalyticsComponent)
  },
  {
    path: '**',
    redirectTo: '/dashboard'
  }
];
