package scola;

import java.util.*;
import java.math.*;

public class Main{
	public static Scanner in = new Scanner(System.in);
	//lo metto generale per tutti gli esercizi a sto punto
	//tanto viene usato praticamente da tutti
	public static void main(String[] args) {
		EserciziFunzione.start();
	}

	public static class EserciziFunzione{
		public static void start(){
			E26.start();
		}

		public static class E1{

			public static int read(String strong){
				System.out.println(strong);
				return in.nextInt();
			}
			public static int somma(int a,int b) {return a+b;}
			public static void start() {
				int x=0;
				int numeroCorrente=0;
				do {
					numeroCorrente=read("inserisci numero");
					x=somma(x,numeroCorrente);
				}while(numeroCorrente!=0);
				System.out.println(x);
			}
		}
		public static class EserciziConversioniBasi{

			public static void start() {
				int x=0;
				do {
					do {
						System.out.println("inserisci numero");
						x=in.nextInt();
					}while(x<0);
					if(x!=0) {
						//esercizi
					}


				}while(x!=0);
			}

			public static String _10aBase(int x,int b) {
				String numero="";
				int resto=0;
				while(x!=0) {
					resto=x%b;
					x/=b;
					if(resto<10) numero=(char)('0'+resto)+numero;
					else numero=(char)('A'+(resto%10))+numero;

				}
				return numero;
			}

			public static class E2{
				public static void start(int n) {
					char scelta=' ';
					System.out.println("Hai inserito "+n+"!");
					System.out.println("Come lo vuoi convertire?");
					System.out.println("B=binario O=ottale E=Esadecimale");
					do {
						System.out.println("inserisci scelta");
						scelta=in.next().charAt(0);
					}while(!(scelta=='B' || scelta=='O' || scelta=='E'));

					System.out.println("numero convertito");
					if(scelta=='E') System.out.println(_10aBase(n,16));
					else if(scelta=='O') System.out.println(_10aBase(n,8));
					else System.out.println(_10aBase(n,2));
				}
			}

			public static class E3{
				public static void start(int n) {
					int base=0;
					System.out.println("Hai inserito "+n+"!");
					System.out.println("in che base lo vuoi convertire? (2-16)");
					do {
						System.out.println("inserisci base");
						base=in.nextInt();
					}while(base<2 || base>16);

					System.out.println(_10aBase(n,base));

				}
			}

			public static class E4{
				public static void start(int n) {
					System.out.println("decimale");
					System.out.println(n);
					System.out.println("binario");
					System.out.println(_10aBase(n,2));
					System.out.println("ottale");
					System.out.println(_10aBase(n,8));
					System.out.println("esadecimale");
					System.out.println(_10aBase(n,16));
				}
			}




		}
		public static class E5{
			public static void start() {
				int n=0;
				do {
					System.out.println("inserisci numero");
					n=in.nextInt();
				}while(n<0);
				System.out.println(factorial(n));
			}

			public static int factorial(int n) {
				int result=1;
				for(int i=1;i<=n;i++) {
					result*=i;
				}
				return result;
			}
		}

		public static class E6{
			public static void start() {
				System.out.println("inserisci stringa");
				String s = in.nextLine();
				System.out.println(maiuscolo(s));
			}
			public static String maiuscolo(String strong) {
				return strong.toUpperCase();
			}
		}

		public static class E7{
			public static void start() {
				System.out.println("inserisci anno");
				int anno=in.nextInt();
				if(anno>=0) {
					if(bisestile(anno)) {
						System.out.println("bisestile");
					}
					else {
						System.out.println("non bisestile");
					}
				}
			}

			public static boolean bisestile(int n) {
				return n%4==0 && !(n%100==0) || n%400==0;
			}
		}

		public static class E8{
			public static void start() {

				int trovato=0;
				int n=0;
				while(trovato!=3) {
					n++;
					if(perfetto(n)) {
						System.out.println(n);
						trovato++;
					}
				}
			}

			public static boolean perfetto(int n) {
				int somma=0;
				for(int i=1;i<n/2;i++) {
					if(n%i==0) {
						somma+=i;
					}
				}
				return somma==n;
			}
		}

		public static class E9{
			public static void start() {
				System.out.println("inserisci stringa");
				String s = in.nextLine();
				System.out.println(lung(s));
			}
			public static int lung(String strong) {return strong.length();}
		}

		public static class EsericiziNumeriPrimi{
			public static void start() {

			}
			public static boolean primo(int n) {
				for(int i=2;i<n/2;i++) {
					if(n%i==0) return false;
				}
				return true;
			}
			public static class E10{
				public static void start() {
					System.out.println("inserisci num");
					int num=in.nextInt();
					System.out.println((primo(num) ? "primo" : "composito"));
				}
			}
			public static class E11{
				public static void start() {
					System.out.println("inserisci n");
					int n=in.nextInt();
					for(int i=1;i<=n;i++) {
						if(primo(i)) System.out.println(i);
					}
				}
			}
			public static class E12{
				public static void start() {
					System.out.println("inserisci n");
					int n=in.nextInt();
					int conta=0;
					int x=0;
					while(conta<n) {
						x++;
						if(primo(x)) {
							System.out.println(x);
							conta++;
						}
					}

				}
			}

			public static class E13{
				public static void start() {
					int conta=0;
					int n=0;
					while(conta<10) {
						n++;
						if(primo(n) && primo(n+2)) {
							System.out.println(n+" "+(n+2));
							n+=2;
							conta++;
						}
					}

				}
			}
		}


		public static class E14{
			public static void start() {
				int base=0,esponente=0;
				char scelta=' ';
				System.out.println("inserisci base");
				base=in.nextInt();
				System.out.println("inserisci esponente");
				esponente=in.nextInt();
				in.nextLine();
				System.out.println("risultato="+esp(base,esponente));
				do {
					System.out.println("vuoi cambiare base? (y/n)");
					scelta=in.next().charAt(0);
				}while(!(scelta=='y' || scelta=='n'));

				if(scelta=='y') {
					System.out.println("inserisci nuova base");
					base=in.nextInt();
				}

				do {
					System.out.println("vuoi cambiare esponente? (y/n)");
					scelta=in.next().charAt(0);
				}while(!(scelta=='y' || scelta=='n'));

				if(scelta=='y') {
					System.out.println("inserisci nuova base");
					esponente=in.nextInt();
				}

				System.out.println("risultato="+esp(base,esponente));
			}

			public static int esp(int b,int e) {
				int x=b;
				for(int i=2;i<e;i++) {
					x*=b;
				}
				return x;
			}
		}

		public static class E15{
			final public static double appross=0.000005;
			public static double f(double x) {
				return x*x-2;
			}
			public static double f1(double x) {
				return 2*x;
			}
			public static double bisezione(double a,double b) {
				double medio=0;
				while(Math.abs(f(medio))<appross) {
					if(f(medio)>0) {
						b=medio;
					}
					else a=medio;
					medio=(a+b)/(double)2;
				}

				return medio;
			}
			public static double tangenti(double x) {
				while(Math.abs(f(x))<appross) {
					x=x-f(x)/f1(x);
				}
				return x;
			}
			public static void start() {
				System.out.println("soluzione="+Math.sqrt(2));
				System.out.println("bisezione "+bisezione(0,2));
				System.out.println("tangenti "+tangenti(2));
			}


		}

		public static class E16{
			public static void start() {
				int a=leggiInt("inserisci a");
				int b=leggiInt("inserisci b");
				System.out.println(potenza(a,b));
				System.out.println(logb(b));
				System.out.println(loga(a));
				System.out.println(pitgaora(a,b));
			}

			public static int leggiInt(String strong) {
				int x=0;
				do {
					System.out.println(strong);
					x=in.nextInt();
				}while(x<0);
				return x;
			}

			public static double potenza(int a,int b) {return Math.pow(a, b);}
			public static double logb(int b) {return Math.log10(b);}
			public static double loga(int a) {return Math.log(a);}
			public static double pitgaora(int a,int b) {return Math.sqrt(a*a+b*b);}
		}

		public static class E15_{
			public static int x=0;
			public static int y=0;
			public static void start() {
				leggi();
				somma();
				diff();
			}
			public static void leggi() {
				System.out.println("inserisci x");
				x=in.nextInt();
				System.out.println("inserisci y");
				y=in.nextInt();
			}
			public static void somma() {
				System.out.println(x+y);;
			}
			public static void diff() {
				System.out.println(x-y);;
			}
		}
		public static class E16_{
			public static int x=0;
			public static int y=0;
			public static void start() {
				leggi();

			}
			public static void leggi() {
				System.out.println("inserisci x");
				x=in.nextInt();
				System.out.println("inserisci y");
				y=in.nextInt();
			}
			public static void somma() {
				int s=0;
				for(int i=x;i<=y;i++) {//inclusi
					if(i%2!=0) s+=i;
				}
				System.out.println(s);
			}

		}

		public static class E17{
			public static void start() {
				//faccio finta che il controllo c'e
				//e da 3 ore che sto a scrive esercizi semplici
				//su esercizi semplici (per me)
				System.out.println("inserisci a");
				int a=in.nextInt();
				System.out.println("inserisci b");
				int b=in.nextInt();
				System.out.println(MCD(a,b));

			}
			public static int MCD(int a,int b) {
				if(b>a) {
					int t=a;
					a=b;
					b=t;
				}
				int MCD=0;
				for(int i=1;i<a/2;i++) {
					if(a%i==0 && b%i==0) MCD=i;
				}
				return MCD;
			}
		}

		public static class E18{
			public static void start() {
				int conta=0;
				int n=0;
				do {
					n=read();
					if(!dispari(n) && n!=0) {
						conta++;
					}
				}while(!dispari(n));
				System.out.println(conta);
			}
			public static int read() {
				System.out.println("inserisci numero");
				return in.nextInt();
			}
			public static boolean dispari(int n) {
				return Math.abs(n)%2!=0 && n!=0;
				//prendo in considerazioni sia positivi che negativi
				//probabilmente math non serviva ma ce lho messo ugualmente
			}
		}

		public static class E19{
			public static void start() {
				int conta=0;
				int n=0;
				do {
					n=read();
					if(dispari(n)) {
						conta++;
					}
				}while(n!=9999);
				System.out.println(conta);
			}
			public static int read() {
				System.out.println("inserisci numero");
				return in.nextInt();
			}
			public static boolean dispari(int n) {
				return Math.abs(n)%2!=0 && n!=0;
				//prendo in considerazioni sia positivi che negativi
				//probabilmente math non serviva ma ce lho messo ugualmente
			}
		}

		public static class E20{
			public static void start() {
				System.out.println("inserisci n");
				int n=in.nextInt();
				stampa(n);
			}
			public static void stampa(int n) {
				for(int i=2;i<n;i++) {
					if(i%2==0) System.out.println(i);
				}
			}
		}

		public static class E21{
			public static void start() {
				for(int i=1;i<=10;i++) {
					stampa(i);
				}
			}
			public static int quadrato(int n) {
				return n*n;
			}
			public static int cubo(int n) {
				return n*n*n;
			}
			public static void stampa(int n) {
				System.out.println(n+" "+quadrato(n)+" "+cubo(n));
			}
		}

		public static class E22{
			public static void start() {
				for(int i=100;i>=1;i--) {
					if(divisibile5(i)) {
						System.out.println(i);
					}
				}
			}
			public static boolean divisibile5(int n) {
				return n%5==0;
			}
		}

		public static class E23{
			public static void start() {
				int min=0;
				int N = leggi("inserisci N");
				for(int i=0;i<N;i++) {
					int n= leggi("inserisci numero");
					if(n<min || i==0) {
						min=n;
					}
				}
				System.out.println(min);
			}
			public static boolean dispari(int n) {
				return Math.abs(n)%2!=0 && n!=0;
			}
			public static int leggi(String strong) {
				System.out.println(strong);
				return in.nextInt();
			}

		}

		public static class E24{
			public static int leggi() {
				System.out.println("inserisci numero");
				return in.nextInt();
			}	

			public static void start() {
				int a=leggi();
				int b=leggi();
				System.out.println(conta(a,b));
			}

			public static int conta(int a,int b) {
				if(b>a) {
					int t=a;
					a=b;
					b=t;
				}
				int conta=0;
				for(int i=1;i<a/2;i++) {
					if(a%i==0 && b%i==0) conta++;
				}
				return conta;
			}

		}

		public static class E25{
			public static void start() {
				System.out.println("inserisci n");
				int n=in.nextInt();
				stampa(n);
			}
			public static void stampa(int n) {
				for(int i=2;i<n;i++) {
					if(i%3==0) System.out.println(i);
				}
			}
		}

		public static class E26{
			public static void start() {
				int scelta=0;
				do {
					int N = input();
					scelta=scelta();
					menu(N);
					esegui(N);
				}while(scelta!=0);
				
			}
			public static int input() {
				int x=0;
				do {
					System.out.println("inserisci n");
					x=in.nextInt();
				}while(x<1);
				return x;
			}
			public static void riga(int n){
				for(int i=0;i<n;i++) {
					System.out.print("*");
				}
				System.out.println();
			}
			public static void colonna(int n) {
				for(int i=0;i<n;i++) {
					System.out.println("*");
				}
			}
			public static void diagonale(int n) {
				for(int i=0;i<n;i++) {
					for(int j=0;j<i;j++) {
						System.out.print(" ");
					}
					System.out.println("*");
				}
			}
			public static void quadrato(int n) {
				riga(n);
				for(int i=1;i<n-1;i++) {
					System.out.print("*");
					for(int j=1;j<n-1;j++) {
						System.out.print(" ");
					}
					System.out.println("*");
				}
				riga(n);
			}
			public static void triangolo(int n) {
			    for (int i=0; i < n; i++) {
			        for (int j=0; j <= i; j++) {
			            if (j==0 || j==i || i==n - 1) {
			                System.out.print("*");
			            } else {
			                System.out.print(" ");
			            }
			        }
			        System.out.println();
			    }
			}
			
			public static int scelta() {
				int x=0;
				do {
					System.out.println("inserisci opzione(1-6");
					x=in.nextInt();
				}while(x<1 || x>6);
				return x;
			}
			
			public static void menu(int n) {
				System.out.println("scegli opzione da disegnare");
				System.out.println("1.riga lung. "+n);
				System.out.println("2.colonna lung. "+n);
				System.out.println("3.diagonale lung. "+n);
				System.out.println("4. quadrato lato "+n);
				System.out.println("5. triangolo lato "+n);
				System.out.println("6. fine");
			}
			
			public static void esegui(int n){
				switch(n) {
				case 1:
					riga(n); break;
				case 2:
					colonna(n); break;
				case 3:
					diagonale(n); break;
				case 4:
					quadrato(n); break;
				case 5:
					triangolo(n); break;
				default:
					
				}
				
			}
		}
		
		public static class E27{
			public static boolean controlloCoeff=false;
			public static boolean controlloDet=false;
			public static boolean controlloSol=false;
			public static double a=0;
			public static double b=0;
			public static double c=0;
			public static double det=0;
			public static double sol1=0;
			public static double sol2=0;
			public static void start() {
				int scelta=0;
				do {
					menu();
					scelta=scelta();
					esegui(scelta);
				}while(scelta!=0);
			}
			
			public static void esegui(int s) {
				switch(s) {
				case 1:
					leggiCoeff(); break;
				case 2:
					calcoloDet(); break;
				case 3:
					calcoloSol(); break;
				case 4:
					mostraSol(); break;
				case 5:
					reset(); break;
				default:
				}
			}
			
			public static void menu() {
				System.out.println("scegli cosa vuoi fare");
				System.out.println("1.inserisci coefficienti");
				System.out.println("2.calcola delta");
				System.out.println("3.calcola soluzioni");
				System.out.println("4.mostra soluzioni");
				System.out.println("5. resetta");
				System.out.println("6. esci");
			}
			
			public static int scelta() {
				int x=0;
				boolean primo=true;
				do {
					if(!primo) {
						System.out.println("non puoi inserire questo numero");
					}
					System.out.println("inserisci scelta (1-6)");
					x=in.nextInt();
					
				}while(x<1 || x>6);
				return x;
			}
			
			public static void reset() {
				controlloCoeff=false;
				controlloDet=false;
				controlloSol=false;
			}
			public static void leggiCoeff() {
				if(controlloCoeff) {
					System.out.println("coefficienti gia inseriti");
				}
				boolean primo=true;
				do {
					if(!primo) {
						System.out.println("a non puo essere 0");
					}
					System.out.println("inserisci a (!=0)");
					a=in.nextDouble();
					primo=false;
				}while(a==0);
				
				b=in.nextDouble();
				c=in.nextDouble();
				controlloCoeff = true;
			}
			
			public static void calcoloDet() {
				if(!controlloCoeff) {
					System.out.println("devi prima inserire i coefficenti");
				}
				if(controlloDet) {
					System.out.println("delta gia calcolato");
				}
				det = b*b - 4*a*c;
				controlloDet=true;
			}
			public static void calcoloSol() {
				if(!controlloDet) {
					System.out.println("devi prima calcolare il determinante");
				}
				if(controlloSol) {
					System.out.println("soluzioni gia calcolate");
				}
				if(det<0) {System.out.println("non esistono soluzioni reali"); return;}
				
				sol1= (-b-Math.sqrt(det))/(2*a);
				sol2= (-b+Math.sqrt(det))/(2*a);
				controlloSol=true;
			}
			
			public static void mostraSol() {
				if(!controlloSol) {
					System.out.println("devi prima calcolare le soluzioni");
				}
				if(sol1==sol2) {
					System.out.println("x1=x2="+sol1);
				}
				else {
					System.out.println("x1="+sol1);
					System.out.println("x2="+sol2);
				}
				
			}
			
		}
	}

	public class EserciziRicorsione{
		public static class E28_29_30{
			public static void start() {

			}
			public static int somma(int x,int y) {
				if(y==0) return x;
				return 1+somma(x,y-1);
			}
			public static int prodotto(int x,int y) {
				if(y==0) return 0;
				return somma(x,prodotto(x,y-1));
			}
			public static int esponente(int x, int y) {
				if(y==0) return 1;
				return prodotto(x,esponente(x,y-1));
			}

		}

		public static class E31{
			public static int f(int n,int m) {
				if(m==0) return n;
				return 1+f(n,m-1);
			}
		}
		public static class E32{
			public static int f(int n) {
				if(n==0 || n%2!=0) return 0;
				return 1+f(n/2);
			}
		}
		public static class E33{
			public static int f(int n) {
				if(n<10) return n;
				else if(n%2==0) return f(sommaCifre(n));
				return f(n-1);
			}

			public static int sommaCifre(int n) {
				int somma=0;
				while(n!=0) {
					somma+=n%10;
					n/=10;
				}
				return somma;
			}
		}

		public static class E34{
			public static void f(int x) {
				if(x<=0) return;
				System.out.print("+");
				f(x-1);
				System.out.print("-");
			}
		}

		public static class E35{
			public static void start() {
				int n=0;
				do {
					System.out.println("inserisci n");
					n=in.nextInt();
				}while(n<0);

				System.out.println(reverso(n));

			}

			public static int reverso(int n) {
				if(n==0) {
					return 0;
				}
				return n%10+10*reverso((n/10));
			}
		}
	}

}

