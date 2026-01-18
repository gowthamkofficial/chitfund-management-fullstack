import { Injectable } from '@angular/core';
import { HttpRequest, HttpHandler, HttpEvent, HttpInterceptor } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AuthService } from '@services/auth.service';

@Injectable()
export class JwtInterceptor implements HttpInterceptor {
  constructor(private authService: AuthService) { }

  intercept(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    console.log('🔍 [JwtInterceptor] Intercepting request:', request.method, request.url);
    
    const token = this.authService.getAccessToken();
    console.log('🔑 [JwtInterceptor] Token from localStorage:', token ? 'EXISTS (' + token.substring(0, 30) + '...)' : 'NOT FOUND');
    
    if (token) {
      console.log('✅ [JwtInterceptor] Adding Authorization header');
      request = request.clone({
        setHeaders: {
          Authorization: `Bearer ${token}`,
          'Content-Type': 'application/json'
        }
      });
      console.log('✅ [JwtInterceptor] Request headers after clone:', request.headers.get('Authorization'));
    } else {
      console.log('⚠️  [JwtInterceptor] No token - request will be sent without Authorization header');
    }

    return next.handle(request);
  }
}
