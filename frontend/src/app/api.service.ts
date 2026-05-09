import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  private baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) { }

  // Test Master
  createTest(test: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/tests`, test);
  }

  getTests(name?: string): Observable<any[]> {
    let url = `${this.baseUrl}/tests`;
    if (name) {
      url += `?name=${name}`;
    }
    return this.http.get<any[]>(url);
  }

  // Test Orders
  createOrder(order: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/orders`, order);
  }

  getTodaysOrders(): Observable<any[]> {
    return this.http.get<any[]>(`${this.baseUrl}/orders/today`);
  }
  
  getOrder(id: number): Observable<any> {
    return this.http.get<any>(`${this.baseUrl}/orders/${id}`);
  }

  // Results
  updateResult(id: number, resultData: any): Observable<any> {
    return this.http.put(`${this.baseUrl}/orders/${id}/result`, resultData);
  }
}
