package com.dmrc.mngm.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Node("station")
public class RouteEntity {

    @Id
    private String id;
    private String line;
    private String createdBy;

    @Relationship(type = "FRIEND")   // Defines an edge to other Person nodes
    private List<StationEntity> stations = new ArrayList<>();

}
