package modelo.dao;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import modelo.entities.Persona;

public class PersonaDAO {
	private static List<Persona> personas;
	
	 public void crear(Persona p) {
		 getAll().add(p);
	 }
	 
	 public void update(Persona p) {
		 for (int i = 0; i < getAll().size(); i++) {
			 if (Objects.equals(personas.get(i).getId(), p.getId())) {
				 personas.set(i, p);
				 break;
			 }	
		 }
	 }
	 
	 public void delete(int id) {
		 for (int i = 0; i < getAll().size(); i++) {
			 if (personas.get(i).getId()==id) {
				 personas.remove(i);
				 break;
			 }
		 }
	 }
	 
	 public Persona getByCedula(String c) {
		 for (Persona persona : getAll()) {
			 if (Objects.equals(persona.getCedula(), c)) {
				 return persona;
			 }
		 }
		return null;
	 }
	 
	 public List<Persona> getAll() {
		 if(personas==null) {
			 personas = new ArrayList<>();
			 personas.add(new Persona(1, "Juan", "1234567890", 30));
			 personas.add(new Persona(2, "Maria", "0987654321", 25));
		 }
		 return personas;
	 }
}
