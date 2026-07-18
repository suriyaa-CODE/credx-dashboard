import { inject } from '@angular/core';
import { Router, CanActivateFn } from '@angular/router';
import { AuthService } from '../services/auth.service';

export const authGuard: CanActivateFn = () => {
  const authService = inject(AuthService);
  const router = inject(Router);

  // Check synchronously first — this is instant after signIn
  const currentUser = authService.getCurrentUser();
  if (currentUser) {
    return true;
  }

  // No user — redirect to login
  return router.createUrlTree(['/login']);
};
