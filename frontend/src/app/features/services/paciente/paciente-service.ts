import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Paciente } from '../../../models/Paciente.model';

@Injectable({
  providedIn: 'root',
})
export class PacienteService {
  private apiUrl = 'http://localhost:8080/api/pacientes';
  private http = inject(HttpClient);

  obtenerTodos(): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(this.apiUrl);
  }

  obtenerPorId(id: number): Observable<Paciente> {
    return this.http.get<Paciente>(`${this.apiUrl}/id/${id}`);
  }

  obtenerPorNombre(nombre: string): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(`${this.apiUrl}/nombre/${nombre}`);
  }

  obtenerPorApellidoPaterno(apellidoPaterno: string): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(`${this.apiUrl}/apellidoPaterno/${apellidoPaterno}`);
  }

  obtenerPorFechaNacimiento(fechaInicio: string, fechaFin: string): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(`${this.apiUrl}/fechaNacimiento/${fechaInicio}/${fechaFin}`);
  }

  obtenerPorUsuarioId(usuarioId: string): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(`${this.apiUrl}/usuarioId/${usuarioId}`);
  }

  obtenerPorUsuarioNombre(usuarioNombre: string): Observable<Paciente[]> {
    return this.http.get<Paciente[]>(`${this.apiUrl}/usuarioNombre/${usuarioNombre}`);
  }

  crear(paciente: Partial<Paciente>): Observable<Paciente> {
    return this.http.post<Paciente>(`${this.apiUrl}/crear`, paciente);
  }

  editar(id: number, paciente: Partial<Paciente>): Observable<Paciente> {
    return this.http.put<Paciente>(`${this.apiUrl}/editar/${id}`, paciente);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/eliminar/${id}`);
  }
}
