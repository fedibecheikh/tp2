package atelierPOO;

public class Point {
	
private char id ;
private double abs;
public Point (char c, double x) {
	id = c ;
	abs = x ;
}
public void affiche ()
{ 
	System.out.println("point identifié par "+id+" dabssice "+abs);
}
public void translate (double dx)
{ abs += dx ; }
}
// afficher l id et l abscisse dune point et transleter le point avec une valeur
// les attributs : id,abs les methode un constructeur et une methode void pourafficher et une methode transleter pour calculer la nouvel valeur 