package pe.pcs.cursopv.presentation.ui.producto

import android.os.Bundle
import androidx.navigation.NavDirections
import kotlin.Int
import pe.pcs.cursopv.R

public class ProductoFragmentDirections private constructor() {
  private data class ActionNavProductoToOperacionProductoActivity(
    public val id: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_nav_producto_to_operacionProductoActivity

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("id", this.id)
        return result
      }
  }

  public companion object {
    public fun actionNavProductoToOperacionProductoActivity(id: Int): NavDirections =
        ActionNavProductoToOperacionProductoActivity(id)
  }
}
