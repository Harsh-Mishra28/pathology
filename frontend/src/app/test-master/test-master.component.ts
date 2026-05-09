import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from '../api.service';

@Component({
  selector: 'app-test-master',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './test-master.component.html',
  styleUrls: ['./test-master.component.css']
})
export class TestMasterComponent implements OnInit {
  tests: any[] = [];
  searchQuery = '';
  
  newTest = {
    name: '',
    code: '',
    sampleType: '',
    normalRange: '',
    price: null
  };

  constructor(private apiService: ApiService) {}

  ngOnInit() {
    this.loadTests();
  }

  loadTests() {
    this.apiService.getTests(this.searchQuery).subscribe({
      next: (data) => this.tests = data,
      error: (err) => console.error('Error loading tests', err)
    });
  }

  search() {
    this.loadTests();
  }

  addTest() {
    this.apiService.createTest(this.newTest).subscribe({
      next: () => {
        this.loadTests();
        this.newTest = { name: '', code: '', sampleType: '', normalRange: '', price: null };
      },
      error: (err) => console.error('Error creating test', err)
    });
  }
}
