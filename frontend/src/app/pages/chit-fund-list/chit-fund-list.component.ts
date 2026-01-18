import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { ChitFundService } from '@services/chitfund.service';
import { ChitFund } from '@models/chitfund.model';
import { AuthService } from '@services/auth.service';

@Component({
  selector: 'app-chit-fund-list',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './chit-fund-list.component.html',
  styleUrls: ['./chit-fund-list.component.scss']
})
export class ChitFundListComponent implements OnInit {
  chitFunds: ChitFund[] = [];
  loading = true;
  isAdmin = false;

  constructor(
    private chitFundService: ChitFundService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.isAdmin = this.authService.isAdmin();
    this.loadChitFunds();
  }

  loadChitFunds(): void {
    this.loading = true;
    this.chitFundService.getChitFunds().subscribe({
      next: (data) => {
        this.chitFunds = data;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  deleteChitFund(id: number): void {
    if (confirm('Are you sure you want to delete this chit fund?')) {
      this.chitFundService.deleteChitFund(id).subscribe({
        next: () => {
          this.loadChitFunds();
        }
      });
    }
  }

  getStatusClass(status: string): string {
    switch(status) {
      case 'ACTIVE': return 'bg-green-100 text-green-800';
      case 'COMPLETED': return 'bg-blue-100 text-blue-800';
      case 'CANCELLED': return 'bg-red-100 text-red-800';
      default: return 'bg-gray-100 text-gray-800';
    }
  }
}
