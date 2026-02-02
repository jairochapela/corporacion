package cursojava;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        SessionFactory factory = new Configuration()
                .setProperty("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect")
                .setProperty("hibernate.connection.driver_class", "org.postgresql.Driver")
                .setProperty("hibernate.connection.url", "jdbc:postgresql://localhost:5432/corporacion")
                .setProperty("hibernate.connection.username", "jairo")
                .setProperty("hibernate.connection.password", "")
                .setProperty("hibernate.hbm2ddl.auto", "create") // Crea las tablas en la BD si no existen
                .setProperty("hibernate.show_sql", "false")    // Para poder ver qué hace Hibernate
                .addAnnotatedClass(Persona.class)
                .addAnnotatedClass(Empleado.class)
                .addAnnotatedClass(Directivo.class)
                .addAnnotatedClass(Accionista.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction t = session.beginTransaction();
        Empleado emp = new Empleado();
        emp.setNombre("Jairo");
        emp.setApellidos("Chapela");
        emp.setPuesto("Desarrollo");
        session.persist(emp);
        t.commit();

        Transaction td = session.beginTransaction();
        Directivo d = new Directivo();
        d.setNombre("Ana");
        d.setApellidos("García");
        d.setPuesto("Dirección");
        session.persist(d);
        td.commit();

        Transaction ta = session.beginTransaction();
        Accionista a = new Accionista();
        a.setNombre("Luis");
        a.setApellidos("Martínez");
        a.setPorcentajeParticipacion(new BigDecimal(12.5));
        session.persist(a);
        ta.commit();


        // Consulta de accionistas
        System.out.println("--- ACCIONISTAS ---");
        Transaction t2 = session.beginTransaction();
        List<Accionista> accionistas = session.createQuery("FROM Accionista", Accionista.class)
            .list();
        for (Accionista accionista : accionistas) {
            System.out.println("Accionista: " + accionista.getNombre() + " " + accionista.getApellidos()
                + ", Participación: " + accionista.getPorcentajeParticipacion() + "%");
        }
        t2.commit();

        // Consulta de empleados
        System.out.println("--- EMPLEADOS ---");
        Transaction t3 = session.beginTransaction();
        List<Empleado> empleados = session.createQuery("FROM Empleado", Empleado.class)
            .list();
        for (Empleado empleado : empleados) {
            System.out.println("Empleado: " + empleado.getNombre() + " " + empleado.getApellidos()
                + ", Puesto: " + empleado.getPuesto());
        }
        t3.commit();

        session.close();
        factory.close();
    }
}
