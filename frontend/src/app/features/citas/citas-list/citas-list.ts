import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { Cita } from '../../../models/Cita.model';
import { CitaService } from '../../services/cita/cita-service';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-citas-list',
  imports: [RouterLink],
  templateUrl: './citas-list.html',
  styleUrl: './citas-list.scss',
})
export class CitasList implements OnInit {
  private citaService = inject(CitaService);

  citas: Cita[] = [];
  cargando = true;
  error = '';
  mensajeExito = '';

  ngOnInit(): void {
    this.cargarCitas();
  }

  cargarCitas(): void {
    this.cargando = true;
    this.citaService.obtenerTodos().subscribe({
      next: (data) => {
        this.citas = data;
        this.cargando = false;
      },
      error: (err) => {
        this.error = 'No se pudieron cargar las citas';
        this.cargando = false;
      },
    });
  }

  eliminarCita(id: number): void {
    const confirmar = confirm('¿Seguro que deseas eliminar la cita?');
    if (!confirmar) {
      return;
    }

    this.citaService.eliminar(id).subscribe({
      next: () => {
        this.citas = this.citas.filter((c) => c.id !== id);
        this.mostrarMensajeExito('Cita eliminada correctamente');
      },
      error: () => {
        this.error = 'No se pudo eliminar la cita';
      },
    });
  }

  private mostrarMensajeExito(texto: string): void {
    this.mensajeExito = texto;
    setTimeout(() => (this.mensajeExito = ''), 3000);
  }
}
