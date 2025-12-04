import { Routes } from '@angular/router';
import { CategoryListComponent } from './components/category-list/category-list.component';
import { CategoryFormComponent } from './components/category-form/category-form.component';
import { CategoryDetailComponent } from './components/category-detail/category-detail.component';
import { ElementFormComponent } from './components/element-form/element-form.component';
import { ElementDetailComponent } from './components/element-detail/element-detail.component';

export const routes: Routes = [
  { path: '', redirectTo: '/categories', pathMatch: 'full' },
  { path: 'categories', component: CategoryListComponent },
  { path: 'categories/add', component: CategoryFormComponent },
  { path: 'categories/:id', component: CategoryDetailComponent },
  { path: 'categories/:id/edit', component: CategoryFormComponent },
  {
    path: 'categories/:categoryId/elements/add',
    component: ElementFormComponent,
  },
  {
    path: 'categories/:categoryId/elements/:elementId',
    component: ElementDetailComponent,
  },
  {
    path: 'categories/:categoryId/elements/:elementId/edit',
    component: ElementFormComponent,
  },
  { path: '**', component: CategoryListComponent },
];
