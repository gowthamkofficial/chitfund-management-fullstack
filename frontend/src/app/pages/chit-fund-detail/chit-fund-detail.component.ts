import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-chit-fund-detail',
  standalone: true,
  imports: [CommonModule],
  template: `<div class="max-w-7xl mx-auto px-4"><div class="card"><h1 class="text-2xl font-bold">Chit Fund Details</h1><p class="text-gray-600 mt-4">View and manage chit fund details, participants, and payments.</p></div></div>`
})
export class ChitFundDetailComponent {}
