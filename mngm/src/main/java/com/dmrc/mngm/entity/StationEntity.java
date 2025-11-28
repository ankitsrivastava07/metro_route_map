package com.dmrc.mngm.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;

@Getter
@Setter
@Node("stations")
public class StationEntity {

    @Id
    private String id;
    private String name;
    private String createdBy;
    private String[] gates;
    private String createdAt;
    private String updatedAt;
    private RouteEntity routeEntity;
}
