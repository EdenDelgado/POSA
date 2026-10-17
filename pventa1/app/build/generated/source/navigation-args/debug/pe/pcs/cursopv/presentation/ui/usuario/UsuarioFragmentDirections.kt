package pe.pcs.cursopv.presentation.ui.usuario

import android.os.Bundle
import androidx.navigation.NavDirections
import kotlin.Int
import pe.pcs.cursopv.R

public class UsuarioFragmentDirections private constructor() {
  private data class ActionNavUsuarioToOperacionUsuarioActivity(
    public val id: Int,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_nav_usuario_to_operacionUsuarioActivity

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putInt("id", this.id)
        return result
      }
  }

  public companion object {
    public fun actionNavUsuarioToOperacionUsuarioActivity(id: Int): NavDirections =
        ActionNavUsuarioToOperacionUsuarioActivity(id)
  }
}
