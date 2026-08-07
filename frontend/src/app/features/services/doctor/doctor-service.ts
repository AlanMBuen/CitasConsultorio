import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Doctor } from '../../../models/Doctor.model';

@Injectable({
  providedIn: 'root',
})
export class DoctorService {
  private apiUrl = 'http://localhost:8080/api/doctores';
  private http = inject(HttpClient);

  obtenerTodos(): Observable<Doctor[]> {
    return this.http.get<Doctor[]>(this.apiUrl);
  }

  obtenerPorId(id: number): Observable<Doctor> {
    return this.http.get<Doctor>(`${this.apiUrl}/id/${id}`);
  }

  obtenerPorNombre(nombre: string): Observable<Doctor[]> {
    return this.http.get<Doctor[]>(`${this.apiUrl}/nombre/${nombre}`);
  }

  obtenerPorApellidoPaterno(apellidoPaterno: string): Observable<Doctor[]> {
    return this.http.get<Doctor[]>(`${this.apiUrl}/apellidoPaterno/${apellidoPaterno}`);
  }

  obtenerPorEspecialidad(especialidad: string): Observable<Doctor[]> {
    return this.http.get<Doctor[]>(`${this.apiUrl}/especialidad/${especialidad}`);
  }

  obtenerPorUsuarioId(usuarioId: string): Observable<Doctor[]> {
    return this.http.get<Doctor[]>(`${this.apiUrl}/usuarioId/${usuarioId}`);
  }

  obtenerPorUsuarioNombre(usuarioNombre: string): Observable<Doctor[]> {
    return this.http.get<Doctor[]>(`${this.apiUrl}/usuarioNombre/${usuarioNombre}`);
  }

  crear(doctor: Partial<Doctor>): Observable<Doctor> {
    return this.http.post<Doctor>(`${this.apiUrl}/crear`, doctor);
  }

  editar(id: number, doctor: Partial<Doctor>): Observable<Doctor> {
    return this.http.put<Doctor>(`${this.apiUrl}/editar/${id}`, doctor);
  }

  eliminar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/eliminar/${id}`);
  }
}
