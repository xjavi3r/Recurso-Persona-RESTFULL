package modelo.servicios;

import modelo.dao.PersonaDAO;
import modelo.entities.Persona;

public class PersonaServicio {
	private PersonaDAO personaDAO = new PersonaDAO();

	public Persona buscarPorCedula(String cedula) {
		return personaDAO.getByCedula(cedula);
	}

	public void agregarCiudadano(Persona p) {
		if (p != null) {
			personaDAO.crear(p);
		}
	}

	public void actualizarRegistro(Persona p) {
		if (p != null) {
			personaDAO.update(p);
		}
	}

	public void darDeBaja(int id) {
		personaDAO.delete(id);
	}

	public boolean aplicarCredito(String cedula) {
		Persona persona = personaDAO.getByCedula(cedula);
		return persona != null && persona.getEdad() >= 18;
	}
}
