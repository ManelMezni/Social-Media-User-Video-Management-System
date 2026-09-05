package model;


public class Video {
	private UserSM u ; 
	private String date ; 
	private String titre ;
	private String id ;
	private int jaime ; 
	private int jaimePas ; 
	private static int nbVideos ; 
	public int getJaime() {
		return jaime;
	}
	 public void setJaime(int jaime) {
		 this.jaime = jaime;
	 }
	 public int getJaimePas() {
		 return jaimePas;
	 }
	 public void setJaimePas(int jaimePas) {
		 this.jaimePas = jaimePas;
	 }
	public Video(UserSM u , String titre , String date) {
		this.u = u;
		this.date = date;
		this.titre = titre;
		Video.nbVideos++ ; 
		u.ajouterPublication(this);
}
	public void aimer(boolean test) {
		if(test==false) {
			jaimePas++ ;
		}
		else {
			jaime++;
		}
	}
	public String idGenrater(String date) {
		StringBuilder sb = new StringBuilder();
		String first = date.substring(0,date.indexOf(" ")); 
		first= first.replace("/", "") ; 
		String second = date.substring(date.indexOf(" ")+1); 
		second = second.replace(":", "");
		sb.append(first).append(u.getId()).append(second) ; 
		return sb.toString() ; 
		
	}
	@Override
	public String toString() {
		return "Video [ id= " + idGenrater(date) +  ", date=" + date + ", titre=" + titre + ", jaime=" + jaime
				+ ", jaimePas=" + jaimePas + "]";
	}

	

}
