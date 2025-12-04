import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Element, ElementCreateUpdate } from '../models/element';
import { Species } from '../models/species';

@Injectable({
  providedIn: 'root',
})
export class ElementService {
  private apiUrl = '/api/animals';

  constructor(private http: HttpClient) {}

  getElements(): Observable<Element[]> {
    return this.http.get<Element[]>(this.apiUrl);
  }

  getElement(id: string): Observable<Element> {
    return this.http.get<Element>(`${this.apiUrl}/id/${id}`);
  }

  getElementsByOwner(ownerName: string): Observable<Element[]> {
    return this.http.get<Element[]>(`${this.apiUrl}/${ownerName}`);
  }

  getSpecies(): Observable<Species[]> {
    return this.http.get<Species[]>(`${this.apiUrl}/allSpecies`);
  }

  createElement(element: ElementCreateUpdate): Observable<void> {
    return this.http.post<void>(`${this.apiUrl}/addAnimal`, element);
  }

  updateElement(id: string, element: ElementCreateUpdate): Observable<void> {
    return this.http.put<void>(`${this.apiUrl}/${id}`, element);
  }

  deleteElement(id: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
