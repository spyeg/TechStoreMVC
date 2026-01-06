package gui;

import java.io.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.Properties;

public class Modelo {

    private String ip;
    private String user;
    private String password;
    private String adminPassword;


    public Modelo() {
        getPropValues();
    }

    public String getIp() {
        return ip;
    }
    public String getUser() {
        return user;
    }
    public String getPassword() {
        return password;
    }
    public String getAdminPassword() {
        return adminPassword;
    }

    private Connection conexion;

    void conectar() {

        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://"+ip+":3306/mibase",user, password);
        } catch (SQLException sqle) {
            try {
                conexion = DriverManager.getConnection(
                        "jdbc:mysql://"+ip+":3306/",user, password);

                PreparedStatement statement = null;

                String code = leerFichero();
                String[] query = code.split("--");
                for (String aQuery : query) {
                    statement = conexion.prepareStatement(aQuery);
                    statement.executeUpdate();
                }
                assert statement != null;
                statement.close();

            } catch (SQLException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    private String leerFichero() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("basedatos_java.sql")) ;
        String linea;
        StringBuilder stringBuilder = new StringBuilder();
        while ((linea = reader.readLine()) != null) {
            stringBuilder.append(linea);
            stringBuilder.append(" ");
        }

        return stringBuilder.toString();
    }

    void desconectar() {
        try {
            conexion.close();
            conexion = null;
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        }
    }

    void insertarFabricante(String nombre, String direccion,String cif, String pais) {
        String sentenciaSql = "INSERT INTO fabricantes (nombre, direccion, cif, pais) VALUES (?, ?, ?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, direccion);
            sentencia.setString(3, cif);
            sentencia.setString(4, pais);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    void insertarProveedor(String proveedor, String email, String telefono, String tipoProveedor, String web) {
        String sentenciaSql = "INSERT INTO proveedores (proveedor, email, telefono, tipoProveedor, web) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, proveedor);
            sentencia.setString(2, email);
            sentencia.setString(3, telefono);
            sentencia.setString(4, tipoProveedor);
            sentencia.setString(5, web);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    void insertarAccesore(String nombre, String isbn, String proveedor,int cantidad, String fabricante,String genero,
                       float precio, LocalDate fechaLanzamiento) {
        String sentenciaSql = "INSERT INTO Accesores (nombre, isbn, idproveedor, cantidad,idfabricante, genero, precio, fechalanzamiento) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?,?)";
        PreparedStatement sentencia = null;

        int idproveedor = Integer.valueOf(proveedor.split(" ")[0]);
        int idfabricante = Integer.valueOf(fabricante.split(" ")[0]);

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, isbn);
            sentencia.setString(3, proveedor);
            sentencia.setInt(4, cantidad);
            sentencia.setString(5, fabricante);
            sentencia.setString(6, genero);
            sentencia.setFloat(7, precio);
            sentencia.setDate(8, Date.valueOf(fechaLanzamiento));
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    void modificarProveedor(String proveedor, String email, String telefono, String tipoproveedor, String web, int idproveedor){

        String sentenciaSql = "UPDATE proveedores SET proveedor = ?, email = ?, telefono = ?, tipoproveedor = ?, web = ?" +
                "WHERE idproveedor = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, proveedor);
            sentencia.setString(2, email);
            sentencia.setString(3, telefono);
            sentencia.setString(4, tipoproveedor);
            sentencia.setString(5, web);
            sentencia.setInt(6, idproveedor);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    void modificarFabricante(String nombre, String direccion, String cif , String pais, Integer valueAt){

        String sentenciaSql = "UPDATE fabricante SET nombre = ?, direccion = ?, cif = ?, pais = ?" +
                "WHERE idfabricante = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, direccion);
            sentencia.setString(3, cif);
            sentencia.setString(4, pais);

            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void modificarAccesore(String nombre, String isbn, String proveedor, int cantidad, String fabricante, String genero,
                           float precio, LocalDate fechaLanzamiento, Integer valueAt) {

        String sentenciaSql =
                "UPDATE accesores SET nombre = ?, isbn = ?, idproveedor = ?, cantidad = ?, " +
                        "idfabricante = ?, genero = ?, precio = ?, fechalanzamiento = ? " +
                        "WHERE idaccesore = ?";


        PreparedStatement sentencia = null;

        int idproveedor = Integer.valueOf(proveedor.split(" ")[0]);
        int idfabricante = Integer.valueOf(fabricante.split(" ")[0]);

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, isbn);
            sentencia.setString(3, proveedor);
            sentencia.setInt(4, cantidad);
            sentencia.setString(5, fabricante);
            sentencia.setString(6, genero);
            sentencia.setFloat(7, precio);
            sentencia.setDate(8, Date.valueOf(fechaLanzamiento));
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    void eliminarProveedor(int idproveedor) {
        String sentenciaSql = "DELETE FROM proveedores WHERE idproveedor = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idproveedor);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void eliminarFabricante(int idfabricante) {
        String sentenciaSql = "DELETE FROM fabricantes WHERE idfabricante = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idfabricante);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void eliminarAccesore(int idaccesore) {
        String sentenciaSql = "DELETE FROM accesores WHERE idaccesore = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idaccesore);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }
    ResultSet consultarProveedor() throws SQLException {
        String sentenciaSql = "SELECT idproveedor as 'ID', " +
                "proveedor as 'Nombre proveedor', " +
                "email as 'Email', " +
                "telefono as 'Teléfono', " +
                "tipoeditorial as 'Tipo', " +
                "web as 'Web' " +
                "FROM proveedores";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }
    ResultSet consultarFabricante() throws SQLException {
        String sentenciaSql = "SELECT idfabricante as 'ID', " +
                "nombre as 'Nombre', " +
                "direccion as 'Direccion', " +
                "cif as 'Cif', " +
                "pais as 'País de origen' " +
                "FROM fabricantes";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }
    ResultSet consultarAccesore() throws SQLException {
        String sentenciaSql = "SELECT b.idaccesore as 'ID', " +
                "b.nombre as 'Nombre', " +
                "b.isbn as 'ISBN', " +
                "concat(e.idproveedor ' - ', e.proveedor) as 'Proveedor', " +
                "b.genero as 'Género', " +
                "concat(a.idfabricante, ' - ', a.Fabricante, ', ', a.nombre) as 'Fabricante', " +
                "b.precio as 'Precio', " +
                "b.fechalanzamiento as 'Fecha Fabricacion'" +
                "FROM accesores as b " +
                "inner join proveedores as e " +
                "on e.idproveedor = b.idproveedor " +
                "inner join fabricantes as a " +
                "on a.idfabricante = b.idfabricante";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }

    private void getPropValues() {
        InputStream inputStream = null;
        try {
            Properties prop = new Properties();
            String propFileName = "config.properties";

            inputStream = new FileInputStream(propFileName);

            prop.load(inputStream);
            ip = prop.getProperty("ip");
            user = prop.getProperty("user");
            password = prop.getProperty("pass");
            adminPassword = prop.getProperty("admin");

        } catch (Exception e) {
            System.out.println("Exception: " + e);
        } finally {
            try {
                if (inputStream != null) inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    void setPropValues(String ip, String user, String pass, String adminPass) {
        try {
            Properties prop = new Properties();
            prop.setProperty("ip", ip);
            prop.setProperty("user", user);
            prop.setProperty("pass", pass);
            prop.setProperty("admin", adminPass);
            OutputStream out = new FileOutputStream("config.properties");
            prop.store(out, null);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
        this.ip = ip;
        this.user = user;
        this.password = pass;
        this.adminPassword = adminPass;
    }

    public boolean AccesoreIsbnYaExiste(String isbn) {
        String salesConsult = "SELECT existeIsbn(?)";
        PreparedStatement function;
        boolean isbnExists = false;
        try {
            function = conexion.prepareStatement(salesConsult);
            function.setString(1, isbn);
            ResultSet rs = function.executeQuery();
            rs.next();

            isbnExists = rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isbnExists;
    }

    public boolean ProveedorNombreYaExiste(String nombre) {
        String editorialNameConsult = "SELECT existeNombreProveedor(?)";
        PreparedStatement function;
        boolean nameExists = false;
        try {
            function = conexion.prepareStatement(editorialNameConsult);
            function.setString(1, nombre);
            ResultSet rs = function.executeQuery();
            rs.next();

            nameExists = rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nameExists;
    }

    public boolean FabricanteNombreYaExiste(String nombre, String apellidos) {
        String completeName = apellidos + ", " + nombre;
        String authorNameConsult = "SELECT existeNombreFabricante(?)";
        PreparedStatement function;
        boolean nameExists = false;
        try {
            function = conexion.prepareStatement(authorNameConsult);
            function.setString(1, completeName);
            ResultSet rs = function.executeQuery();
            rs.next();

            nameExists = rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nameExists;
    }
}

