package com.supdevinci.rebelalliancemissionplanner.repository;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.supdevinci.rebelalliancemissionplanner.dto.VaisseauPageDto;
import com.supdevinci.rebelalliancemissionplanner.dto.VaisseauPageDto.StarshipDto;
import com.supdevinci.rebelalliancemissionplanner.exception.SwapiIndisponibleException;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

@Repository
@ConditionalOnProperty(name = "swapi.actif", havingValue = "true")
public class VaisseauRepositorySwapi implements VaisseauRepository {

    private static final Logger log = LoggerFactory.getLogger(VaisseauRepositorySwapi.class);

    private final RestClient client;
    private final String url;

    public VaisseauRepositorySwapi(RestClient.Builder builder,
                                   @Value("${swapi.url}") String url,
                                   @Value("${swapi.delay:5000}") long delaiMs) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofMillis(delaiMs));
        factory.setReadTimeout(Duration.ofMillis(delaiMs));
        this.client = builder.requestFactory(factory).build();
        this.url = url;
    }

    @Override
    public List<Vaisseau> findAll() {
        List<Vaisseau> vaisseaux = new ArrayList<>();
        String pageUrl = url;

        while (pageUrl != null) {
            VaisseauPageDto page = chargerPage(pageUrl);
            page.results().stream().map(VaisseauRepositorySwapi::versVaisseau).forEach(vaisseaux::add);
            pageUrl = page.next();
        }

        return vaisseaux;
    }

    @Override
    public Optional<Vaisseau> findById(int id) {
        return findAll().stream().filter(v -> v.id() == id).findFirst();
    }

    private VaisseauPageDto chargerPage(String pageUrl) {
        VaisseauPageDto page;
        try {
            page = client.get().uri(pageUrl).retrieve().body(VaisseauPageDto.class);
        } catch (RestClientException e) {
            throw new SwapiIndisponibleException(pageUrl, e);
        }
        if (page == null || page.results() == null) {
            throw new SwapiIndisponibleException(pageUrl, new IllegalStateException("Réponse SWAPI vide"));
        }
        return page;
    }

    private static Vaisseau versVaisseau(StarshipDto dto) {
        return new Vaisseau(extraireId(dto.url()), dto.name(), extraireCapacite(dto.passengers()));
    }

    private static int extraireCapacite(String passagers) {
        if (passagers == null) {
            return 0;
        }
        String chiffres = passagers.replace(",", "").trim();
        try {
            return (int) Math.min(Long.parseLong(chiffres), Integer.MAX_VALUE);
        } catch (NumberFormatException e) {
            log.warn("Capacité passagers illisible '{}', 0 retenu", passagers);
            return 0;
        }
    }

    private static int extraireId(String url) {
        String[] morceaux = url.split("/");
        return Integer.parseInt(morceaux[morceaux.length - 1]);
    }

}
