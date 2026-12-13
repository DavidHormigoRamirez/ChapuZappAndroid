package com.chapuza.chapuzappandroid.features.booking.data.remote

import com.chapuza.chapuzappandroid.features.booking.data.dto.CitaDto
import com.chapuza.chapuzappandroid.features.booking.data.dto.DisponibilidadDto
import com.chapuza.chapuzappandroid.features.booking.data.dto.NuevaCitaRequest
import com.chapuza.chapuzappandroid.features.booking.data.dto.ProfesionalReservaDto
import javax.inject.Inject

class BookingRemoteDataSource @Inject constructor(
    private val api: BookingApi,
) : IBookingRemoteDataSource {

    override suspend fun getProfesional(id: Int): Result<ProfesionalReservaDto> =
        try {
            Result.success(api.getProfesional(id))
        } catch (e: Exception) {
            Result.failure(e)
        }

    override suspend fun getDisponibilidad(profesionalId: Int, fecha: String): Result<DisponibilidadDto> =
        try {
            Result.success(api.getDisponibilidad(profesionalId, fecha))
        } catch (e: Exception) {
            Result.failure(e)
        }

    override suspend fun crearCita(profesionalId: Int, servicioId: Int, inicio: String): Result<CitaDto> =
        try {
            Result.success(api.crearCita(NuevaCitaRequest(profesionalId, servicioId, inicio)))
        } catch (e: Exception) {
            Result.failure(e)
        }
}
