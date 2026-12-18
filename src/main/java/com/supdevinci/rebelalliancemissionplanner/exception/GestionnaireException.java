package com.supdevinci.rebelalliancemissionplanner.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GestionnaireException extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GestionnaireException.class);

    @ExceptionHandler(RessourceIntrouvableException.class)
    public ProblemDetail introuvable(RessourceIntrouvableException e) {
        log.warn("Ressource introuvable : {}", e.getMessage());
        return probleme(HttpStatus.NOT_FOUND, "Ressource introuvable", e);
    }

    @ExceptionHandler(SwapiIndisponibleException.class)
    public ProblemDetail swapiIndisponible(SwapiIndisponibleException e) {
        log.error("SWAPI indisponible : {}", e.getMessage(), e);
        return probleme(HttpStatus.SERVICE_UNAVAILABLE, "Service SWAPI indisponible", e);
    }

    @ExceptionHandler(VaisseauDejaEngageException.class)
    public ProblemDetail vaisseauDejaEngage(VaisseauDejaEngageException e) {
        return probleme(HttpStatus.CONFLICT, "Vaisseau déjà engagé", e);
    }

    @ExceptionHandler(MissionDejaTermineeException.class)
    public ProblemDetail missionDejaTerminee(MissionDejaTermineeException e) {
        return probleme(HttpStatus.CONFLICT, "Mission déjà terminée", e);
    }

    @ExceptionHandler(RessourceException.class)
    public ProblemDetail tropDeMissions(RessourceException e) {
        return probleme(HttpStatus.CONFLICT, "Trop de missions en cours", e);
    }

    @ExceptionHandler(EquipageTropNombreuxException.class)
    public ProblemDetail tropNombreux(EquipageTropNombreuxException e) {
        return probleme(HttpStatus.UNPROCESSABLE_CONTENT, "Équipage trop nombreux", e);
    }

    @ExceptionHandler(MissionPlannerException.class)
    public ProblemDetail autre(MissionPlannerException e) {
        return probleme(HttpStatus.BAD_REQUEST, "Requête invalide", e);
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail inattendue(Exception e) {
        log.error("Erreur inattendue", e);
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR,
                "Une erreur interne est survenue, veuillez réessayer plus tard");
        probleme.setTitle("Erreur interne");
        return probleme;
    }

    private static ProblemDetail probleme(HttpStatus statut, String titre, MissionPlannerException e) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(statut, e.getMessage());
        probleme.setTitle(titre);
        return probleme;
    }
}
