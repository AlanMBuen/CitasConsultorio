import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Cita } from '../../../models/Cita.model';

@Injectable({
  providedIn: 'root',
})
export class CitaService {
  private apiUrl = 'http://localhost:8080/api/citas';
  private http = inject(HttpClient);

  obtenerTodos(): Observable<Cita[]> {
    return this.http.get<Cita[]>(this.apiUrl);
  }

  obtenerPorId(id: number): Observable<Cita> {
    return this.http.get<Cita>(`${this.apiUrl}/id/${id}`);
  }

  obtenerPorFecha(fechaInicio: string, fechaFin: string): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/fecha/${fechaInicio}/${fechaFin}`);
  }

  obtenerPorHoraInicio(horaInicio: string, horaFin: string): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/horaInicio/${horaInicio}/${horaFin}`);
  }

  obtenerPorEstado(estado: string): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/estado/${estado}`);
  }

  obtenerPorDoctorId(doctorId: string): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/doctorId/${doctorId}`);
  }

  obtenerPorDoctorNombre(doctorNombre: string): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/doctorNombre/${doctorNombre}`);
  }

  obtenerPorPacienteId(pacienteId: string): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/pacienteId/${pacienteId}`);
  }

  obtenerPorPacienteNombre(pacienteNombre: string): Observable<Cita[]> {
    return this.http.get<Cita[]>(`${this.apiUrl}/pacienteNombre/${pacienteNombre}`);
  }

  crear(cita: Partial<Cita>): Observable<Cita> {
    return this.http.post<Cita>(`${this.apiUrl}/crear`, cita);
  }

  editar(id: number, cita: Partial<Cita>): Observable<Cita> {
    return this.http.put<Cita>(`${this.apiUrl}/editar/${id}`, cita);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/eliminar/${id}`);
  }
}
