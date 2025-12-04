import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { ElementService } from '../../services/element.service';
import { CategoryService } from '../../services/category.service';
import { Element } from '../../models/element';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-element-detail',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './element-detail.component.html',
  styleUrls: ['./element-detail.component.css']
})
export class ElementDetailComponent implements OnInit {
  element: Element | null = null;
  categoryId: string | null = null;

  constructor(
    private route: ActivatedRoute,
    private elementService: ElementService,
    private categoryService: CategoryService
  ) { }

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      this.categoryId = params.get('categoryId');
      const elementId = params.get('elementId');
      if (elementId) {
        this.loadElement(elementId);
      }
    });
  }

  loadElement(id: string): void {
    this.elementService.getElement(id).subscribe(element => {
      this.element = element;
    });
  }
}
