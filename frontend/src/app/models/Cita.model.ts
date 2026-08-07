import { Doctor } from './Doctor.model';
import { Paciente } from './Paciente.model';

export type EstadoCita = 'PENDIENTE' | 'CONFIRMADA' | 'CANCELADA' | 'ATENDIDA';

export interface Cita {
  id: number;
  fecha: string;
  horaInicio: string;
  estado: EstadoCita;
  horaFin: string;
  doctor?: Doctor;
  paciente?: Paciente;
}
