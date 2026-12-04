package co.edu.udec.poo.miguel.arias.ui;

import co.edu.udec.poo.miguel.arias.domain.model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class MenuConsola {
    private final List<Empleado> empleados = new ArrayList<>();
    private final List<Proyecto> proyectos = new ArrayList<>();
    private final List<Notificacion> notificaciones = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public MenuConsola() {
        cargarDatosIniciales();
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=======================================================");
            System.out.println("  SISTEMA DE GESTION DE PROYECTOS - EJERCICIO 1 (POO)");
            System.out.println("=======================================================");
            System.out.println("1. Registrar Empleado");
            System.out.println("2. Consultar Empleados");
            System.out.println("3. Registrar Proyecto");
            System.out.println("4. Consultar Proyectos (Todos y En Curso)");
            System.out.println("5. Agregar Tarea a un Proyecto");
            System.out.println("6. Consultar Tareas de un Proyecto");
            System.out.println("7. Asignar Empleado a Tarea (y Carga de Trabajo)");
            System.out.println("8. Registrar Documento en una Tarea");
            System.out.println("9. Agregar Version a un Documento");
            System.out.println("10. Consultar Documentos, Versiones y Notificaciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leerEntero();
            switch (opcion) {
                case 1 -> registrarEmpleado();
                case 2 -> consultarEmpleados();
                case 3 -> registrarProyecto();
                case 4 -> consultarProyectos();
                case 5 -> agregarTarea();
                case 6 -> consultarTareas();
                case 7 -> asignarEmpleadoATarea();
                case 8 -> registrarDocumento();
                case 9 -> agregarVersionDocumento();
                case 10 -> consultarDocumentosYNotificaciones();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opcion invalida.");
            }
        } while (opcion != 0);
    }

    private void registrarEmpleado() {
        System.out.println("\n--- REGISTRAR EMPLEADO ---");
        System.out.print("DNI (unico): ");
        String dni = scanner.nextLine().trim();
        if (buscarEmpleadoPorDni(dni) != null) {
            System.out.println("Error: Ya existe un empleado con ese DNI.");
            return;
        }
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Apellidos: ");
        String apellidos = scanner.nextLine().trim();
        System.out.print("Direccion: ");
        String direccion = scanner.nextLine().trim();
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine().trim();
        System.out.print("Correo electronico: ");
        String correo = scanner.nextLine().trim();
        System.out.print("Fecha nacimiento (AAAA-MM-DD): ");
        LocalDate fechaNac = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("Fecha contratacion (AAAA-MM-DD): ");
        LocalDate fechaCont = LocalDate.parse(scanner.nextLine().trim());

        System.out.println("Tipo contrato: 1. TIEMPO_COMPLETO | 2. MEDIO_TIEMPO | 3. POR_PROYECTO");
        int tc = leerEntero();
        TipoContrato tipoContrato = switch (tc) {
            case 2 -> TipoContrato.MEDIO_TIEMPO;
            case 3 -> TipoContrato.POR_PROYECTO;
            default -> TipoContrato.TIEMPO_COMPLETO;
        };

        System.out.print("DNI del supervisor (Enter si no tiene): ");
        String dniSup = scanner.nextLine().trim();
        Empleado supervisor = dniSup.isEmpty() ? null : buscarEmpleadoPorDni(dniSup);

        Empleado emp = new Empleado(dni, nombre, apellidos, direccion, telefono, correo,
                fechaNac, fechaCont, tipoContrato, true, supervisor);
        empleados.add(emp);
        System.out.println("Empleado registrado exitosamente: " + emp);
    }

    private void consultarEmpleados() {
        System.out.println("\n--- LISTA DE EMPLEADOS ---");
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }
        for (Empleado e : empleados) {
            System.out.println(" - " + e);
            int cargaHoras = calcularCargaEmpleado(e);
            System.out.println("   Carga de trabajo estimada acumulada: " + cargaHoras + " horas.");
        }
    }

    private void registrarProyecto() {
        System.out.println("\n--- REGISTRAR PROYECTO ---");
        System.out.print("Codigo del proyecto (unico): ");
        String codigo = scanner.nextLine().trim();
        if (buscarProyectoPorCodigo(codigo) != null) {
            System.out.println("Error: Codigo de proyecto duplicado.");
            return;
        }
        System.out.print("Nombre en clave: ");
        String clave = scanner.nextLine().trim();
        System.out.print("Denominacion comercial: ");
        String comercial = scanner.nextLine().trim();
        System.out.print("Fecha inicio (AAAA-MM-DD): ");
        LocalDate inicio = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("DNI del empleado Promotor: ");
        String dniPromotor = scanner.nextLine().trim();
        Empleado promotor = buscarEmpleadoPorDni(dniPromotor);

        if (promotor == null || !promotor.isActivo()) {
            System.out.println("Error: El promotor debe ser un empleado registrado y activo.");
            return;
        }

        Proyecto p = new Proyecto(codigo, clave, comercial, inicio, null, EstadoProyecto.EN_CURSO, promotor);
        proyectos.add(p);
        System.out.println("Proyecto registrado: " + p);
    }

    private void consultarProyectos() {
        System.out.println("\n--- TODOS LOS PROYECTOS ---");
        for (Proyecto p : proyectos) {
            System.out.println(" - " + p);
        }
        System.out.println("\n--- PROYECTOS ACTUALMENTE EN CURSO ---");
        for (Proyecto p : proyectos) {
            if (p.getEstado() == EstadoProyecto.EN_CURSO) {
                System.out.println(" * " + p.getNombreClave() + " (" + p.getDenominacionComercial() + ") - Inicio: " + p.getFechaInicio());
            }
        }
    }

    private void agregarTarea() {
        System.out.println("\n--- AGREGAR TAREA A PROYECTO ---");
        System.out.print("Codigo del proyecto: ");
        Proyecto p = buscarProyectoPorCodigo(scanner.nextLine().trim());
        if (p == null) {
            System.out.println("Proyecto no encontrado.");
            return;
        }
        System.out.print("Codigo de la tarea: ");
        String codTarea = scanner.nextLine().trim();
        System.out.print("Descripcion: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Tipo (Analisis/Desarrollo/Pruebas): ");
        String tipo = scanner.nextLine().trim();
        System.out.print("Fase o etapa: ");
        String fase = scanner.nextLine().trim();
        System.out.print("Fecha inicio estimada (AAAA-MM-DD): ");
        LocalDate inicioEst = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("Duracion estimada (horas): ");
        int durEst = leerEntero();
        System.out.print("Prioridad (1=Alta, 2=Media, 3=Baja): ");
        int prioridad = leerEntero();

        Tarea t = new Tarea(codTarea, desc, tipo, fase, inicioEst, null, durEst, 0, prioridad);
        p.agregarTarea(t);
        System.out.println("Tarea agregada al proyecto " + p.getNombreClave() + ": " + t);
    }

    private void consultarTareas() {
        System.out.print("\nIngrese codigo del proyecto para ver sus tareas: ");
        Proyecto p = buscarProyectoPorCodigo(scanner.nextLine().trim());
        if (p == null) {
            System.out.println("Proyecto no encontrado.");
            return;
        }
        System.out.println("--- TAREAS DEL PROYECTO: " + p.getDenominacionComercial() + " ---");
        for (Tarea t : p.getTareas()) {
            System.out.println(" - " + t);
            for (AsignacionTarea a : t.getAsignaciones()) {
                System.out.println("    -> Asignado: " + a);
            }
        }
    }

    private void asignarEmpleadoATarea() {
        System.out.println("\n--- ASIGNAR EMPLEADO A TAREA ---");
        System.out.print("Codigo del proyecto: ");
        Proyecto p = buscarProyectoPorCodigo(scanner.nextLine().trim());
        if (p == null) {
            System.out.println("Proyecto no encontrado.");
            return;
        }
        System.out.print("Codigo de la tarea: ");
        Tarea t = buscarTareaEnProyecto(p, scanner.nextLine().trim());
        if (t == null) {
            System.out.println("Tarea no encontrada.");
            return;
        }
        System.out.print("DNI del empleado a asignar: ");
        Empleado emp = buscarEmpleadoPorDni(scanner.nextLine().trim());
        if (emp == null || !emp.isActivo()) {
            System.out.println("Error: Empleado no existe o esta inactivo.");
            return;
        }

        int cargaActual = calcularCargaEmpleado(emp);
        if (cargaActual + t.getDuracionEstimadaHoras() > 40) {
            System.out.println("ALERTA DE CONFLICTO: El empleado ya tiene " + cargaActual +
                    "h asignadas. Se prioriza segun nivel de tarea (Prioridad " + t.getPrioridad() + ").");
        }

        System.out.println("Rol: 1. DESARROLLADOR | 2. ANALISTA | 3. TESTER | 4. GERENTE");
        int r = leerEntero();
        RolProyecto rol = switch (r) {
            case 2 -> RolProyecto.ANALISTA;
            case 3 -> RolProyecto.TESTER;
            case 4 -> RolProyecto.GERENTE;
            default -> RolProyecto.DESARROLLADOR;
        };

        System.out.print("Horas dedicadas iniciales: ");
        int horas = leerEntero();

        AsignacionTarea asignacion = new AsignacionTarea(emp, t, rol, horas, LocalDate.now());
        t.agregarAsignacion(asignacion);

        notificaciones.add(new Notificacion(UUID.randomUUID().toString().substring(0, 6),
                "Asignado a tarea '" + t.getDescripcion() + "' en proyecto " + p.getNombreClave(),
                LocalDateTime.now(), emp));

        System.out.println("Asignacion completada y notificacion enviada a " + emp.getNombre());
    }

    private void registrarDocumento() {
        System.out.println("\n--- REGISTRAR DOCUMENTO EN TAREA ---");
        System.out.print("Codigo del proyecto: ");
        Proyecto p = buscarProyectoPorCodigo(scanner.nextLine().trim());
        if (p == null) return;
        System.out.print("Codigo de la tarea: ");
        Tarea t = buscarTareaEnProyecto(p, scanner.nextLine().trim());
        if (t == null) return;

        System.out.print("Codigo del documento (unico): ");
        String codDoc = scanner.nextLine().trim();
        System.out.print("Descripcion del documento: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Tipo (Especificacion/Diseno/Codigo/Manual): ");
        String tipo = scanner.nextLine().trim();

        Documento doc = new Documento(codDoc, desc, tipo);
        t.agregarDocumento(doc);
        System.out.println("Documento creado: " + doc);
    }

    private void agregarVersionDocumento() {
        System.out.println("\n--- AGREGAR VERSION A DOCUMENTO ---");
        System.out.print("Codigo del documento: ");
        Documento doc = buscarDocumentoGlobal(scanner.nextLine().trim());
        if (doc == null) {
            System.out.println("Documento no encontrado.");
            return;
        }
        System.out.print("DNI del empleado responsable de la version: ");
        Empleado resp = buscarEmpleadoPorDni(scanner.nextLine().trim());
        if (resp == null || !resp.isActivo()) {
            System.out.println("Empleado responsable no valido.");
            return;
        }
        System.out.print("Numero de version (ej. 1.0, 1.1): ");
        String numVer = scanner.nextLine().trim();
        System.out.print("Descripcion de cambios: ");
        String desc = scanner.nextLine().trim();
        System.out.print("Ruta o contenido digitalizado: ");
        String contenido = scanner.nextLine().trim();

        VersionDocumento ver = new VersionDocumento(numVer, desc, LocalDateTime.now(), contenido, resp);
        doc.agregarVersion(ver);
        System.out.println("Version agregada: " + ver);
    }

    private void consultarDocumentosYNotificaciones() {
        System.out.println("\n--- DOCUMENTOS Y VERSIONES ---");
        for (Proyecto p : proyectos) {
            for (Tarea t : p.getTareas()) {
                for (Documento d : t.getDocumentos()) {
                    System.out.println(" - [" + p.getNombreClave() + " / " + t.getCodigo() + "] " + d);
                    for (VersionDocumento v : d.getVersiones()) {
                        System.out.println("    * " + v);
                    }
                }
            }
        }
        System.out.println("\n--- NOTIFICACIONES ENVIADAS ---");
        for (Notificacion n : notificaciones) {
            System.out.println(" - " + n);
        }
    }

    private Empleado buscarEmpleadoPorDni(String dni) {
        return empleados.stream().filter(e -> e.getDni().equalsIgnoreCase(dni)).findFirst().orElse(null);
    }

    private Proyecto buscarProyectoPorCodigo(String codigo) {
        return proyectos.stream().filter(p -> p.getCodigo().equalsIgnoreCase(codigo)).findFirst().orElse(null);
    }

    private Tarea buscarTareaEnProyecto(Proyecto p, String codTarea) {
        return p.getTareas().stream().filter(t -> t.getCodigo().equalsIgnoreCase(codTarea)).findFirst().orElse(null);
    }

    private Documento buscarDocumentoGlobal(String codDoc) {
        for (Proyecto p : proyectos) {
            for (Tarea t : p.getTareas()) {
                for (Documento d : t.getDocumentos()) {
                    if (d.getCodigo().equalsIgnoreCase(codDoc)) return d;
                }
            }
        }
        return null;
    }

    private int calcularCargaEmpleado(Empleado emp) {
        int totalHoras = 0;
        for (Proyecto p : proyectos) {
            if (p.getEstado() == EstadoProyecto.EN_CURSO) {
                for (Tarea t : p.getTareas()) {
                    for (AsignacionTarea a : t.getAsignaciones()) {
                        if (a.getEmpleado().getDni().equalsIgnoreCase(emp.getDni())) {
                            totalHoras += t.getDuracionEstimadaHoras();
                        }
                    }
                }
            }
        }
        return totalHoras;
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void cargarDatosIniciales() {
        Empleado e1 = new Empleado("1001", "Carlos", "Mendoza", "Cartagena", "3001112233",
                "cmendoza@empresa.com", LocalDate.of(1990, 5, 12), LocalDate.of(2020, 1, 15),
                TipoContrato.TIEMPO_COMPLETO, true, null);
        Empleado e2 = new Empleado("1002", "Laura", "Gomez", "Cartagena", "3004445566",
                "lgomez@empresa.com", LocalDate.of(1996, 8, 20), LocalDate.of(2022, 3, 10),
                TipoContrato.TIEMPO_COMPLETO, true, e1);
        empleados.add(e1);
        empleados.add(e2);

        Proyecto p1 = new Proyecto("PRJ-01", "FENIX", "Plataforma ERP Cloud",
                LocalDate.of(2026, 1, 10), null, EstadoProyecto.EN_CURSO, e1);
        Tarea t1 = new Tarea("TAR-01", "Diseno arquitectura base", "Diseno", "Fase 1",
                LocalDate.of(2026, 1, 12), LocalDate.of(2026, 1, 12), 24, 20, 1);
        AsignacionTarea a1 = new AsignacionTarea(e2, t1, RolProyecto.ANALISTA, 20, LocalDate.of(2026, 1, 12));
        t1.agregarAsignacion(a1);

        Documento d1 = new Documento("DOC-01", "Especificacion de Requisitos SRS", "Especificacion");
        d1.agregarVersion(new VersionDocumento("1.0", "Version inicial aprobada", LocalDateTime.now(), "/docs/srs_v1.pdf", e2));
        t1.agregarDocumento(d1);

        p1.agregarTarea(t1);
        proyectos.add(p1);
    }
}