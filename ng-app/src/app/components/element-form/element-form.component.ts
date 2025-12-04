import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { ElementService } from '../../services/element.service';
import { CategoryService } from '../../services/category.service';
import { Species } from '../../models/species';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-element-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './element-form.component.html',
  styleUrls: ['./element-form.component.css']
})
export class ElementFormComponent implements OnInit {
  elementForm: FormGroup;
  isEditMode = false;
  categoryId: string | null = null;
  elementId: string | null = null;
  speciesOptions = Object.values(Species);
  categoryName: string = '';

  constructor(
    private fb: FormBuilder,
    private elementService: ElementService,
    private categoryService: CategoryService,
    private route: ActivatedRoute,
    private router: Router
  ) {
    this.elementForm = this.fb.group({
      age: [0, [Validators.required, Validators.min(0)]],
      weight: [0, [Validators.required, Validators.min(0)]],
      species: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      this.categoryId = params.get('categoryId');
      this.elementId = params.get('elementId');

      if (this.categoryId) {
        this.categoryService.getCategory(this.categoryId).subscribe(category => {
          this.categoryName = category.name;
        });
      }

      if (this.elementId) {
        this.isEditMode = true;
        this.loadElement(this.elementId); 
      }
    });
  }

  loadElement(id: string): void {
    this.elementService.getElement(id).subscribe(element => {
      this.elementForm.patchValue({
        age: element.age,
        weight: element.weight,
        species: element.species
      });
      this.categoryName = element.owner_name;
    });
  }

  onSubmit(): void {
    if (this.elementForm.valid && this.categoryName) {
      const elementData = {
        ...this.elementForm.value,
        ownerName: this.categoryName
      };

      if (this.isEditMode && this.elementId) {
        this.elementService.updateElement(this.elementId, elementData).subscribe(() => {
          this.router.navigate(['/categories', this.categoryId]);
        });
      } else {
        this.elementService.createElement(elementData).subscribe(() => {
          this.router.navigate(['/categories', this.categoryId]);
        });
      }
    }
  }
}
