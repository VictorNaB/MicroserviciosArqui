import modelo.Notificacion;
import Percistencia.NotificacionDaoMongoDB;
import Percistencia.interfaces.NotificacionDao;
import java.util.Date;
import java.util.List;

public class TestNotificacionDao {
    public static void main(String[] args) {
        // Crear instancia del DAO
        NotificacionDao notificacionDao = new NotificacionDaoMongoDB();

        // 1️⃣ Crear una nueva notificación
        Notificacion noti = new Notificacion("Otra prueba", "Esta es otra noti de prueba", new Date(), 101);

        boolean creada = notificacionDao.crear(noti);
        System.out.println("✅ Notificación creada: " + creada);



        // 4️⃣ Buscar por usuario
        List<Notificacion> delUsuario = notificacionDao.obtenerPorUsuario(101);
        System.out.println("\n🔎 Notificaciones del usuario 101:");
        for (Notificacion n : delUsuario) {
            System.out.println("- " + n.getTitulo() + " " + n.getId());
        }

       

        // 6️⃣ Eliminar
        boolean eliminada = notificacionDao.eliminar(noti.getId());
        System.out.println("\n🗑️ Notificación eliminada: " + eliminada);
    }
}
