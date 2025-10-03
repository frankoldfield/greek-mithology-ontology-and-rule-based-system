package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

import conceptos.capacidades.Capacidad;
import conceptos.localizaciones.Localizacion;
import conceptos.objetos.Objeto;
import conceptos.objetos.ObjetoMitologico;
import conceptos.objetos.ObjetoNormal;
import conceptos.relaciones.Apresa;
import conceptos.relaciones.Debil;
import conceptos.relaciones.Doma;
import conceptos.relaciones.Domina;
import conceptos.relaciones.Enamora;
import conceptos.relaciones.Enojado;
import conceptos.relaciones.Favorece;
import conceptos.relaciones.Libera;
import conceptos.relaciones.Localiza;
import conceptos.relaciones.Mata;
import conceptos.relaciones.Padre;
import conceptos.relaciones.Posee;
import conceptos.relaciones.Relacion;
import conceptos.relaciones.TieneInnato;
import conceptos.relaciones.de_deseo.QuiereCapacidad;
import conceptos.relaciones.de_deseo.QuiereIr;
import conceptos.relaciones.de_deseo.QuiereLiberar;
import conceptos.relaciones.de_deseo.QuiereLocalizar;
import conceptos.relaciones.de_deseo.QuiereMatar;
import conceptos.relaciones.de_deseo.QuiereObjeto;
import conceptos.relaciones.de_deseo.QuiereRobar;
import conceptos.relaciones.de_localizacion.Conoce;
import conceptos.relaciones.de_localizacion.Esta;
import conceptos.relaciones.de_localizacion.HaEstado;
import conceptos.relaciones.relaciones.de_puede.PuedeIr;
import conceptos.relaciones.relaciones.de_puede.PuedeMatar;
import conceptos.relaciones.relaciones.de_puede.PuedeRobar;
import conceptos.seres.Criatura;
import conceptos.seres.CriaturaMitologica;
import conceptos.seres.CriaturaNormal;
import conceptos.seres.Dios;
import conceptos.seres.DiosMayor;
import conceptos.seres.DiosMenor;
import conceptos.seres.Heroe;
import conceptos.seres.Humano;
import conceptos.seres.Mortal;
import conceptos.seres.Semidios;
import conceptos.seres.Ser;
import conceptos.seres.TipoCriatura;
import conceptos.seres.Titan;

public class Inicializador {
	
	List<Object> instancias = null;
	List<Object> eliminar = null;
	List<Ser> seres = null;
	List<Objeto> objetos = null;
	List<Relacion> relaciones = null;
	List<Capacidad> capacidades = null;
	Dictionary<String, Integer> diccionario_hechos = leerDiccionarioHechos();
	String string_objetivo = "NO_OBJETIVO";
	List<String> lista_objetivos;
	
	public Inicializador(String fichero_Escenario) {
		instancias = new LinkedList<>();
		eliminar = new LinkedList<>();
		
		// 1. Seres que aparecen.
		seres = new LinkedList<>();
		// 2. Objetos.
    	objetos = new LinkedList<>();
    	// 3. Relaciones.
    	relaciones = new LinkedList<>();
    	// 4. Capacidades.
    	capacidades = new LinkedList<>();
		
    	lista_objetivos = new LinkedList<>();
    	
    	int tipo_hecho = -1;
    	//LEER BASE DE CONOCIMIENTO COMÚN A TODOS LOS ESCENARIOS
		try {
			File ficheroConocimiento = new File("Conocimiento_Inicial.txt");
		    Scanner lectorBase = new Scanner(ficheroConocimiento);
		    while (lectorBase.hasNextLine()) {
		    	String linea = lectorBase.nextLine();
		        tipo_hecho = leerHecho(linea);
		        introducirHecho(tipo_hecho, linea, true);
		    }
		    lectorBase.close();
		} 	catch (FileNotFoundException e) {
				System.out.println("Ha ocurrido un error al leer el fichero de la base de conocimiento");
				e.printStackTrace();
			}
		//LEER HECHOS QUE SE ELIMINAN EN ESTE ESCENARIO EN CONCRETO
		try {
			File ficheroEliminar = new File(fichero_Escenario);
		    Scanner lectorEliminar = new Scanner(ficheroEliminar);
		    while (lectorEliminar.hasNextLine()) {
		    	String linea = lectorEliminar.nextLine();
		        tipo_hecho = leerHecho(linea);
		        if(tipo_hecho== 99) {
		        	string_objetivo = linea.replace("ELIMINAR ", "");
		        	tipo_hecho = leerHecho(string_objetivo);
		        	introducirHecho(tipo_hecho, string_objetivo, false);
		        }
		    }
		    lectorEliminar.close();
	    } 	catch (FileNotFoundException e) {
				System.out.println("Ha ocurrido un error al leer los hechos a eliminar del fichero del escenario");
				e.printStackTrace();
			}
		
		Set<String> elementosAEliminar = eliminar.stream()
                .map(Object::toString)
                .collect(Collectors.toSet());

		instancias.removeIf(instancia -> elementosAEliminar.contains(instancia.toString()));
		//LEER HECHOS QUE SE INTRODUCEN EN ESTE ESCENARIO EN CONCRETO
		tipo_hecho = -1;
		try {
			File ficheroEscenario = new File(fichero_Escenario);
		    Scanner lectorEscenario = new Scanner(ficheroEscenario);
		    while (lectorEscenario.hasNextLine()) {
		    	String linea = lectorEscenario.nextLine();
		        tipo_hecho = leerHecho(linea);
		        if(tipo_hecho== 0) {
		        	string_objetivo = linea.replace("OBJETIVO ", "");
		        	lista_objetivos.add(string_objetivo);
		        }
		        else if(tipo_hecho==99) {	//Aquí ignoramos los hechos eliminar porque ya los hemos leído previamente
		        	continue;
		        }
		        else {
		        	introducirHecho(tipo_hecho, linea, true);
		        }
		    }
		    lectorEscenario.close();
		} 	catch (FileNotFoundException e) {
				System.out.println("Ha ocurrido un error al leer los hechos a introducir del fichero del escenario");
				e.printStackTrace();
			}
	}
		
	public List<Object> getInstancias()
	{
		return new LinkedList<>(instancias);
	}
	
	public Object get(String nombre)
	{
		for(Object instancia: instancias)
		{
			
			if(instancia instanceof Ser)
			{
				if(((Ser) instancia).getNombre().equals(nombre))
					return instancia;
			}
			else if(instancia instanceof Objeto)
			{
				if(((Objeto) instancia).getNombre().equals(nombre))
					return instancia;
			}
			else if(instancia instanceof Capacidad)
			{
				if(((Capacidad) instancia).getNombre().equals(nombre))
					return instancia;
			}
			else if(instancia instanceof Localizacion)
			{
				if(((Localizacion) instancia).getNombre().equals(nombre))
					return instancia;
			}
		}
		return null;
	}
	
	
	public List<String> getObjetivos() {
		return lista_objetivos;
	}
	
	public Dictionary<String, Integer> leerDiccionarioHechos() {	//Con esta función leemos el diccionario de hechos, que asocia a cada tipo de hecho un código para saber cómo crear las instancias
		Dictionary<String, Integer> diccionario_hechos = new Hashtable<String, Integer>();
		
		try {
			File myObj = new File("Diccionario_Hechos.txt");
		    Scanner myReader = new Scanner(myObj);
		    while (myReader.hasNextLine()) {
		    	String linea = myReader.nextLine();
		    	String[] linea_dividida = linea.split(" ");
		       diccionario_hechos.put(linea_dividida[0], Integer.parseInt(linea_dividida[1]));
		    }
		    myReader.close();
		} 	catch (FileNotFoundException e) {
				System.out.println("An error occurred.");
				e.printStackTrace();
			}
		return diccionario_hechos;
	}
	
	public int leerHecho(String linea) {	//Leemos el hecho para obtener su código y mas adelante ver cómo procesarlo
		String[] linea_dividida = linea.split(" ");
		int codigo_hecho = 0;
		int num_codigos = 0;
		if(linea_dividida[0].contains("OBJETIVO")) {
			return 0;
		}
		if(linea_dividida[0].contains("ELIMINAR")) {
			return 99;
		}
		if(linea_dividida.length>3) {
			return -1;
		}
		for(int i=0;i<linea_dividida.length;i++) {
			if(((Hashtable<String, Integer>) diccionario_hechos).containsKey(linea_dividida[i])) {
				num_codigos++;
				codigo_hecho = diccionario_hechos.get(linea_dividida[i]);
			}
		}
		if(num_codigos>1) {
			return -2;
		}
		if(num_codigos==0) {
			return -3;
		}
		return codigo_hecho;
	}
	
	public int introducirHecho(int tipo_hecho, String linea, boolean trueIntroduceFalseElimina) {
		String[] linea_dividida = linea.split(" ");
		switch (tipo_hecho) {
		 	case -3:	//ERROR: Hecho con demasiadas palabras clave
		 		//System.out.println("ERROR: Hecho sin ninguna palabra clave, sera ignorado: "+linea);
				break;
			case -2:	//ERROR: Hecho sin ninguna palabra clave
				//System.out.println("ERROR: Hecho con demasiadas palabras clave, sera ignorado: "+linea);
				break;
			case -1:	//ERROR: Hecho con demasiados argumentos
				//System.out.println("ERROR: Hecho con demasiados argumentos, sera ignorado: "+linea);
				break;
			case 0:	//HECHO OBJETIVO
				string_objetivo = linea.replace("OBJETIVO ", "");
				
				break;
			case 1:	//DiosMayor
				Localizacion localizacionDiosMayor = new Localizacion("Hogar"+linea_dividida[1]);
				DiosMayor diosmayor = new DiosMayor(linea_dividida[1], localizacionDiosMayor);
				if(trueIntroduceFalseElimina){
					
					Esta estaDiosMayor = new Esta(diosmayor, localizacionDiosMayor);
					seres.add(diosmayor);
					instancias.add(diosmayor);
					instancias.add(localizacionDiosMayor);
					instancias.add(estaDiosMayor);
				}
				else {
					eliminar.add(diosmayor);
				}
				break;
				
			case 2:	//DiosMenor
				Localizacion localizacionDiosMenor = new Localizacion("Hogar"+linea_dividida[1]);
				DiosMenor diosmenor = new DiosMenor(linea_dividida[1], localizacionDiosMenor);
				if(trueIntroduceFalseElimina){
					
					Esta estaDiosMenor = new Esta(diosmenor, localizacionDiosMenor);
					seres.add(diosmenor);
					instancias.add(diosmenor);
					instancias.add(localizacionDiosMenor);
					instancias.add(estaDiosMenor);
				}
				else {
					eliminar.add(diosmenor);
				}
				break;
		
			case 3:	//Heroe
				Localizacion localizacionHeroe = new Localizacion("Hogar"+linea_dividida[1]);
				Heroe heroe = new Heroe(linea_dividida[1], localizacionHeroe);
				if(trueIntroduceFalseElimina){
					
					Esta estaHeroe = new Esta(heroe, localizacionHeroe);
					seres.add(heroe);
					instancias.add(heroe);
					instancias.add(localizacionHeroe);
					instancias.add(estaHeroe);
				}
				else {
					eliminar.add(heroe);
				}
				break;
			
			case 4:	//Semidios
				Localizacion localizacionSemiDios = new Localizacion("Hogar"+linea_dividida[1]);
				Semidios semidios = new Semidios(linea_dividida[1], localizacionSemiDios);
				if(trueIntroduceFalseElimina){
					
					Esta estaSemiDios = new Esta(semidios, localizacionSemiDios);
					
					seres.add(semidios);
					instancias.add(semidios);
					
					instancias.add(localizacionSemiDios);
					instancias.add(estaSemiDios);
				}
				else {
					eliminar.add(semidios);
				}
				break;
			
			case 5:	//Humano
				Localizacion localizacionHumano = new Localizacion("Hogar"+linea_dividida[1]);
				Humano humano = new Humano(linea_dividida[1], localizacionHumano);
				if(trueIntroduceFalseElimina){
					
					Esta estaHumano = new Esta(humano, localizacionHumano);
					seres.add(humano);
					instancias.add(humano);
					instancias.add(localizacionHumano);
					instancias.add(estaHumano);
				}
				else {
					eliminar.add(humano);
				}
				break;
			
			case 6:	//Criatura_normal
				Localizacion localizacionCriaturaNormal = new Localizacion("Hogar"+linea_dividida[1]);
				CriaturaNormal criaturanormal = new CriaturaNormal(linea_dividida[1], TipoCriatura.TERRESTRE, localizacionCriaturaNormal);
				if(trueIntroduceFalseElimina){
					
					Esta estaCriaturaNormal = new Esta(criaturanormal, localizacionCriaturaNormal);
					seres.add(criaturanormal);
					instancias.add(criaturanormal);
					instancias.add(localizacionCriaturaNormal);
					instancias.add(estaCriaturaNormal);
				}
				else {
					eliminar.add(criaturanormal);
				}
				break;
			
			case 7:	//Criatura_mitologica
				Localizacion localizacionCriaturaMitologica = new Localizacion("Hogar"+linea_dividida[1]);
				CriaturaMitologica criaturamitologica = new CriaturaMitologica(linea_dividida[1], TipoCriatura.TERRESTRE, localizacionCriaturaMitologica);
				if(trueIntroduceFalseElimina){
					
					Esta estaCriaturaMitologica = new Esta(criaturamitologica, localizacionCriaturaMitologica);
					seres.add(criaturamitologica);
					instancias.add(criaturamitologica);
					instancias.add(localizacionCriaturaMitologica);
					instancias.add(estaCriaturaMitologica);
				}
				else {
					eliminar.add(criaturamitologica);
				}
				
				break;
			
			case 8:	//Objeto_normal
				ObjetoNormal objetonormal = new ObjetoNormal(linea_dividida[1]);
				if(trueIntroduceFalseElimina){
					objetos.add(objetonormal);
					instancias.add(objetonormal);
				}
				else {
					eliminar.add(objetonormal);
				}
				break;
			
			case 9:	//Objeto_mitologico
				ObjetoMitologico objetomitologico = new ObjetoMitologico(linea_dividida[1]);
				if(trueIntroduceFalseElimina){
					objetos.add(objetomitologico);
					instancias.add(objetomitologico);
				}
				else {
					eliminar.add(objetomitologico);
				}
				break;
			
			case 10:	//Capacidad
				Capacidad capacidad = new Capacidad(linea_dividida[1]);
				if(trueIntroduceFalseElimina){
					capacidades.add(capacidad);
					instancias.add(capacidad);
				}
				else {
					eliminar.add(capacidad);
				}
				break;
				
			case 11:	//Domina
				Capacidad capacidad_1 = (Capacidad)get(linea_dividida[2]);
				if(capacidad_1==null) {
					System.out.println("La capacidad "+linea_dividida[2]+" no se ha introducido previamente");
				}
				if(get(linea_dividida[0]) instanceof Ser) {
					Ser ser_capaz = (Ser)get(linea_dividida[0]);
					Domina domina = new Domina(ser_capaz, (Capacidad)get(linea_dividida[2]));
					if(trueIntroduceFalseElimina){
						relaciones.add(domina);
						instancias.add(domina);
					}
					else {
						eliminar.add(domina);
					}
				}
				else if(get(linea_dividida[0]) instanceof ObjetoMitologico) {
					Objeto objeto_capaz = (ObjetoMitologico)get(linea_dividida[0]);
					Domina domina = new Domina(objeto_capaz, (Capacidad)get(linea_dividida[2]));
					if(trueIntroduceFalseElimina){
						relaciones.add(domina);
						instancias.add(domina);
					}
					else {
						eliminar.add(domina);
					}
				}
				else if(get(linea_dividida[0]) instanceof ObjetoNormal) {
					Objeto objeto_capaz = (ObjetoNormal)get(linea_dividida[0]);
					Domina domina = new Domina(objeto_capaz, (Capacidad)get(linea_dividida[2]));
					if(trueIntroduceFalseElimina){
						relaciones.add(domina);
						instancias.add(domina);
					}
					else {
						eliminar.add(domina);
					}
				}
				else {
					System.out.println("Solo seres u objetos pueden dominar una capacidad");
					break;
				}
				
				break;
				
			case 12:	//Debil
				Criatura criatura_debil = (Criatura)get(linea_dividida[0]);
				Capacidad debilidad = (Capacidad)get(linea_dividida[2]);
				Debil debil = new Debil(criatura_debil, debilidad);
				if(trueIntroduceFalseElimina){
					relaciones.add(debil);
					instancias.add(debil);
				}
				else {
					eliminar.add(debil);
				}
				
				break;
				
			case 13:	//Enamora
				Ser sujeto_enamorado = (Ser)get(linea_dividida[0]);
				Ser sujeto_enamorador = (Ser)get(linea_dividida[2]);
				Enamora enamora = new Enamora(sujeto_enamorado, sujeto_enamorador);
				if(trueIntroduceFalseElimina){
					relaciones.add(enamora);
					instancias.add(enamora);
				}
				else {
					eliminar.add(enamora);
				}
				
				break;
				
			case 14:	//Capacidad_petrificar
				Ser sujeto_domador = (Ser)get(linea_dividida[0]);
				Criatura criatura_domada = (Criatura)get(linea_dividida[2]);
				Doma doma = new Doma(sujeto_domador, criatura_domada);
				if(trueIntroduceFalseElimina){
					relaciones.add(doma);
					instancias.add(doma);
				}
				else {
					eliminar.add(doma);
				}
				
				break;
				
			case 15:	//Titan
				Localizacion localizacionTitan = new Localizacion("Hogar"+linea_dividida[1]);
				Titan titan = new Titan(linea_dividida[1], localizacionTitan);
				if(trueIntroduceFalseElimina){
					
					Esta estaTitan = new Esta(titan, localizacionTitan);
					seres.add(titan);
					instancias.add(titan);
					instancias.add(localizacionTitan);
					instancias.add(estaTitan);
				}
				else {
					eliminar.add(titan);
				}
				
				break;
				
			case 16:	//Ofrece_favor / Favor
				Dios emisor_favor = (Dios)get(linea_dividida[0]);
				Mortal receptor_favor = (Mortal)get(linea_dividida[2]);
				Favorece favorece = new Favorece(emisor_favor, receptor_favor);
				if(trueIntroduceFalseElimina){
					relaciones.add(favorece);
					instancias.add(favorece);
				}
				else {
					eliminar.add(favorece);
				}
				
				break;
				
			case 17:	//Tiene_enojo_de / Enojo
				Ser emisor_enojo = (Ser)get(linea_dividida[0]);
				Mortal receptor_enojo = (Mortal)get(linea_dividida[2]);
				Enojado enojadocon = new Enojado(emisor_enojo, receptor_enojo);
				if(trueIntroduceFalseElimina){
					relaciones.add(enojadocon);
					instancias.add(enojadocon);
				}
				else {
					eliminar.add(enojadocon);
				}
				
				break;
				
			case 18:	//Posee_objeto
				Ser poseedor = (Ser)get(linea_dividida[0]);
				Objeto poseido = (Objeto)get(linea_dividida[2]);
				Posee posee = new Posee(poseedor, poseido);
				if(trueIntroduceFalseElimina){
					relaciones.add(posee);
					instancias.add(posee);
				}
				else {
					eliminar.add(posee);
				}
				
				break;
				
			case 19:	//Es_hijo_de / Padre
				Ser sujeto_padre = (Ser)get(linea_dividida[0]);
				Ser sujeto_hijo = (Ser)get(linea_dividida[2]);
				Padre padre = new Padre(sujeto_padre, sujeto_hijo);
				if(trueIntroduceFalseElimina){
					relaciones.add(padre);
					instancias.add(padre);
				}
				else {
					eliminar.add(padre);
				}
				
				break;
				
			case 20:	//Tiene_localizado_a / Localiza
				Ser sujeto_localizador = (Ser)get(linea_dividida[0]);
				Ser sujeto_localizado = (Ser)get(linea_dividida[2]);
				Localiza localiza = new Localiza(sujeto_localizador, sujeto_localizado);
				if(trueIntroduceFalseElimina){
					relaciones.add(localiza);
					instancias.add(localiza);
				}
				else {
					eliminar.add(localiza);
				}
				
				break;
				
			case 21:	//Ha_matado_a / Mata
				Ser sujeto_asesino = (Ser)get(linea_dividida[0]);
				Ser sujeto_muerto = (Ser)get(linea_dividida[2]);
				Mata mata = new Mata(sujeto_asesino, sujeto_muerto);
				if(trueIntroduceFalseElimina){
					relaciones.add(mata);
					instancias.add(mata);
				}
				else {
					eliminar.add(mata);
				}
				
				break;
				
			case 22:	//Ha_liberado_a / Libera
				Ser sujeto_liberador = (Ser)get(linea_dividida[0]);
				Ser sujeto_liberado = (Ser)get(linea_dividida[2]);
				Libera libera = new Libera(sujeto_liberador, sujeto_liberado);
				if(trueIntroduceFalseElimina){
					relaciones.add(libera);
					instancias.add(libera);
				}
				else {
					eliminar.add(libera);
				}
				
				break;
				
			case 23:	//Ha_apresado_a / Apresa
				Ser sujeto_apresador = (Ser)get(linea_dividida[0]);
				Ser sujeto_apresado = (Ser)get(linea_dividida[2]);
				Apresa apresa = new Apresa(sujeto_apresador, sujeto_apresado);
				if(trueIntroduceFalseElimina){
					relaciones.add(apresa);
					instancias.add(apresa);
				}
				else {
					eliminar.add(apresa);
				}
				break;
			case 24:	//Criatura terrestre
				if(get(linea_dividida[1]) instanceof Criatura) {
					((Criatura)get(linea_dividida[1])).setTipoCriatura(TipoCriatura.TERRESTRE);
				}
				
				break;
			case 25:	//Criatura marina
				if(get(linea_dividida[1]) instanceof Criatura) {
					((Criatura)get(linea_dividida[1])).setTipoCriatura(TipoCriatura.MARINA);
				}
				break;
			case 26:	//Localizacion
				Localizacion localizacion= new Localizacion(linea_dividida[1]);
				if(trueIntroduceFalseElimina){
					//seres.add(localizacion);
					instancias.add(localizacion);
				}
				else {
					eliminar.add(localizacion);
				}
				
				break;
				
			case 27:	//Conoce
				Ser sujetoConocedor = (Ser)get(linea_dividida[0]);
				Localizacion localizacionConocida= (Localizacion)get(linea_dividida[2]);
				Conoce conoce= new Conoce(sujetoConocedor, localizacionConocida);
				if(trueIntroduceFalseElimina){
					relaciones.add(conoce);
					instancias.add(conoce);
				}
				else {
					eliminar.add(conoce);
				}
				
				break;
				
			case 28:	//Esta
				Ser sujetoEsta = (Ser)get(linea_dividida[0]);
				Localizacion localizacionActual= (Localizacion)get(linea_dividida[2]);
				Esta esta= new Esta(sujetoEsta, localizacionActual);
				if(trueIntroduceFalseElimina){
					relaciones.add(esta);
					instancias.add(esta);
				}
				else {
					eliminar.add(esta);
				}
				
				break;
				
			case 29:	//HaEstado
				Ser sujetoHaEstado = (Ser)get(linea_dividida[0]);
				Localizacion localizacionPasada= (Localizacion)get(linea_dividida[2]);
				HaEstado haestado= new HaEstado(sujetoHaEstado, localizacionPasada);
				if(trueIntroduceFalseElimina){
					relaciones.add(haestado);
					instancias.add(haestado);
				}
				else {
					eliminar.add(haestado);
				}
				
				break;
				
			case 30:	//QuiereCapacidad
				Ser sujetoQuiereCapacidad = (Ser)get(linea_dividida[0]);
				Capacidad capacidadQuerida = (Capacidad)get(linea_dividida[2]);
				QuiereCapacidad quierecapacidad = new QuiereCapacidad(sujetoQuiereCapacidad, capacidadQuerida);
				if(trueIntroduceFalseElimina){
					relaciones.add(quierecapacidad);
					instancias.add(quierecapacidad);
				}
				else {
					eliminar.add(quierecapacidad);
				}
				
				break;
				
			case 31:	//QuiereIr
				Ser sujetoQuiereLocalizacion = (Ser)get(linea_dividida[0]);
				Localizacion localizacionQuerida = (Localizacion)get(linea_dividida[2]);
				QuiereIr quierelocalizacion = new QuiereIr(sujetoQuiereLocalizacion, localizacionQuerida);
				if(trueIntroduceFalseElimina){
					relaciones.add(quierelocalizacion);
					instancias.add(quierelocalizacion);
				}
				else {
					eliminar.add(quierelocalizacion);
				}
				
				break;
				
			case 32:	//QuiereLiberar
				Ser sujetoQuiereLiberar = (Ser)get(linea_dividida[0]);
				Ser sujetoALiberar = (Ser)get(linea_dividida[2]);
				QuiereLiberar quiereliberar = new QuiereLiberar(sujetoQuiereLiberar, sujetoALiberar);
				if(trueIntroduceFalseElimina){
					relaciones.add(quiereliberar);
					instancias.add(quiereliberar);
				}
				else {
					eliminar.add(quiereliberar);
				}
				
				break;
				
			case 33:	//QuiereLocalizar
				Ser sujetoQuiereLocalizar = (Ser)get(linea_dividida[0]);
				Ser sujetoALocalizar = (Ser)get(linea_dividida[2]);
				QuiereLocalizar quierelocalizar = new QuiereLocalizar(sujetoQuiereLocalizar, sujetoALocalizar);
				if(trueIntroduceFalseElimina){
					relaciones.add(quierelocalizar);
					instancias.add(quierelocalizar);
				}
				else {
					eliminar.add(quierelocalizar);
				}
				
				break;
				
			case 34:	//QuiereMatar
				Ser sujetoQuiereMatar = (Ser)get(linea_dividida[0]);
				Ser sujetoAMatar = (Ser)get(linea_dividida[2]);
				QuiereMatar quierematar = new QuiereMatar(sujetoQuiereMatar, sujetoAMatar);
				if(trueIntroduceFalseElimina){
					relaciones.add(quierematar);
					instancias.add(quierematar);
				}
				else {
					eliminar.add(quierematar);
				}
				
				break;
				
			case 35:	//QuiereObjeto
				Ser sujetoQuiereObjeto = (Ser)get(linea_dividida[0]);
				Objeto objetoQuerido = (Objeto)get(linea_dividida[2]);
				QuiereObjeto quiereobjeto = new QuiereObjeto(sujetoQuiereObjeto, objetoQuerido);
				if(trueIntroduceFalseElimina){
					relaciones.add(quiereobjeto);
					instancias.add(quiereobjeto);
				}
				else {
					eliminar.add(quiereobjeto);
				}
				
				break;
				
			case 36:	//QuiereRobar
				Ser sujetoLadron = (Ser)get(linea_dividida[0]);
				Ser sujetoRobado = (Ser)get(linea_dividida[2]);
				QuiereRobar quiererobar = new QuiereRobar(sujetoLadron, sujetoRobado);
				if(trueIntroduceFalseElimina){
					relaciones.add(quiererobar);
					instancias.add(quiererobar);
				}
				else {
					eliminar.add(quiererobar);
				}
				
				break;
				
			case 37:	//PuedeIr
				Ser sujetoPuedeIr = (Ser)get(linea_dividida[0]);
				Localizacion localizacionCapaz = (Localizacion)get(linea_dividida[2]);
				PuedeIr puedeir = new PuedeIr(sujetoPuedeIr, localizacionCapaz);
				if(trueIntroduceFalseElimina){
					relaciones.add(puedeir);
					instancias.add(puedeir);
				}
				else {
					eliminar.add(puedeir);
				}
				
				break;
				
			case 38:	//PuedeMatar
				Ser sujetoPuedeMatar = (Ser)get(linea_dividida[0]);
				Ser sujetoAMorir = (Ser)get(linea_dividida[2]);
				PuedeMatar puedematar = new PuedeMatar(sujetoPuedeMatar, sujetoAMorir);
				if(trueIntroduceFalseElimina){
					relaciones.add(puedematar);
					instancias.add(puedematar);
				}
				else {
					eliminar.add(puedematar);
				}
				
				break;
				
			case 39:	//PuedeRobar
				Ser sujetoLadronCapaz = (Ser)get(linea_dividida[0]);
				Ser sujetoRobadoCapaz = (Ser)get(linea_dividida[2]);
				PuedeRobar puederobar = new PuedeRobar(sujetoLadronCapaz, sujetoRobadoCapaz);
				if(trueIntroduceFalseElimina){
					relaciones.add(puederobar);
					instancias.add(puederobar);
				}
				else {
					eliminar.add(puederobar);
				}
				
				break;
			case 40:	//TieneInnato
				Ser sujetoInnato = (Ser)get(linea_dividida[0]);
				Capacidad capacidadInnata = (Capacidad)get(linea_dividida[2]);
				TieneInnato tieneinnato = new TieneInnato(sujetoInnato, capacidadInnata);
				if(trueIntroduceFalseElimina){
					relaciones.add(tieneinnato);
					instancias.add(tieneinnato);
				}
				else {
					eliminar.add(tieneinnato);
				}
				
				break;
				
			default:
				break;
		}

		return 0;
	}
	
}
