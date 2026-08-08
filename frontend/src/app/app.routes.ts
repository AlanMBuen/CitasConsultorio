import { Routes } from '@angular/router';
import { CitasList } from './features/citas/citas-list/citas-list';
import { CitasForm } from './features/citas/citas-form/citas-form';

export const routes: Routes = [
  { path: 'citas', component: CitasList },
  { path: 'citas/editar/:id', component: CitasForm },
];
