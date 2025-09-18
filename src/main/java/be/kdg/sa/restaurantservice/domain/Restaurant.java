package be.kdg.sa.restaurantservice.domain;

import java.util.Date;
import java.util.Map;

public class Restaurant {
    private String restaurantId;
    private String naam;

    private String straat;
    private String nummer;
    private String postcode;
    private String stad;
    private String land;

    private String contactEmail;

    private Map<String, String> openingsuren;

    private String logo;
    private Type type;
    private boolean status;

}
