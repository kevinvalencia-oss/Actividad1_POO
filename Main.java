import java.util.ArrayList;
import java.util.Scanner;


//  INTERFACES


interface IOperacionEmpleado {
    void     registrarEmpleado(Empleado e);
    void     eliminarEmpleado(String documento);
    Empleado buscarEmpleado(String documento);
    void     listarEmpleados();
    int      contarEmpleados();
    double   calcularSueldoMensual(String documento);
}

interface IOperacionEmpresa {
    void    registrarEmpresa(Empresa e);
    void    eliminarEmpresa(String nit);
    Empresa buscarEmpresa(String nit);
    void    listarEmpresas();
    int     contarEmpresas();
}


//  CLASE: Empresa

class Empresa {

    private String nit;
    private String nombre;
    private String direccion;
    private String ciudad;
    private String telefono;
    private String email;

    public Empresa() {}

    public Empresa(String nit, String nombre, String direccion,
                   String ciudad, String telefono, String email) {
        this.nit       = nit;
        this.nombre    = nombre;
        this.direccion = direccion;
        this.ciudad    = ciudad;
        this.telefono  = telefono;
        this.email     = email;
    }

    public String getNit()               { return nit; }
    public void   setNit(String n)       { this.nit = n; }
    public String getNombre()            { return nombre; }
    public void   setNombre(String n)    { this.nombre = n; }
    public String getDireccion()         { return direccion; }
    public void   setDireccion(String d) { this.direccion = d; }
    public String getCiudad()            { return ciudad; }
    public void   setCiudad(String c)    { this.ciudad = c; }
    public String getTelefono()          { return telefono; }
    public void   setTelefono(String t)  { this.telefono = t; }
    public String getEmail()             { return email; }
    public void   setEmail(String e)     { this.email = e; }
}


//  CLASE: EmpresaDesarrollo


class EmpresaDesarrollo extends Empresa {

    public EmpresaDesarrollo() {}

    public EmpresaDesarrollo(String nit, String nombre, String direccion,
                              String ciudad, String telefono, String email) {
        super(nit, nombre, direccion, ciudad, telefono, email);
    }
}


//  CLASE ABSTRACTA: Empleado


abstract class Empleado {

    private String  documento;
    private String  nombre;
    private double  sueldoHora;
    private String  correo;
    private String  telefono;
    private Empresa empresa;

    public Empleado() {}

    public Empleado(String documento, String nombre, double sueldoHora,
                    String correo, String telefono, Empresa empresa) {
        this.documento  = documento;
        this.nombre     = nombre;
        this.sueldoHora = sueldoHora;
        this.correo     = correo;
        this.telefono   = telefono;
        this.empresa    = empresa;
    }

    public String  getDocumento()          { return documento; }
    public void    setDocumento(String d)  { this.documento = d; }
    public String  getNombre()             { return nombre; }
    public void    setNombre(String n)     { this.nombre = n; }
    public double  getSueldoHora()         { return sueldoHora; }
    public void    setSueldoHora(double s) { this.sueldoHora = s; }
    public String  getCorreo()             { return correo; }
    public void    setCorreo(String c)     { this.correo = c; }
    public String  getTelefono()           { return telefono; }
    public void    setTelefono(String t)   { this.telefono = t; }
    public Empresa getEmpresa()            { return empresa; }
    public void    setEmpresa(Empresa e)   { this.empresa = e; }
}


//  CLASE: Desarrollador

class Desarrollador extends Empleado {

    public Desarrollador() {}

    public Desarrollador(String documento, String nombre, double sueldoHora,
                         String correo, String telefono, Empresa empresa) {
        super(documento, nombre, sueldoHora, correo, telefono, empresa);
    }
}


//  CLASE: GestorProyectos


class GestorProyectos extends Empleado {

    private String area;

    public GestorProyectos() {}

    public GestorProyectos(String documento, String nombre, double sueldoHora,
                           String correo, String telefono, Empresa empresa, String area) {
        super(documento, nombre, sueldoHora, correo, telefono, empresa);
        this.area = area;
    }

    public String getArea()         { return area; }
    public void   setArea(String a) { this.area = a; }
}

//  CLASE: Admin


class Admin extends Empleado {

    public Admin() {}

    public Admin(String documento, String nombre, double sueldoHora,
                 String correo, String telefono, Empresa empresa) {
        super(documento, nombre, sueldoHora, correo, telefono, empresa);
    }
}


//  CLASE: OperacionEmpleado


class OperacionEmpleado implements IOperacionEmpleado {

    private ArrayList<Empleado> lista = new ArrayList<>();

    @Override
    public void registrarEmpleado(Empleado e) {
        lista.add(e);
        System.out.println("   Empleado registrado : " + e.getNombre());
    }

    @Override
    public void eliminarEmpleado(String documento) {
        Empleado encontrado = buscarEmpleado(documento);
        if (encontrado != null) {
            lista.remove(encontrado);
            System.out.println("   Empleado eliminado  : " + encontrado.getNombre());
        } else {
            System.out.println("   No encontrado con documento: " + documento);
        }
    }

    @Override
    public Empleado buscarEmpleado(String documento) {
        for (Empleado e : lista) {
            if (e.getDocumento().equals(documento)) return e;
        }
        return null;
    }

    @Override
    public void listarEmpleados() {
        System.out.println("  │               LISTA DE EMPLEADOS                    │");
        if (lista.isEmpty()) {
            System.out.println("    Sin empleados registrados.");
        } else {
            for (Empleado e : lista) {
                System.out.println("    Doc: "      + e.getDocumento()
                    + " | Nombre: "    + e.getNombre()
                    + " | Sueldo/h: $" + e.getSueldoHora()
                    + " | Empresa: "   + (e.getEmpresa() != null
                                          ? e.getEmpresa().getNombre()
                                          : "Sin empresa"));
            }
        }
        System.out.println();
    }

    @Override
    public int contarEmpleados() {
        return lista.size();
    }

    @Override
    public double calcularSueldoMensual(String documento) {
        Empleado e = buscarEmpleado(documento);
        if (e != null) {
            // 8 horas diarias x 30 dias
            return e.getSueldoHora() * 8 * 30;
        }
        return 0;
    }
}


//  CLASE: OperacionEmpresa


class OperacionEmpresa implements IOperacionEmpresa {

    private ArrayList<Empresa> lista = new ArrayList<>();

    @Override
    public void registrarEmpresa(Empresa e) {
        lista.add(e);
        System.out.println("   Empresa registrada  : " + e.getNombre());
    }

    @Override
    public void eliminarEmpresa(String nit) {
        Empresa encontrada = buscarEmpresa(nit);
        if (encontrada != null) {
            lista.remove(encontrada);
            System.out.println("   Empresa eliminada   : " + encontrada.getNombre());
        } else {
            System.out.println("   No encontrada con NIT: " + nit);
        }
    }

    @Override
    public Empresa buscarEmpresa(String nit) {
        for (Empresa e : lista) {
            if (e.getNit().equals(nit)) return e;
        }
        return null;
    }

    @Override
    public void listarEmpresas() {
        System.out.println("  │               LISTA DE EMPRESAS                     │");
        if (lista.isEmpty()) {
            System.out.println("    Sin empresas registradas.");
        } else {
            for (Empresa e : lista) {
                System.out.println("    NIT: "  + e.getNit()
                    + " | Nombre: " + e.getNombre()
                    + " | Ciudad: " + e.getCiudad()
                    + " | Email: "  + e.getEmail());
            }
        }
        System.out.println();
    }

    @Override
    public int contarEmpresas() {
        return lista.size();
    }

    // Método para obtener empresa por indice (para mostrar en menu)
    public Empresa obtenerEmpresa(int index) {
        if (index >= 0 && index < lista.size()) return lista.get(index);
        return null;
    }

    public ArrayList<Empresa> getLista() {
        return lista;
    }
}


//  MAIN
public class Main {

    static Scanner sc = new Scanner(System.in);
    static IOperacionEmpleado opEmpleado = new OperacionEmpleado();
    static IOperacionEmpresa  opEmpresa  = new OperacionEmpresa();

    public static void main(String[] args) {
        int opcion;
        do {
            menuPrincipal();
            opcion = leerInt("  Elige una opcion: ");
            switch (opcion) {
                case 1: menuEmpresas();  break;
                case 2: menuEmpleados(); break;
                case 0:
                    System.out.println("\n  Hasta luego\n");
                    break;
                default:
                    System.out.println("\n   Opcion no valida.\n");
            }
        } while (opcion != 0);
    }

    // ── MENÚ PRINCIPAL 
    static void menuPrincipal() {
        System.out.println("      SISTEMA DE GESTION EMPLEADOS       ");
        System.out.println("  1. Gestionar Empresas                   ");
        System.out.println("  2. Gestionar Empleados                  ");
        System.out.println("  0. Salir                                ");
    }

    // ── MENU EMPRESAS 
    static void menuEmpresas() {
        int op;
        do {
            System.out.println("           GESTION DE EMPRESAS            ");
            System.out.println("  1. Registrar Empresa                    ");
            System.out.println("  2. Listar Empresas                      ");
            System.out.println("  3. Buscar Empresa                       ");
            System.out.println("  4. Eliminar Empresa                     ");
            System.out.println("  5. Contar Empresas                      ");
            System.out.println("  0. Volver                               ");
            op = leerInt("  Elige una opcion: ");
            switch (op) {
                case 1: registrarEmpresa();  break;
                case 2: opEmpresa.listarEmpresas(); break;
                case 3: buscarEmpresa();     break;
                case 4: eliminarEmpresa();   break;
                case 5:
                    System.out.println("\n  Total empresas registradas: "
                        + opEmpresa.contarEmpresas());
                    break;
                case 0: break;
                default: System.out.println("\n   Opcion no valida.");
            }
        } while (op != 0);
    }

    // ── MENÚ EMPLEADOS 
    static void menuEmpleados() {
        int op;
        do {
            System.out.println("          GESTION DE EMPLEADOS            ");
            System.out.println("  1. Registrar Desarrollador              ");
            System.out.println("  2. Registrar Gestor de Proyectos        ");
            System.out.println("  3. Registrar Admin                      ");
            System.out.println("  4. Listar Empleados                     ");
            System.out.println("  5. Buscar Empleado                      ");
            System.out.println("  6. Eliminar Empleado                    ");
            System.out.println("  7. Contar Empleados                     ");
            System.out.println("  8. Calcular Sueldo Mensual              ");
            System.out.println("  0. Volver                               ");
            op = leerInt("  Elige una opcion: ");
            switch (op) {
                case 1: registrarDesarrollador();    break;
                case 2: registrarGestor();           break;
                case 3: registrarAdmin();            break;
                case 4: opEmpleado.listarEmpleados(); break;
                case 5: buscarEmpleado();            break;
                case 6: eliminarEmpleado();          break;
                case 7:
                    System.out.println("\n  Total empleados registrados: "
                        + opEmpleado.contarEmpleados());
                    break;
                case 8: calcularSueldo();            break;
                case 0: break;
                default: System.out.println("\n   Opcion no valida.");
            }
        } while (op != 0);
    }

    //  ACCIONES EMPRESA
    static void registrarEmpresa() {
        System.out.println("\n  -- Registrar Empresa --");
        System.out.print("  Tipo (1=Empresa, 2=EmpresaDesarrollo): ");
        int tipo = leerInt("");
        System.out.print("  NIT       : "); String nit  = sc.nextLine();
        System.out.print("  Nombre    : "); String nom  = sc.nextLine();
        System.out.print("  Direccion : "); String dir  = sc.nextLine();
        System.out.print("  Ciudad    : "); String ciu  = sc.nextLine();
        System.out.print("  Telefono  : "); String tel  = sc.nextLine();
        System.out.print("  Email     : "); String eml  = sc.nextLine();

        if (tipo == 2) {
            opEmpresa.registrarEmpresa(new EmpresaDesarrollo(nit, nom, dir, ciu, tel, eml));
        } else {
            opEmpresa.registrarEmpresa(new Empresa(nit, nom, dir, ciu, tel, eml));
        }
    }

    static void buscarEmpresa() {
        System.out.print("\n  NIT a buscar: ");
        String nit = sc.nextLine();
        Empresa e = opEmpresa.buscarEmpresa(nit);
        if (e != null) {
            System.out.println("   Encontrada:");
            System.out.println("    NIT      : " + e.getNit());
            System.out.println("    Nombre   : " + e.getNombre());
            System.out.println("    Direccion: " + e.getDireccion());
            System.out.println("    Ciudad   : " + e.getCiudad());
            System.out.println("    Telefono : " + e.getTelefono());
            System.out.println("    Email    : " + e.getEmail());
        } else {
            System.out.println("   Empresa no encontrada.");
        }
    }

    static void eliminarEmpresa() {
        System.out.print("\n  NIT a eliminar: ");
        String nit = sc.nextLine();
        opEmpresa.eliminarEmpresa(nit);
    }

    //  ACCIONES EMPLEADO 
    static Empresa seleccionarEmpresa() {
        opEmpresa.listarEmpresas();
        System.out.print("  NIT de la empresa: ");
        String nit = sc.nextLine();
        Empresa e = opEmpresa.buscarEmpresa(nit);
        if (e == null) System.out.println("   Empresa no encontrada.");
        return e;
    }

    static void registrarDesarrollador() {
        System.out.println("\n  -- Registrar Desarrollador --");
        System.out.print("  Documento  : "); String doc = sc.nextLine();
        System.out.print("  Nombre     : "); String nom = sc.nextLine();
        System.out.print("  Sueldo/hora: "); double sue = leerDouble("");
        System.out.print("  Correo     : "); String cor = sc.nextLine();
        System.out.print("  Telefono   : "); String tel = sc.nextLine();
        Empresa emp = seleccionarEmpresa();
        if (emp != null) {
            opEmpleado.registrarEmpleado(new Desarrollador(doc, nom, sue, cor, tel, emp));
        }
    }

    static void registrarGestor() {
        System.out.println("\n  -- Registrar Gestor de Proyectos --");
        System.out.print("  Documento  : "); String doc = sc.nextLine();
        System.out.print("  Nombre     : "); String nom = sc.nextLine();
        System.out.print("  Sueldo/hora: "); double sue = leerDouble("");
        System.out.print("  Correo     : "); String cor = sc.nextLine();
        System.out.print("  Telefono   : "); String tel = sc.nextLine();
        System.out.print("  Area       : "); String area = sc.nextLine();
        Empresa emp = seleccionarEmpresa();
        if (emp != null) {
            opEmpleado.registrarEmpleado(new GestorProyectos(doc, nom, sue, cor, tel, emp, area));
        }
    }

    static void registrarAdmin() {
        System.out.println("\n  -- Registrar Admin --");
        System.out.print("  Documento  : "); String doc = sc.nextLine();
        System.out.print("  Nombre     : "); String nom = sc.nextLine();
        System.out.print("  Sueldo/hora: "); double sue = leerDouble("");
        System.out.print("  Correo     : "); String cor = sc.nextLine();
        System.out.print("  Telefono   : "); String tel = sc.nextLine();
        Empresa emp = seleccionarEmpresa();
        if (emp != null) {
            opEmpleado.registrarEmpleado(new Admin(doc, nom, sue, cor, tel, emp));
        }
    }

    static void buscarEmpleado() {
        System.out.print("\n  Documento a buscar: ");
        String doc = sc.nextLine();
        Empleado e = opEmpleado.buscarEmpleado(doc);
        if (e != null) {
            System.out.println("   Encontrado:");
            System.out.println("    Documento : " + e.getDocumento());
            System.out.println("    Nombre    : " + e.getNombre());
            System.out.println("    Sueldo/h  : $" + e.getSueldoHora());
            System.out.println("    Correo    : " + e.getCorreo());
            System.out.println("    Telefono  : " + e.getTelefono());
            System.out.println("    Empresa   : " + (e.getEmpresa() != null
                                ? e.getEmpresa().getNombre() : "Sin empresa"));
        } else {
            System.out.println("   Empleado no encontrado.");
        }
    }

    static void eliminarEmpleado() {
        System.out.print("\n  Documento a eliminar: ");
        String doc = sc.nextLine();
        opEmpleado.eliminarEmpleado(doc);
    }

    static void calcularSueldo() {
        System.out.print("\n  Documento del empleado: ");
        String doc = sc.nextLine();
        Empleado e = opEmpleado.buscarEmpleado(doc);
        if (e != null) {
            double mensual = opEmpleado.calcularSueldoMensual(doc);
            System.out.println("  Empleado  : " + e.getNombre());
            System.out.println("  Sueldo/h  : $" + e.getSueldoHora());
            System.out.println("  Horas/dia : 8");
            System.out.println("  Dias/mes  : 30");
            System.out.println("  Sueldo mensual: $" + mensual);
        } else {
            System.out.println("   Empleado no encontrado.");
        }
    }

    //  UTILIDADES 
    static int leerInt(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextInt()) {
            System.out.print("  Solo numeros. Intenta de nuevo: ");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!sc.hasNextDouble()) {
            System.out.print("  Solo numeros. Intenta de nuevo: ");
            sc.next();
        }
        double val = sc.nextDouble();
        sc.nextLine();
        return val;
    }
}