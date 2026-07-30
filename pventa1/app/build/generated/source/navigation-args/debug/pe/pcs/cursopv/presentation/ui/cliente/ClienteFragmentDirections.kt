package pe.pcs.cursopv.presentation.ui.cliente

import android.os.Bundle
import androidx.navigation.NavDirections
import kotlin.Int
import pe.pcs.cursopv.R

public class ClienteFragmentDirections private constructor() {
  private data class ActionNavClienteToOperacionClienteActivity(
    public val id: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_nav_cliente_to_operacionClienteActivity

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("id", this.id)
        return result
      }
  }

  public companion object {
    public fun actionNavClienteToOperacionClienteActivity(id: Int): NavDirections =
        ActionNavClienteToOperacionClienteActivity(id)
  }
}
