import { Doctor } from './Doctor.model';

export type DiasSemanaHorario =
  'LUNES' | 'MARTES' | 'MIERCOLES' | 'JUEVES' | 'VIERNES' | 'SABADO' | 'DOMINGO';

export interface Horariodoctor {
  id: number;
  dia: DiasSemanaHorario;
  horaInicio: string;
  horaFin: string;
  doctor?: Doctor;
}
