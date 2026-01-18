import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-payment-tracking',
  standalone: true,
  imports: [CommonModule],
  template: `<div class="max-w-7xl mx-auto px-4"><div class="card"><h1 class="text-2xl font-bold">Payment Tracking</h1><p class="text-gray-600 mt-4">Track payments, view payment history, and manage payment status.</p></div></div>`
})
export class PaymentTrackingComponent {}
