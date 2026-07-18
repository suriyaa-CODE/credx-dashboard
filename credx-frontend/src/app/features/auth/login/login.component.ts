import { Component, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule, Router } from '@angular/router';
import { Auth, signInWithEmailAndPassword } from '@angular/fire/auth';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {
  private auth = inject(Auth);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  email = '';
  password = '';
  errorMessage = '';
  isLoading = false;

  onLogin() {
    if (!this.email || !this.password) {
      this.errorMessage = 'Please enter both email and password';
      return;
    }
    this.isLoading = true;
    this.errorMessage = '';
    this.cdr.detectChanges();
    
    signInWithEmailAndPassword(this.auth, this.email, this.password)
      .then((result) => {
        console.log('Login success:', result.user.email);
        this.router.navigate(['/dashboard']);
        this.cdr.detectChanges();
      })
      .catch((error) => {
        console.error('Login error:', error.code, error.message);
        this.isLoading = false;
        this.errorMessage = this.getErrorMessage(error.code);
        this.cdr.detectChanges();
      });
  }

  private getErrorMessage(code: string): string {
    switch (code) {
      case 'auth/user-not-found':
      case 'auth/invalid-credential':
        return 'No account found or wrong password. Register first.';
      case 'auth/wrong-password':
        return 'Incorrect password.';
      case 'auth/too-many-requests':
        return 'Too many attempts. Try later.';
      case 'auth/invalid-api-key':
        return 'Firebase API key is invalid.';
      default:
        return `Login failed: ${code}`;
    }
  }
}
