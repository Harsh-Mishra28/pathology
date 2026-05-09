import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../api.service';

@Component({
  selector: 'app-test-order',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './test-order.component.html',
  styleUrls: ['./test-order.component.css']
})
export class TestOrderComponent implements OnInit {
  orders: any[] = [];
  tests: any[] = [];
  
  newOrder = {
    patientName: '',
    patientPhone: '',
    testId: null
  };

  constructor(private apiService: ApiService) {}

  ngOnInit() {
    this.loadTests();
    this.loadOrders();
  }

  loadTests() {
    this.apiService.getTests().subscribe(data => this.tests = data);
  }

  loadOrders() {
    this.apiService.getTodaysOrders().subscribe(data => this.orders = data);
  }

  createOrder() {
    this.apiService.createOrder(this.newOrder).subscribe({
      next: () => {
        this.loadOrders();
        this.newOrder = { patientName: '', patientPhone: '', testId: null };
      },
      error: (err) => console.error('Error creating order', err)
    });
  }
}
