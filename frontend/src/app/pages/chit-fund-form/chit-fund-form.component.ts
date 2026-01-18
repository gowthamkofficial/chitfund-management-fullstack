import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { ChitFundService } from '@services/chitfund.service';
import { ChitFundRequest, InstallmentFrequency } from '@models/chitfund.model';

@Component({
  selector: 'app-chit-fund-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './chit-fund-form.component.html',
  styleUrls: ['./chit-fund-form.component.scss']
})
export class ChitFundFormComponent {
  form!: FormGroup;
  loading = false;
  editMode = false;
  frequencyOptions: { value: InstallmentFrequency; label: string }[] = [
    { value: 'MONTHLY', label: 'Every Month' },
    { value: 'BIMONTHLY', label: 'Every 2 Months' },
    { value: 'QUARTERLY', label: 'Every 3 Months' },
    { value: 'SEMIANNUAL', label: 'Every 6 Months' },
    { value: 'CUSTOM', label: 'Custom Gap' }
  ];

  constructor(
    private fb: FormBuilder,
    private chitFundService: ChitFundService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.form = this.fb.group({
      name: ['', [Validators.required]],
      amount: ['', [Validators.required, Validators.min(100)]],
      duration: ['', [Validators.required, Validators.min(1), Validators.max(60)]],
      startDate: ['', Validators.required],
      numberOfParticipants: ['', [Validators.required, Validators.min(2), Validators.max(100)]],
      installmentFrequency: ['MONTHLY', Validators.required],
      numberOfInstallments: ['', [Validators.required, Validators.min(1)]],
      customGapDays: ['']
    });

    // Add validation for custom gap days
    this.form.get('installmentFrequency')?.valueChanges.subscribe(frequency => {
      const customGapControl = this.form.get('customGapDays');
      if (frequency === 'CUSTOM') {
        customGapControl?.setValidators([Validators.required, Validators.min(1)]);
      } else {
        customGapControl?.clearValidators();
      }
      customGapControl?.updateValueAndValidity();
    });
  }

  onSubmit(): void {
    if (this.form.invalid) return;
    this.loading = true;
    const data: ChitFundRequest = this.form.value;
    
    this.chitFundService.createChitFund(data).subscribe({
      next: () => {
        this.router.navigate(['/chit-funds']);
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  get installmentFrequency() {
    return this.form.get('installmentFrequency');
  }

  get customGapDays() {
    return this.form.get('customGapDays');
  }
}

