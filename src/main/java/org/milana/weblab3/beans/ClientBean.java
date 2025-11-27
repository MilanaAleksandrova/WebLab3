package org.milana.weblab3.beans;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.annotation.ManagedProperty;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

import org.milana.weblab3.utils.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.function.Function;

@Getter
@Setter
@Named("client")
@ApplicationScoped
public class ClientBean implements Serializable {
    private final String sessionId;
    private final LinkedList<HitResult> currentHits;

    @ManagedProperty(value = "#{coordinates}")
    private Coordinates coordinates = new Coordinates();
    @ManagedProperty(value = "{#service}")
    private ServiceBean service = new ServiceBean();

    public ClientBean() {
        this.sessionId = FacesContext.getCurrentInstance().getExternalContext().getSessionId(true);
        this.currentHits = service.getUserHits(sessionId);
    }

    public void makeUserRequest() {
        makeRequest(this.coordinates);
    }

    public void makeRemoteRequest() {
        Function<String, BigDecimal> getParam = (name) -> {
            return new BigDecimal(FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get(name));
        };

        try {
            Coordinates coordinates = new Coordinates(getParam.apply("x"), getParam.apply("y"), getParam.apply("r"));
            makeRequest(coordinates);
        } catch (NullPointerException | NumberFormatException e) {
            System.out.println("MEOW ERROR REQUEST PARAMS PARSE");
        }
    }

    public void makeRequest(Coordinates coordinates) {
        System.out.println("Making user request MEOW");
        HitResult hitResult = service.processRequest(this.sessionId, coordinates);

        if (hitResult != null) {
            this.currentHits.addFirst(hitResult);
        }
    }

    public void clearHits() {
        currentHits.clear();
        service.clearUserHits(this.sessionId);
    }
}
