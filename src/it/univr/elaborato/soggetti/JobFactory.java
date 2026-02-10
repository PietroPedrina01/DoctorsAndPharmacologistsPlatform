package it.univr.elaborato.soggetti;

//Creiamo una Factory per generare l'oggetto della classe concreta, basandoci sulle informazioni date
public class JobFactory {

	//Usiamo il metodo getJob per ottenere un oggetto di tipo Job
	public Job getJob(String username, String JobType) {
		if(JobType == null)
			return null;

		if (JobType.equalsIgnoreCase("Medico"))
			return new Medico(username);
		else if (JobType.equalsIgnoreCase("Farmacologo"))
			return new Farmacologo(username);

		return null;
	}
}