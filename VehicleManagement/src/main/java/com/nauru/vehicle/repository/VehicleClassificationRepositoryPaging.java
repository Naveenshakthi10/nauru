package com.nauru.vehicle.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.nauru.vehicle.model.VehicleClassification;

public interface VehicleClassificationRepositoryPaging extends PagingAndSortingRepository<VehicleClassification, Long>{

}
