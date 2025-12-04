import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { CategoryService } from '../../services/category.service';
import { ElementService } from '../../services/element.service';
import { Category } from '../../models/category';
import { Element } from '../../models/element';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-category-detail',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './category-detail.component.html',
  styleUrls: ['./category-detail.component.css'],
})
export class CategoryDetailComponent implements OnInit {
  category: Category | null = null;
  elements: Element[] = [];

  constructor(
    private route: ActivatedRoute,
    private categoryService: CategoryService,
    private elementService: ElementService
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe((params) => {
      const id = params.get('id');
      if (id) {
        this.loadCategory(id);
      }
    });
  }

  loadCategory(id: string): void {
    this.categoryService.getCategory(id).subscribe((category) => {
      this.category = category;
      this.loadElements(category.name);
    });
  }

  loadElements(ownerName: string): void {
    this.elementService.getElementsByOwner(ownerName).subscribe((elements) => {
      this.elements = elements;
    });
  }

  deleteElement(id: string): void {
    if (confirm('Are you sure you want to delete this element?')) {
      this.elementService.deleteElement(id).subscribe(() => {
        if (this.category) {
          this.loadElements(this.category.name);
        }
      });
    }
  }
}
