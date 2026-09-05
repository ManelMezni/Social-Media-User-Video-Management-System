package app;
import model.UserSM;
import model.Video;


public class Main {
		public static void main(String[] args) { 
			
		UserSM.setNbPubInit(2); 
		UserSM util= new UserSM("158","Mohamed@yahoo.fr"); 
		System.out.println(util); 
		System.out.println("---------------");
		/************************************************************************** 
		UserSM : 
		Id : 158 
		Email : Mohamed@yahoo.fr,  
		Nombre de publications : 0 
		Taille de la collection de publications : 2 
		
		**************************************************************************/ 
		Video v1= new Video(util,"Java pour débutants", "09/11/2024 19:05:04");  
		v1.aimer(false); 
		v1.aimer(true); 
		v1.aimer(true); 
		System.out.println(util);
		System.out.println("---------------");
		
		/************************************************************************* 
		UserSM : 
		Id : 158 
		Email : Mohamed@yahoo.fr,  
		Nombre de publications : 1 
		Taille de la collection de publications : 2 
		Publications : 
		Video:  
		  Id : 09112024158190504 
		  Date et heure de publication :09/11/2024 19:05:04 
		  Titre : Java pour débutants 
		  Nombre de J'aime : 2 
		  Nombre de J'aime pas : 1 
		 *************************************************************************/ 
		
		
		 Video v2= new Video(util,"Jakarta EE Partie1", "12/11/2024 09:05:04");  
		 System.out.println(util);   
			System.out.println("---------------");
		 /************************************************************************* 
		  UserSM : 
		 Id : 158 
		 Email : Mohamed@yahoo.fr,  
		 Nombre de publications : 2 
		 Taille de la collection de publications : 2 
		 Publications : 
		 Video:  
		  Id : 09112024158190504 
		  Date et heure de publication :09/11/2024 19:05:04 
		  Titre : Java pour débutants 
		  Nombre de J'aime : 2 
		  Nombre de J'aime pas : 1 
		 Video:  
		  Id : 12112024158090504 
		  Date et heure de publication :12/11/2024 09:05:04 
		  Titre : Jakarta EE Partie1 
		  Nombre de J'aime : 0 
		  Nombre de J'aime pas : 0 
		 *************************************************************************/ 

		
		   
		 Video v3= new Video(util,"Jakarta EE Partie 2", "01/10/2024 15:30:00"); 
		 System.out.println(util); 
			System.out.println("---------------");
		  
		/************************************************************************* 
		  UserSM : 
		 Id : 158 
		 Email : Mohamed@yahoo.fr,  
		 Nombre de publications : 3 
		 Taille de la collection de publications : 4 
		 Publications : 
		 Video:  
		  Id : 09112024158190504 
		  Date et heure de publication :09/11/2024 19:05:04 
		  Titre : Java pour débutants 
		  Nombre de J'aime : 2 
		  Nombre de J'aime pas : 1 
		 Video:  
		  Id : 12112024158090504 
		  Date et heure de publication :12/11/2024 09:05:04 
		Titre : Jakarta EE Partie1 
		Nombre de J'aime : 0 
		Nombre de J'aime pas : 0 
		Video:  
		Id : 15112024158153000 
		Date et heure de publication :15/11/2024 15:30:00 
		Titre : Jakarta EE Partie 2 
		Nombre de J'aime : 0 
		Nombre de J'aime pas : 0 
		*************************************************************************/
	
		 
		 }
		}  

