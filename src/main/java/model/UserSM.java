package model;

import java.util.Arrays;

public class UserSM {
	 private static int nbPubInit;
	 private String id ; 
	 private String email ;
	 private int nbPublications=0;
	public void setPublications(Video[] publications) {
		this.publications = publications;
	}
	private  Video[] publications ; 
	
	public Video[] getList() {
		return publications;
	}
	public void setList(Video[] list) {
		this.publications = list;
	}
	public UserSM(String id, String email) {
		
		this.id = id;
		this.email = email;
		publications = new Video[nbPubInit];
		// Initialisation du tableau avec la taille définie
	}
	public static void setNbPubInit(int nbPubInit) {
		UserSM.nbPubInit = nbPubInit;
	}
	 public void ajouterPublication(Video video) {
	        if (nbPublications >= publications.length) {
	            // Redimensionner le tableau
	            Video[] nouveauTableau = Arrays.copyOf(publications, publications.length*2);
	            
	            this.setPublications(nouveauTableau);
	        }
	        publications[nbPublications] = video;
	        nbPublications++;
	    }
	@Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("UserSM :\n");
        sb.append("Id : ").append(id).append("\n");
        sb.append("Email : ").append(email).append(", \n");
        sb.append("Nombre de publications : ").append(nbPublications).append("\n");
        sb.append("Taille de la collection de publications : ").append(publications.length).append("\n");
        
        if (nbPublications > 0) {
            sb.append("Publications : \n");
            for (int i = 0; i < nbPublications; i++) {
                sb.append(publications[i].toString()).append("\n");
            }
        }
        
        return sb.toString();
    }
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
	
	

}
