import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../api.service';

@Component({
  selector: 'app-result-entry',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './result-entry.component.html',
  styleUrls: ['./result-entry.component.css']
})
export class ResultEntryComponent implements OnInit {
  orders: any[] = [];
  selectedOrder: any = null;
  
  resultData = {
    resultValue: '',
    technicianNotes: ''
  };

  constructor(private apiService: ApiService) {}

  ngOnInit() {
    this.loadOrders();
  }

  loadOrders() {
    this.apiService.getTodaysOrders().subscribe(data => {
      this.orders = data;
    });
  }

  get pendingOrders() {
    return this.orders.filter(o => o.status === 'PENDING');
  }

  get completedOrders() {
    return this.orders.filter(o => o.status === 'COMPLETED');
  }

  selectOrder(order: any) {
    this.selectedOrder = order;
    this.resultData = { resultValue: '', technicianNotes: '' };
  }

  saveResult() {
    if (!this.selectedOrder) return;
    
    this.apiService.updateResult(this.selectedOrder.id, this.resultData).subscribe({
      next: () => {
        this.selectedOrder = null;
        this.loadOrders();
      },
      error: (err) => console.error('Error saving result', err)
    });
  }
}
