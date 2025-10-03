package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.apache.tools.ant.util.TeeOutputStream;
import org.kie.api.KieServices;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.AgendaGroup;

public class Main {

	static boolean alcanzaObjetivo;
	private static List<Object> historialHechos;
	public static void main(String[] args) 
	{
		String escenarios="escenarios";
		String soluciones="soluciones";
		if (args.length>=1) escenarios = args[0];
		if (args.length>=2) soluciones = args[1];
		
		PrintStream originalOut = System.out;
		
		File directorio = new File(escenarios);
		File[] archivos = null;
		if (directorio.exists() && directorio.isDirectory()) {
            // Obtener todos los archivos y subdirectorios del directorio
            archivos = directorio.listFiles();

            // Verificar si hay archivos en el directorio
            if (archivos != null) {
                System.out.println("Número de escenarios: " + archivos.length+"\n");
            } else {
                System.out.println("El directorio está vacío o no se puede acceder.");
                return;
            }
        } else {
            System.out.println("La ruta no es un directorio válido.");
            return;
        }
		
		for(int i=1;i<=archivos.length;i++) {
		//LEEMOS LOS FICHEROS Y CONFIGURAMOS LOS STREAMS DE SALIDA
			String fichero_Escenario = escenarios+"\\EscenarioF3-"+i+".txt";
			String fichero_Respuesta = soluciones+"\\RespuestaF3-"+i+".txt";
            FileOutputStream fileOutputStream = null;
			try {
				fileOutputStream = new FileOutputStream(fichero_Respuesta);
			} catch (FileNotFoundException e3) {
				//En caso de que no se encuentre el fichero, realmente solo debería dar problema por tema de permisos porque el outputstream si no encuentra el fichero lo crea
				e3.printStackTrace();
			}

            // Creamos un TeeOutputStream que duplica la salida a consola y al archivo
            TeeOutputStream teeStream = new TeeOutputStream(originalOut, fileOutputStream);
            PrintStream dualStream = new PrintStream(teeStream);
            System.setOut(dualStream);

		//INICIAMOS LA SESIÓN
			KieServices ks = KieServices.Factory.get();
	    	KieContainer kContainer = ks.getKieClasspathContainer();
	    	
	    	KieSession kSession = kContainer.newKieSession("pruebas");
	    	
	    	/*
	    	 * Cargar los hechos iniciales.
	    	 */
	    	
	    	Inicializador ini = new Inicializador(fichero_Escenario);
	    //CREAMOS UN HISTORIAL DE HECHOS PARA PODER COMPROBAR QUÉ HECHOS SE HAN ALCANZADO DURANTE LA EJECUCIÓN DEL SISTEMA
	    	alcanzaObjetivo = false;
	    	historialHechos = new ArrayList<>();
	    	crearHistorialHechos(kSession);
	    	
	    //INTRODUCIMOS LOS HECHOS INICIALES, TANTO DE LA BASE DE CONOCIMIENTO COMO DEL ESCENARIO CONCRETO
	    	List<Object> inicio = ini.getInstancias();
	    	inicio.stream().forEach(hecho ->  {
	    		kSession.insert(hecho);
	    	});
	    	
	    	AgendaGroup general = kSession.getAgenda().getAgendaGroup("Generales");
	    	
	    	originalOut.println("\n *** Comienzo Escenario F3_"+i+" ***\n\n");
	    //MOSTRAMOS POR SALIDA LAS CONDICIONES INICIALES DEL ESCENARIO
	    	try {
				File myObj = new File(fichero_Escenario);
			    Scanner myReader = new Scanner(myObj);
			    while (myReader.hasNextLine()) {
			    	originalOut.println(myReader.nextLine());
			    }
			    myReader.close();
			} 	catch (FileNotFoundException e) {
				originalOut.println("Error al mostrar el fichero del escenario "+i+" por salida");
					e.printStackTrace();
				}
	    	
	    	originalOut.println("\n *** Fin Descripción Escenario ***\n\n");
	    	general.setFocus();
	    	kSession.fireAllRules();
	    	comprobarObjetivo(kSession, ini, i);
	    	kSession.dispose();
	    	
	    	originalOut.println("\n *** Fin Escenario F3_"+i+" ***\n\n");
			
			// RESETEAMOS LOS STREAMS DE SALIDA PARA CONFIGURARLOS CON EL SIGUIENTE ESCENARIO
            try {
				fileOutputStream.close();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		
	}
	
	public static void comprobarObjetivo(KieSession kSession, Inicializador ini, int numero_escenario) {
		List<String> lista_objetivos = ini.getObjetivos();
		List<String> lista_objetivos_no_logrados = new ArrayList<>(lista_objetivos);
		int numero_objetivos = lista_objetivos.size();
		int numero_objetivos_logrados = 0;
		System.out.println("\n -------------------------");
		System.out.println("|Objetivos del escenario "+numero_escenario+"|");
		System.out.println(" -------------------------");
		for(String objetivo: lista_objetivos) {	//Para cada hecho objetivo en la lista de objetivos
			for(Object hechoEnHistorial:historialHechos) {	//Comprobamos si está en el historial de hechos
				if(objetivo.equalsIgnoreCase(hechoEnHistorial.toString())) {
					System.out.println("  |\n  |--> Se ha cumplido el objetivo: " + objetivo);
					lista_objetivos_no_logrados.remove(objetivo);
					numero_objetivos_logrados++;	//Contamos el número de objetivos que se han cumplido
					break;
				}
			}
		}
		for(String objetivo: lista_objetivos_no_logrados) {
			System.out.println("  |\n  |--> No se ha cumplido el objetivo: " + objetivo);
		}
		String textoFelicitacion = "... :(";
		if(numero_objetivos==numero_objetivos_logrados) {
			textoFelicitacion = "!! :)";
		}
		System.out.println("\n\tSe han logrado "+numero_objetivos_logrados+" de "+numero_objetivos+" objetivos"+textoFelicitacion+"\n");
	}
	
	public static void crearHistorialHechos(KieSession kSession)	//Debemos crear un historial de hechos debido a que a lo mejor un objetivo se cumple pero se elimina de la Working Memory 
	{
		kSession.addEventListener(new DefaultAgendaEventListener() {
			@Override
			public void afterMatchFired(AfterMatchFiredEvent event) {	//Cada vez que se dispare una regla
				kSession.getObjects().forEach(fact -> {
		            if (!historialHechos.contains(fact)) {	//Comprobaremos si en la sesión existe algún hecho que no esté en el historial de hechos
		            	historialHechos.add(fact);
		            }
		        });
			}
		});
	}
}
