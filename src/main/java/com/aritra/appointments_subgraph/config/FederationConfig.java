package com.aritra.appointments_subgraph.config;

import com.apollographql.federation.graphqljava.Federation;
import com.apollographql.federation.graphqljava._Entity;
import org.springframework.boot.autoconfigure.graphql.GraphQlSourceBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
public class FederationConfig {

    @Bean
    public GraphQlSourceBuilderCustomizer federationCustomizer() {
        return builder -> builder.schemaFactory(
                (typeDefinitionRegistry, runtimeWiring) ->
                        Federation.transform(typeDefinitionRegistry, runtimeWiring)
                                .fetchEntities(env -> {
                                    List<Map<String, Object>> representations =
                                            env.getArgument(_Entity.argumentName);
                                    return representations.stream()
                                            .map(r -> {
                                                if ("Doctor".equals(r.get("__typename"))) {
                                                    // Return a minimal Doctor map with just the id
                                                    // The @SchemaMapping will add appointments
                                                    Map<String, Object> doctor = new HashMap<>();
                                                    doctor.put("id", r.get("id").toString());
                                                    return doctor;
                                                }
                                                return null;
                                            })
                                            .collect(Collectors.toList());
                                })
                                .resolveEntityType(env -> {
                                    Object entity = env.getObject();
                                    if (entity instanceof Map) {
                                        return env.getSchema().getObjectType("Doctor");
                                    }
                                    return null;
                                })
                                .build()
        );
    }
}