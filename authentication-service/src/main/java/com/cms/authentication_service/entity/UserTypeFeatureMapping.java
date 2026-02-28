package com.cms.authentication_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="user_type_feature_mapping")
public class UserTypeFeatureMapping {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    private Integer userTypeId;
    private Integer featureId;
}

