package cn.slibs.spring.http;

import lombok.Getter;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.util.StreamUtils;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * RestTemplate 工具
 *
 * @since 0.0.1
 */
@Getter
public class RestHelper {
    private final RestTemplate restTemplate;

    RestHelper(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public static RestHelper build(RestTemplate restTemplate) {
        return new RestHelper(restTemplate);
    }

    public <REQ, RES> RES postForEntity(String url, REQ req, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.postForEntity(url, httpEntity, responseType).getBody();
    }

    public <REQ, RES> RES postForEntity(String url, REQ req, Class<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return postForEntity(url, req, headers, responseType);
    }

    public <REQ> String postForString(String url, REQ req) {
        return postForEntity(url, req, String.class);
    }

    public <REQ, RES> RES getWithBody(String url, REQ req, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public <REQ, RES> RES getWithBody(String url, REQ req, Class<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public <RES> RES getForEntity(String url, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<Object> httpEntity = new HttpEntity<>(null, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public <RES> RES getForEntity(String url, Class<RES> responseType) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON.toString());
        return getForEntity(url, headers, responseType);
    }

    public String getForString(String url) {
        return getForEntity(url, new HttpHeaders(), String.class);
    }

    public <REQ, RES> RES exchange(String url, HttpMethod method, REQ req, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, method, httpEntity, responseType).getBody();
    }

    public <REQ, RES> RES exchange(String url, HttpMethod method, REQ req, Class<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return exchange(url, method, req, headers, responseType);
    }

    /*
     * ===============================
     * *****    返回带泛型的实体    *****
     * ===============================
     */
    public <REQ, RES> RES postForEntity(String url, REQ req, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.POST, httpEntity, responseType).getBody();
    }

    public <REQ, RES> RES postForEntity(String url, REQ req, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return postForEntity(url, req, headers, responseType);
    }

    public <REQ, RES> RES getWithBody(String url, REQ req, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public <REQ, RES> RES getWithBody(String url, REQ req, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public <RES> RES getForEntity(String url, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<Object> httpEntity = new HttpEntity<>(null, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public <RES> RES getForEntity(String url, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON.toString());
        return getForEntity(url, headers, responseType);
    }

    public <REQ, RES> RES exchange(String url, HttpMethod method, REQ req, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, method, httpEntity, responseType).getBody();
    }

    public <REQ, RES> RES exchange(String url, HttpMethod method, REQ req, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return exchange(url, method, req, headers, responseType);
    }

    /*==================================================
     ******************   静态方法调用  ******************
     ==================================================*/
    public static <REQ, RES> RES postForEntity(RestTemplate restTemplate, String url, REQ req, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.postForEntity(url, httpEntity, responseType).getBody();
    }

    public static <REQ, RES> RES postForEntity(RestTemplate restTemplate, String url, REQ req, Class<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return postForEntity(restTemplate, url, req, headers, responseType);
    }

    public static <REQ> String postForString(RestTemplate restTemplate, String url, REQ req) {
        return postForEntity(restTemplate, url, req, String.class);
    }

    public static <REQ, RES> RES getWithBody(RestTemplate restTemplate, String url, REQ req, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public static <REQ, RES> RES getWithBody(RestTemplate restTemplate, String url, REQ req, Class<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public static <RES> RES getForEntity(RestTemplate restTemplate, String url, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<Object> httpEntity = new HttpEntity<>(null, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public static <RES> RES getForEntity(RestTemplate restTemplate, String url, Class<RES> responseType) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON.toString());
        return getForEntity(restTemplate, url, headers, responseType);
    }

    public static String getForString(RestTemplate restTemplate, String url) {
        return getForEntity(restTemplate, url, new HttpHeaders(), String.class);
    }

    public static <REQ, RES> RES exchange(RestTemplate restTemplate, String url, HttpMethod method, REQ req, HttpHeaders headers, Class<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, method, httpEntity, responseType).getBody();
    }

    public static <REQ, RES> RES exchange(RestTemplate restTemplate, String url, HttpMethod method, REQ req, Class<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return exchange(restTemplate, url, method, req, headers, responseType);
    }

    /*
     * ===============================
     * *****    返回带泛型的实体    *****
     * ===============================
     */
    public static <REQ, RES> RES postForEntity(RestTemplate restTemplate, String url, REQ req, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.POST, httpEntity, responseType).getBody();
    }

    public static <REQ, RES> RES postForEntity(RestTemplate restTemplate, String url, REQ req, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return postForEntity(restTemplate, url, req, headers, responseType);
    }

    public static <REQ, RES> RES getWithBody(RestTemplate restTemplate, String url, REQ req, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public static <REQ, RES> RES getWithBody(RestTemplate restTemplate, String url, REQ req, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public static <RES> RES getForEntity(RestTemplate restTemplate, String url, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<Object> httpEntity = new HttpEntity<>(null, headers);
        return restTemplate.exchange(url, HttpMethod.GET, httpEntity, responseType).getBody();
    }

    public static <RES> RES getForEntity(RestTemplate restTemplate, String url, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("Accept", MediaType.APPLICATION_JSON.toString());
        return getForEntity(restTemplate, url, headers, responseType);
    }

    public static <REQ, RES> RES exchange(RestTemplate restTemplate, String url, HttpMethod method, REQ req, HttpHeaders headers, ParameterizedTypeReference<RES> responseType) {
        HttpEntity<REQ> httpEntity = new HttpEntity<>(req, headers);
        return restTemplate.exchange(url, method, httpEntity, responseType).getBody();
    }

    public static <REQ, RES> RES exchange(RestTemplate restTemplate, String url, HttpMethod method, REQ req, ParameterizedTypeReference<RES> responseType) {
        HttpHeaders headers = HttpHeadersBuilder.getHttpHeadersWithJsonType();
        return exchange(restTemplate, url, method, req, headers, responseType);
    }

    /*
     下载到内存，仅适用于小文件，响应体会一次性读入内存。
     */
    public DownloadResult downBytes(String url) {
        return downBytes(url, DownloadOptions.defaults());
    }

    public DownloadResult downBytes(String url, DownloadOptions options) {
        DownloadOptions effective = options == null ? DownloadOptions.defaults() : options;
        URI uri = URI.create(url);
        return restTemplate.execute(uri, effective.getHttpMethod(), null, response -> {
            String source = DownloadSupport.sourceFilename(response.getHeaders(), uri);
            String name = DownloadSupport.resolveFilename(source, effective);
            return DownloadResult.ofBytes(name, source, StreamUtils.copyToByteArray(response.getBody()));
        });
    }

    public DownloadResult downToDir(String url, String directory) {
        return downToDir(url, directory, DownloadOptions.defaults());
    }

    public DownloadResult downToDir(String url, String directory, DownloadOptions options) {
        DownloadOptions effective = options == null ? DownloadOptions.defaults() : options;
        URI uri = URI.create(url);
        return restTemplate.execute(uri, effective.getHttpMethod(), null, response -> {
            String source = DownloadSupport.sourceFilename(response.getHeaders(), uri);
            String name = DownloadSupport.resolveFilename(source, effective);
            Path dir = Paths.get(directory);
            Files.createDirectories(dir);
            Path temp = Files.createTempFile(dir, ".down-", ".part");
            try {
                Files.copy(response.getBody(), temp, StandardCopyOption.REPLACE_EXISTING);
                Path target = DownloadSupport.destination(dir, name, effective.getDuplicateStrategy());
                if (target == null) {
                    return DownloadResult.ofFile(name, source, dir.resolve(name).toString());
                }
                Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
                return DownloadResult.ofFile(name, source, target.toString());
            } finally {
                Files.deleteIfExists(temp);
            }
        });
    }


}
