import javax.swing.JOptionPane

fun main() {
    // Usuario y contraseña predefinidos
    val usuarioCorrecto = "admin"
    val contrasenaCorrecta = "1234"

    // Solicitar usuario
    val usuario = JOptionPane.showInputDialog("Ingrese su usuario:")

    // Solicitar contraseña
    val contrasena = JOptionPane.showInputDialog("Ingrese su contraseña:")

    // Verificar las credenciales
    if (usuario == usuarioCorrecto && contrasena == contrasenaCorrecta) {
        JOptionPane.showMessageDialog(null, "¡Login exitoso!")
    } else {
        JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE)
    }
}
