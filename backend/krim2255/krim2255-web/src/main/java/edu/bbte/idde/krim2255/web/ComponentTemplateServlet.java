package edu.bbte.idde.krim2255.web;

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
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@WebServlet("/componentsTemplate")
public class ComponentTemplateServlet extends HttpServlet {

    private transient ComponentService componentService;

    @Override
    public void init() throws ServletException {
        super.init();
        ThymeleafEngineFactory.buildEngine(getServletContext());
        componentService = new ComponentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("Request arrived to example servlet");
        try {
            Collection<Component> components = componentService.findAll();
            Map<String, Object> model = new ConcurrentHashMap<>();
            model.put("components", components);
            ThymeleafEngineFactory.process(req, resp, "componentsTemplate.html", model);
        } catch (NotFoundServiceException e) {
            log.error("Components not found", e);
            resp.sendError(404, "Components not found");
        } catch (ServiceException e) {
            log.error("Service error while retrieving components", e);
            resp.sendError(500, "Internal server error");
        }

    }

}
