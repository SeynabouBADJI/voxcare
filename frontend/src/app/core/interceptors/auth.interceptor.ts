// // import { HttpInterceptorFn } from '@angular/common/http';

// // export const authInterceptor: HttpInterceptorFn = (req, next) => {
// //   // On récupère le token depuis le localStorage
// //   const token = localStorage.getItem('token');

// //   // Si on a un token, on clone la requête et on ajoute le header "Authorization"
// //   if (token) {
// //     const authReq = req.clone({
// //       setHeaders: {
// //         Authorization: `Bearer ${token}`
// //       }
// //     });
// //     return next(authReq);
// //   }

// //   // Si pas de token, on laisse passer la requête telle quelle
// //   return next(req);
// // };
// import { HttpInterceptorFn } from '@angular/common/http';

// export const authInterceptor: HttpInterceptorFn = (req, next) => {
//   // On récupère le token stocké lors de la connexion
//   const token = localStorage.getItem('token'); 

//   // Si le token existe, on clone la requête et on ajoute le header Authorization
//   if (token) {
//     const clonedReq = req.clone({
//       setHeaders: {
//         Authorization: `Bearer ${token}`
//       }
//     });
//     return next(clonedReq);
//   }

//   // Si pas de token, on laisse passer la requête telle quelle
//   return next(req);
// };

import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  // On cherche le token dans toutes les clés possibles
  const token = localStorage.getItem('token') || 
                localStorage.getItem('accessToken') || 
                localStorage.getItem('sunuagri_token');

  // Si on a trouvé un token, on l'ajoute à la requête
  if (token) {
    const cloned = req.clone({
      setHeaders: {
        Authorization: `Bearer ${token}`
      }
    });
    return next(cloned);
  }

  return next(req);
};