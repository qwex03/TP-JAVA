package com.supdevinci.rebelalliancemissionplanner.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

public class GestionnaireException {
    
    @ExceptionHandler(RessourceIntrouvableException.class)
    public ProblemDetail introuvable(RessourceIntrouvableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());          
    }

    @ExceptionHandler(MissionPlannerException.class)
    public ProblemDetail autre(MissionPlannerException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());        
    }

    @ExceptionHandler(VaisseauDejaEngageException.class)
    public ProblemDetail vaisseauDejaEngage(VaisseauDejaEngageException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(EquipageTropNombreuxException.class)
    public ProblemDetail tropNombreux(EquipageTropNombreuxException e) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        probleme.setTitle("Équipage trop nombreux");
        return probleme;
    }

}
