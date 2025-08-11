import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {
 username = '';
  password = '';
  errorMessage = '';
  constructor(private http: HttpClient,private router: Router ) { }

  ngOnInit(): void {
  }
 onLogin() {
  debugger
    const loginData = { username: this.username, password: this.password };
    this.http.post<any>('http://localhost:8080/auth/login', loginData)
      .subscribe({
        next: (response) => {
          console.log('Login success', response);
          // Save token in localStorage
          localStorage.setItem('token', response.token);
          this.router.navigate(['/dashboard']);

          // You can navigate or do other things here
        },
        error: (err) => {
          console.error('Login error', err);
          this.errorMessage = 'Login failed. Please check username and password.';
        }
      });
  }
}
