import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-reports-analytics',
  standalone: true,
  imports: [CommonModule],
  template: `<div class="max-w-7xl mx-auto px-4"><div class="card"><h1 class="text-2xl font-bold">Reports & Analytics</h1><p class="text-gray-600 mt-4">View detailed reports and analytics for all chit funds.</p></div></div>`
})
export class ReportsAnalyticsComponent {}
