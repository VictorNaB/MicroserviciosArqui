package Persistencia;

public class DAOFactory {
    private static DAOFactory instance;

    private DAOFactory() {}

    public static DAOFactory getInstance() {
        if (instance == null) instance = new DAOFactory();
        return instance;
    }

    public UsuarioDAO getUsuarioDAO() {
        return new UsuarioDAO();
    }

    public AccesoDaoPosgree getAccesoDAO() {
        return new AccesoDaoPosgree();
    }
}
