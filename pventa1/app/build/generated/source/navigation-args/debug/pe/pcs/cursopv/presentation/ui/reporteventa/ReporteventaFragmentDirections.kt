package pe.pcs.cursopv.presentation.ui.reporteventa

import android.os.Bundle
import androidx.navigation.NavDirections
import kotlin.Int
import pe.pcs.cursopv.R

public class ReporteventaFragmentDirections private constructor() {
  private data class ActionNavReporteVentaToReporteDetalleVentaActivity(
    public val id: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_nav_reporte_venta_to_reporteDetalleVentaActivity

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("id", this.id)
        return result
      }
  }

  public companion object {
    public fun actionNavReporteVentaToReporteDetalleVentaActivity(id: Int): NavDirections =
        ActionNavReporteVentaToReporteDetalleVentaActivity(id)
  }
}
