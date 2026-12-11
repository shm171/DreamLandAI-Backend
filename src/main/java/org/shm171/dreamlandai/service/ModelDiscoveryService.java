package org.shm171.dreamlandai.service;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class ModelDiscoveryService {
    //以后还有可能使用别的家的服务，所以这里不能直接写死
    private String tokenProvider;
    private final RestClient restClient = RestClient.builder()
            .baseUrl(tokenProvider)
            .build();
    public record ModelListResponse(List<ModelInfo> data) {
    }
    public record ModelInfo(String id) {
    }
    //若使用以后别的家的服务，需要先进行switch判断，根据上游中转站的请求格式动态构建
    public List<String> getModels(String apiKey){
        ModelListResponse response = restClient.get()
                .uri("/v1/models")
                .headers(headers -> headers.setBearerAuth(apiKey))
                .retrieve()
                .body(ModelListResponse.class);
        if (response == null || response.data() == null) {
            throw new IllegalStateException("返回的模型列表为空");
        }
        return response.data().stream()
                .map(ModelInfo::id)
                .toList();
    }
}
