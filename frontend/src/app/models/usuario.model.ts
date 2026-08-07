import { Doctor } from './Doctor.model';
import { Paciente } from './Paciente.model';

export type RolUsuario = 'PACIENTE' | 'DOCTOR' | 'ADMIN';

export interface Usuario {
  id: number;
  email: string;
  rol: RolUsuario;
  verificado: boolean;
  paciente?: Paciente;
  doctor?: Doctor;
}
