package org.acme.users;

import javax.transaction.Transactional;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @GET
    public List<User> list() {
        return User.listAll();
    }

    @GET
    @Path("{id}")
    public Response getById(@PathParam("id") Long id) {
        User user = User.findById(id);
        if (user == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(user).build();
    }

    public static class CreateUserRequest {
        @javax.validation.constraints.NotBlank
        public String name;

        @javax.validation.constraints.NotBlank
        @javax.validation.constraints.Email
        public String email;
    }

    @POST
    @Transactional
    public Response create(@Valid CreateUserRequest req) {
        Optional<User> existing = User.find("email", req.email).firstResultOptional();
        if (existing.isPresent()) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(java.util.Collections.singletonMap("error", "Email already exists"))
                    .build();
        }

        User user = new User(req.name, req.email);
        user.persist();
        return Response.created(URI.create("/users/" + user.id)).entity(user).build();
    }
}
