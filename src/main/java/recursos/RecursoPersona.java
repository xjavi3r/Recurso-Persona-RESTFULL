package recursos;

import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import modelo.dao.PersonaDAO;
import modelo.entities.Persona;
import modelo.servicios.PersonaServicio;

@Path("/personas")
public class RecursoPersona {
	private PersonaServicio personaServicio = new PersonaServicio();
	private PersonaDAO personaDAO = new PersonaDAO();

	@GET
	@Path("/{cedula}")
	@Produces(MediaType.APPLICATION_JSON)
	public Persona buscar(@PathParam("cedula") String cedula) {
		return personaServicio.buscarPorCedula(cedula);
	}

	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	public void add(Persona p) {
		personaServicio.agregarCiudadano(p);
	}

	@PUT
	@Consumes(MediaType.APPLICATION_JSON)
	public void update(Persona p) {
		personaServicio.actualizarRegistro(p);
	}

	@DELETE
	@Path("/{id}")
	public void delete(@PathParam("id") int id) {
		personaServicio.darDeBaja(id);
	}

	@GET
	@Produces(MediaType.APPLICATION_JSON)
	public List<Persona> getAll() {
		return personaDAO.getAll();
	}
}
