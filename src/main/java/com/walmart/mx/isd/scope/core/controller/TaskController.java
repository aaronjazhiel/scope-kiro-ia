package com.walmart.mx.isd.scope.core.controller;
import com.walmart.mx.isd.scope.core.response.GenericResponse;
import com.walmart.mx.isd.scope.core.scheduler.ScheduledTasks;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.text.ParseException;


@RestController
@RequestMapping("/api")
@Slf4j
public class TaskController {

    @Autowired
    ScheduledTasks scheduledTasks;

    @GetMapping("/task")
    public GenericResponse<Boolean> saveCatalogTask(@RequestParam(name = "id", required = true)Integer id) {
        GenericResponse<Boolean> responseService = new GenericResponse<>();
        log.info("getComboEquipoList::REQUEST");
        String msg;
        Boolean response = true;
        try {

            scheduledTasks.cargarCatalogos(id);
            response = true;
        } catch (IOException e) {
            response = false;
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
            response = false;
        }
        responseService.setCode(0);
        responseService.setResult(response);

        return responseService;
    }
}
