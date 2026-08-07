import { ChangeDetectorRef, Component, inject, OnInit } from '@angular/core';
import { Cita } from '../../../models/Cita.model';
import { CitaService } from '../../services/cita/cita-service';

@Component({
  selector: 'app-citas-list',
  imports: [],
  templateUrl: './citas-list.html',
  styleUrl: './citas-list.scss',
})
export class CitasList implements OnInit {
  private citaService = inject(CitaService);

  citas: Cita[] = [];
  cargando = true;
  error = '';

  ngOnInit(): void {
    this.citaService.obtenerTodos().subscribe({
      next: (data) => {
        this.citas = data;
        this.cargando = false;
      },
      error: (err) => {
        this.error = 'No se pudieron cargar las citas';
        this.cargando = false;
        console.error(err);
      },
    });
  }
}
