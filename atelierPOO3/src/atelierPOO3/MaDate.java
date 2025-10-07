package atelierPOO3;
import java.time.Year;

public class MaDate {
	private int jour;
	private int mois;
	private int annee;
public int getJour() {
	return jour;
}
public int getMois() {
	return mois;
}
public int getAnnee() {
	return annee;
}
public MaDate(int jour , int mois , int annee) {
	this.jour=jour;
	this.mois=mois;
	this.annee=annee;
	}
public MaDate(int annee) {
	annee=Year.now().getValue();
}
public void setJour(int jour) {
	this.jour=jour;
}
public void setmois(int mois) {
	this.mois=mois;
}
public void setannee(int annee) {
	this.annee=annee;
}
public String toString() {
    return jour + "/" + mois + "/" + annee;
}
public void ajouterUnJour() {
	int nbjour=0;
	switch(mois) {
	case 1 : nbjour=31 ;break;
	case 2 : nbjour=28 ;break;
	case 3: nbjour=31;break;
	case 4: nbjour=30;break;
	case 5: nbjour=31;break;
	case 6: nbjour=30;break;
	case 7: nbjour=31;break;
	case 8: nbjour=31;break;
	case 9: nbjour=30;break;
	case 10: nbjour=31;break;
	case 11: nbjour=30;break;
	case 12: nbjour=31;break;
	}
	if ((annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0))
         nbjour = 29;
     else 
         nbjour = 28;
	
	if(mois==12 && jour == 31) {
		mois=1;
		annee=annee+1;
		System.out.println("hhhh");
		return ;
	}

	if(jour==nbjour) {
		jour=1;
		mois=mois+1;
		System.out.println("here");
		return ;
	}
	jour++;
}
}
