import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  form = { account: '', entitlement: '', justification: '' };
  requests: any[] = [];
  message = '';
  error = '';

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    this.loadRequests();
  }

  submit(): void {
    this.message = '';
    this.error = '';
    this.http.post('http://localhost:8080/api/request', this.form).subscribe({
      next: () => {
        this.message = 'Request created successfully.';
        this.form = { account: '', entitlement: '', justification: '' };
        this.loadRequests();
      },
      error: (err) => {
        this.error = err?.error?.account || err?.error?.entitlement || err?.error?.justification || 'Unable to submit request.';
      }
    });
  }

  private loadRequests(): void {
    this.http.get<any[]>('http://localhost:8080/api/requests').subscribe({
      next: (data) => this.requests = data,
      error: () => this.error = 'Unable to load requests.'
    });
  }
}
