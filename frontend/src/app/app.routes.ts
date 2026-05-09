import { Routes } from '@angular/router';
import { TestMasterComponent } from './test-master/test-master.component';
import { TestOrderComponent } from './test-order/test-order.component';
import { ResultEntryComponent } from './result-entry/result-entry.component';

export const routes: Routes = [
  { path: 'test-master', component: TestMasterComponent },
  { path: 'test-order', component: TestOrderComponent },
  { path: 'result-entry', component: ResultEntryComponent },
  { path: '', redirectTo: '/test-order', pathMatch: 'full' }
];

