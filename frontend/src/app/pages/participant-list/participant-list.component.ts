import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-participant-list',
  standalone: true,
  imports: [CommonModule],
  template: `<div class="max-w-7xl mx-auto px-4"><div class="card"><h1 class="text-2xl font-bold">Participant Management</h1><p class="text-gray-600 mt-4">Add, remove, and manage participants in chit funds.</p></div></div>`
})
export class ParticipantListComponent {}
