import { Usuario } from './Usuario.model';

export interface Doctor {
  id: number;
  nombre: string;
  apellidoPaterno: string;
  apellidoMaterno: string;
  telefono: string;
  especialidad: string;
  usuario?: Usuario;
}
