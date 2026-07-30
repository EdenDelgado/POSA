package pe.pcs.cursopv.presentation.ui.reporteticket

import android.os.Bundle
import androidx.navigation.NavDirections
import kotlin.Int
import pe.pcs.cursopv.R

public class ReporteTicketFragmentDirections private constructor() {
  private data class ActionNavReporteTicketToReporteDetalleTicketActivity(
    public val id: Int,
  ) : NavDirections {
    public override val actionId: Int =
        R.id.action_nav_reporte_ticket_to_reporteDetalleTicketActivity

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("id", this.id)
        return result
      }
  }

  public companion object {
    public fun actionNavReporteTicketToReporteDetalleTicketActivity(id: Int): NavDirections =
        ActionNavReporteTicketToReporteDetalleTicketActivity(id)
  }
}
