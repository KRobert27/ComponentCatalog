package edu.bbte.idde.krim2255.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.bbte.idde.krim2255.backend.model.Component;
import edu.bbte.idde.krim2255.backend.service.ComponentService;
import edu.bbte.idde.krim2255.backend.service.exceptions.NotFoundServiceException;
import edu.bbte.idde.krim2255.backend.service.exceptions.ServiceException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Collection;
import java.util.Optional;

@Slf4j
@WebServlet("/components")
public class ComponentServlet extends HttpServlet {
    private transient ComponentService componentService;

    private ObjectMapper objectMapper;

    @Override
    public void init() throws ServletException {
        componentService = new ComponentService();
        objectMapper = new ObjectMapper();
        log.info("ComponentServlet initialized.");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        log.info("GET /components");
        String idParam = req.getParameter("id");
        res.setHeader("content-type", "application/json");
        try {
            if (idParam == null) {
                log.info("Getting all components.");
                Collection<Component> components = componentService.findAll();
                objectMapper.writeValue(res.getWriter(), components);
                return;
            }
            Long id = Long.parseLong(idParam);
            log.info("Getting component with ID: {}", id);
            Optional<Component> component = componentService.findById(id);
            if (component.isEmpty()) {
                log.error("Component with ID: {} not found.", id);
                res.setStatus(404);
                objectMapper.writeValue(res.getWriter(), new ErrorMessage("Component not found"));
                return;
            }
            objectMapper.writeValue(res.getWriter(), component.get());
        } catch (NotFoundServiceException e) {
            log.error("Component not found.");
            res.setStatus(404);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Component not found"));
        } catch (ServiceException e) {
            log.error("Error getting component: {}", e.getMessage());
            res.setStatus(500);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Internal server error"));
        } catch (NumberFormatException e) {
            log.error("Invalid ID format: {}", idParam);
            res.setStatus(400);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Invalid ID format"));
        } catch (IOException e) {
            log.error("I/O error: {}", e.getMessage());
            res.setStatus(400);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Invalid I/O error"));
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        log.info("POST /components");
        res.setHeader("content-type", "application/json");
        try {
            log.info("Creating a new component.");
            Component component = new ObjectMapper().readValue(req.getReader(), Component.class);

            if (component.getName() == null || component.getType() == null
                    || component.getPrice() == null || component.getWeight() == null
                    || component.getInStock() == null) {
                log.error("Missing required fields for component creation.");
                res.setStatus(400);
                objectMapper.writeValue(res.getWriter(), new ErrorMessage("Missing required fields"));
                return;
            }

            componentService.create(component);
            log.info("Component created successfully: {}", component);
            res.setStatus(201);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Component created successfully"));
        } catch (IOException e) {
            log.error("Invalid input during component creation: {}", e.getMessage());
            res.setStatus(400);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Invalid input"));
        } catch (NotFoundServiceException e) {
            log.error("Component not found {}.", e.getMessage());
            res.setStatus(404);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Component not found"));
        } catch (ServiceException e) {
            log.error("Error creating component: {}", e.getMessage());
            res.setStatus(500);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Internal server error"));
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        log.info("PUT /components");
        res.setHeader("content-type", "application/json");
        String id = req.getParameter("id");
        try {
            Component component = new ObjectMapper().readValue(req.getReader(), Component.class);

            if (id == null) {
                log.error("ID parameter is missing in the PUT request.");
                res.setStatus(400);
                objectMapper.writeValue(res.getWriter(), new ErrorMessage("ID parameter is missing"));
                return;
            }
            log.info("Updating component with ID: {}", id);
            component.setId(Long.valueOf(id));
            componentService.update(component);
            log.info("Component with ID: {} updated successfully", id);
            res.setStatus(200);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Component updated successfully"));
        } catch (NumberFormatException e) {
            log.error("Invalid ID format");
            res.setStatus(400);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Invalid ID format"));
        } catch (NotFoundServiceException e) {
            log.error("Component with ID: {} not found for update.", id);
            res.setStatus(404);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Component not found"));
        } catch (ServiceException e) {
            log.error("Error updating component: {}", e.getMessage());
            res.setStatus(500);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Internal server error"));
        } catch (IOException e) {
            log.error("I/O error: {}", e.getMessage());
            res.setStatus(400);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Invalid I/O error"));
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        log.info("DELETE /components");
        res.setHeader("content-type", "application/json");
        String id = req.getParameter("id");
        try {
            if (id == null) {
                log.error("ID parameter is missing in the DELETE request.");
                res.setStatus(400);
                objectMapper.writeValue(res.getWriter(), new ErrorMessage("ID parameter is missing"));
                return;
            }
            log.info("Deleting component with ID: {}", id);
            componentService.delete(Long.valueOf(id));
            log.info("Component with ID: {} deleted successfully.", id);
            res.setStatus(204);
        } catch (NumberFormatException e) {
            log.error("Invalid ID format");
            res.setStatus(400);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Invalid ID format"));
        } catch (NotFoundServiceException e) {
            log.error("Component with ID: {} not found for deletion.", id);
            res.setStatus(404);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Component not found"));
        } catch (ServiceException e) {
            log.error("Error deleting component: {}", e.getMessage());
            res.setStatus(500);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Internal server error"));
        } catch (IOException e) {
            log.error("I/O error: {}", e.getMessage());
            res.setStatus(400);
            objectMapper.writeValue(res.getWriter(), new ErrorMessage("Invalid I/O error"));
        }
    }
}