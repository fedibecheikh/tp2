package atelierPOO2;

public class Point {
	private char nom;
	private int abs;
	private int ord;
public char getNom(){
	return nom;
}
public int getAbssice() {
	return abs;
	}
public int getOrdonnees() {
	return ord;
}

public Point(char nom  ) {
	nom=getNom();
}
public Point(char nom , int abs ) {
	nom=getNom();
	abs=getAbssice();
}
public Point(char nom , int abs , int ord) {
	this.nom=nom;
	this.abs=abs;
	this.ord=ord;
}

public void Affiche() {
	System.out.println(getNom()+"("+getAbssice()+","+getOrdonnees()+")");
}

public void TranslHoriz(int a) {
	abs +=a;
}
public void TranslVert(int a) {
	ord +=a;
}
public void Translation(int a,int b) {
	abs +=a;
	ord +=b;
}

public boolean coincide (Point p) {
	return p.abs == abs && p.ord ==ord;
}

public void setNom(char nom ) {
	this.nom=nom;
}
public void setAbscisse(int abs ) {
	this.abs=abs;
}
public void setOrdonnée(int ord ) {
	this.ord=ord;
}
}
