import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ChitFundService } from '@services/chitfund.service';
import { ParticipantService } from '@services/participant.service';
import { PaymentService } from '@services/payment.service';
import { AuthService } from '@services/auth.service';
import { ChitFund } from '@models/chitfund.model';
import { Participant } from '@models/participant.model';
import { Payment } from '@models/payment.model';
import { Subject } from 'rxjs';
import { takeUntil } from 'rxjs/operators';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit, OnDestroy {
  chitFunds: ChitFund[] = [];
  totalChitFunds = 0;
  activeChitFunds = 0;
  totalParticipants = 0;
  totalPayments = 0;
  overduepayments = 0;
  isAdmin = false;
  loading = true;
  currentUser: any;

  private destroy$ = new Subject<void>();

  constructor(
    private chitFundService: ChitFundService,
    private participantService: ParticipantService,
    private paymentService: PaymentService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.isAdmin = this.authService.isAdmin();
    this.currentUser = this.authService.currentUserValue;
    this.loadDashboardData();
  }

  loadDashboardData(): void {
    this.loading = true;

    this.chitFundService.getChitFunds()
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (data) => {
          this.chitFunds = data.slice(0, 5);
          this.totalChitFunds = data.length;
          this.activeChitFunds = data.filter(cf => cf.status === 'ACTIVE').length;
        },
        error: (err) => console.error(err)
      });

    this.paymentService.getOverduePayments()
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (data) => {
          this.overduepayments = data.length;
          this.totalPayments = data.length;
        },
        error: (err) => console.error(err)
      });

    setTimeout(() => this.loading = false, 500);
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }
}
