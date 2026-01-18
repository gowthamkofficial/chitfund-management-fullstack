import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '@app/services/auth.service';
import { AuthRequest } from '@models/user.model';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss']
})
export class LoginComponent implements OnInit {
  form!: FormGroup;
  loading = false;
  error = '';

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.form = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required, Validators.minLength(6)]]
    });
  }

  onSubmit(): void {
    if (this.form.invalid) {
      this.error = 'Please fill in all required fields correctly';
      return;
    }

    this.loading = true;
    this.error = '';

    const loginData: AuthRequest = this.form.value;

    this.authService.login(loginData).subscribe({
      next: (response) => {
        console.log('✅ Login successful:', response);
        const user = {
          id: response.userId,
          name: response.name,
          email: response.email,
          role: response.role as any,
          isActive: true
        };
        console.log('📝 Setting current user:', user);
        console.log('🔑 Access Token:', response.accessToken.substring(0, 20) + '...');
        this.authService.setCurrentUser(user, response.accessToken, response.refreshToken);
        console.log('💾 Token saved to localStorage');
        console.log('📦 Retrieving token:', this.authService.getAccessToken()?.substring(0, 20) + '...');
        this.router.navigate(['/dashboard']);
        this.loading = false;
      },
      error: (err) => {
        this.error = err.error?.message || 'Login failed. Please try again.';
        this.loading = false;
      }
    });
  }

  get email() { return this.form.get('email'); }
  get password() { return this.form.get('password'); }
}
