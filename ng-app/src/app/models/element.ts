import { Species } from './species';

export interface Element {
  uuid: string;
  age: number;
  weight: number;
  owner_name: string;
  species: Species;
}

export interface ElementCreateUpdate {
  age: number;
  weight: number;
  species: Species;
  ownerName: string;
}
