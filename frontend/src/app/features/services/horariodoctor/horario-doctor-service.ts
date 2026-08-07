import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Horariodoctor } from '../../../models/Horariodoctor.model';

@Injectable({
  providedIn: 'root',
})
export class HorarioDoctorService {
  private apiUrl = 'http://localhost:8080/api/horariosdoctor';
  private http = inject(HttpClient);

  obtenerTodos(): Observable<Horariodoctor[]> {
    return this.http.get<Horariodoctor[]>(`${this.apiUrl}`);
  }

  obtenerPorId(id: number): Observable<Horariodoctor> {
    return this.http.get<Horariodoctor>(`${this.apiUrl}/id/${id}`);
  }

  obtenerPorDia(dia: string): Observable<Horariodoctor[]> {
    return this.http.get<Horariodoctor[]>(`${this.apiUrl}/dia/${dia}`);
  }

  obtenerPorHoraInicio(horaInicio: string, horaFin: string): Observable<Horariodoctor[]> {
    return this.http.get<Horariodoctor[]>(`${this.apiUrl}/horaInicio/${horaInicio}/${horaFin}`);
  }

  obtenerPorDoctorId(doctorId: string): Observable<Horariodoctor[]> {
    return this.http.get<Horariodoctor[]>(`${this.apiUrl}/doctorId/${doctorId}`);
  }

  obtenerPorDoctorNombre(doctorNombre: string): Observable<Horariodoctor[]> {
    return this.http.get<Horariodoctor[]>(`${this.apiUrl}/doctorNombre/${doctorNombre}`);
  }

  crear(horariodoctor: Partial<Horariodoctor>): Observable<Horariodoctor> {
    return this.http.post<Horariodoctor>(`${this.apiUrl}/crear`, horariodoctor);
  }

  editar(id: number, horariodoctor: Partial<Horariodoctor>): Observable<Horariodoctor> {
    return this.http.put<Horariodoctor>(`${this.apiUrl}/editar/${id}`, horariodoctor);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/eliminar/${id}`);
  }
}
