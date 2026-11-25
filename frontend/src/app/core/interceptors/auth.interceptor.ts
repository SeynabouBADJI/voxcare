import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  // On récupère le token depuis le localStorage
  const token = localStorage.getItem('token');

  // Si on a un token, on clone la requête et on ajoute le header "Authorization"
  if (token) {
    const authReq = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
    return next(authReq);
  }

  // Si pas de token, on laisse passer la requête telle quelle
  return next(req);
};