package primaClasse;

public class camiciaTest { // Test si aggiunge perchè serve per testare il programma

	public static void main(String[] args) {
		//public perchè deve avviare il programma
		//static rende il metodo main funzionante senza dover creare un oggetto di tipo CamiciaTest
		//void essendo il primo metodo a partire, non può fornire valori di ritorno a monte
		//main nome metodo da scrivere sempre così 
		//String[]args 
		
		//compiti di competenza del main():
		//1) creare istanze/oggetti
		//2) lanciare metodi
		//3) inizializzare variabili 
		
		
		Camicia miaCamicia; //dichiarazione di un oggetto di tipo Camicia, ho creato un riferimento
		miaCamicia = new Camicia(); //creo l'oggetto di tipo camicia con riferimento miaCamicia
		miaCamicia.display(); // invoco il metodo public display() tramite il riferimento
		
		Camicia tuaCamicia = new Camicia(); //dich e creazione di un altro oggetto di tipo Camicia, con riferimento tuaCamicia
		
		tuaCamicia.camiciaID = 1234; // Assegno un valore alla variabile camiciaID di tuaCamicia
		tuaCamicia.descrizione = "Dedicata ai mondiali di calcio 2026";
		tuaCamicia.codiceColore = 'B';
		tuaCamicia.prezzo = 75.33; // i decimali si scrivono con il punto.
		tuaCamicia.disponibili = 90;
		tuaCamicia.display();
		
		
	}

}
