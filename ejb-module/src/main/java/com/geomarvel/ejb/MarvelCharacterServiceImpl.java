package com.geomarvel.ejb;

import com.geomarvel.entities.CharacterParameters;
import com.geomarvel.entities.MarvelCharacter;
import com.geomarvel.entities.Proxy;
import com.geomarvel.exceptions.MarvelRestException;
import com.geomarvel.utils.URLFactory;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.json.JSONObject;

import javax.ejb.Stateless;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Stateless
public class MarvelCharacterServiceImpl implements MarvelCharacterService {

    private static final String HOST = "gateway.marvel.com";
    private final String publicApiKey = System.getenv("MARVEL_API_KEY_PUBLIC");
    private final String privateApiKey = System.getenv("MARVEL_API_KEY_PRIVATE");
    private final URLFactory urlFactory = new URLFactory(privateApiKey, publicApiKey);
    private final Proxy proxy = null;
    private static final Logger LOGGER = Logger.getLogger(MarvelCharacterServiceImpl.class.getName());

    @Override
    public List<MarvelCharacter> getCharacters(CharacterParameters characterParameters) throws IOException {
        final String result = getURL(urlFactory.getCharactersURL(characterParameters));
        return resultToMarvelCharacter(result);
    }

    @Override
    public MarvelCharacter getCharacter(int id) throws IOException {
        LOGGER.log(Level.INFO, publicApiKey);
        LOGGER.log(Level.INFO, privateApiKey);
        CharacterParameters characterParameters = new CharacterParameters();
        characterParameters.setId(id);
        return getCharacters(characterParameters).get(0);
    }

    private List<MarvelCharacter> resultToMarvelCharacter(String result) throws IOException {
        List<MarvelCharacter> list = new ArrayList<>();
        list.add(new MarvelCharacter(new JSONObject(result)));
        return list;
    }

    private String getURL(String url) throws IOException {
        final HttpResponse httpResponse = getResponse(url);
        if (httpResponse.getStatusLine().getStatusCode() != 200) {
            throw new MarvelRestException(httpResponse);
        }
        try (InputStream instream = httpResponse.getEntity().getContent();
             BufferedReader reader = new BufferedReader(new InputStreamReader(instream))) {
            StringBuilder out = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                out.append(line);
            }
            return out.toString();
        }
    }

    private HttpResponse getResponse(String url) throws IOException {
        if (proxy == null) {
            try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
                HttpGet request = new HttpGet("https://" + HOST + url);
                LOGGER.log(Level.INFO, "https://" + HOST + url);
                return httpClient.execute(request);
            }
        } else {
            try (CloseableHttpClient httpClient = createHttpClientWithProxy()) {
                HttpHost target = new HttpHost(HOST, 80, "http");
                HttpHost proxyHost = new HttpHost(this.proxy.getHost(), this.proxy.getPort());
                RequestConfig config = RequestConfig.custom()
                        .setProxy(proxyHost)
                        .build();
                HttpGet httpGet = new HttpGet(url);
                httpGet.setConfig(config);
                return httpClient.execute(target, httpGet);
            }
        }
    }

    private CloseableHttpClient createHttpClientWithProxy() {
        CredentialsProvider credsProvider = new BasicCredentialsProvider();
        credsProvider.setCredentials(
                new AuthScope(proxy.getHost(), proxy.getPort()),
                new UsernamePasswordCredentials(proxy.getUser(), proxy.getPass()));
        return HttpClients.custom().setDefaultCredentialsProvider(credsProvider).build();
    }
}
