package com.specification.specifications;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.jpa.domain.Specification;

import com.specification.entites.AddressEntity;
import com.specification.entites.AppointmentEntity;
import com.specification.entites.DepartmentEntity;
import com.specification.entites.DoctorEntity;
import com.specification.entites.HospitalEntity;
import com.specification.enums.AppointmentEnum;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

public class DoctorSpecification {

    public static Specification<DoctorEntity> nameContains(String name) {
        return (root, query, cb) -> name == null ? cb.conjunction() :
            cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<DoctorEntity> hasExperience(Integer years) {
        return (root, query, cb) -> years == null ? cb.conjunction() :
            cb.equal(root.get("experienceInYears"), years);
    }

    public static Specification<DoctorEntity> isAvailable(Boolean available) {
        return (root, query, cb) -> available == null ? cb.conjunction() :
            cb.equal(root.get("available"), available);
    }

    public static Specification<DoctorEntity> ratingBetween(Double min, Double max) {
        return (root, query, cb) -> {
            if (min == null && max == null) return cb.conjunction();
            if (min == null) return cb.lessThanOrEqualTo(root.get("rating"), max);
            if (max == null) return cb.greaterThanOrEqualTo(root.get("rating"), min);
            return cb.between(root.get("rating"), min, max);
        };
    }

    public static Specification<DoctorEntity> experienceGreaterThan(Integer years) {
        return (root, query, cb) -> years == null ? cb.conjunction() :
            cb.greaterThan(root.get("experienceInYears"), years);
    }

    public static Specification<DoctorEntity> inLocation(String location) {
        return (root, query, cb) -> {
            if (location == null) return cb.conjunction();
            query.distinct(true);
            Join<DoctorEntity, DepartmentEntity> join =
                root.join("department", JoinType.LEFT);
            return cb.equal(cb.lower(join.get("location")), location.toLowerCase());
        };
    }

    public static Specification<DoctorEntity> hasDepartment(String deptName) {
        return (root, query, cb) -> {
            if (deptName == null) return cb.conjunction();
            query.distinct(true);
            Join<DoctorEntity, DepartmentEntity> join =
                root.join("department", JoinType.LEFT);
            return cb.equal(cb.lower(join.get("name")), deptName.toLowerCase());
        };
    }

    public static Specification<DoctorEntity> statusIn(List<String> statuses) {
        return (root, query, cb) -> {
            if (statuses == null || statuses.isEmpty()) return cb.conjunction();
            query.distinct(true);
            Join<DoctorEntity, AppointmentEntity> join =
                root.join("appointments", JoinType.LEFT);
            List<AppointmentEnum> enumList = statuses.stream()
                .map(AppointmentEnum::valueOf)
                .collect(Collectors.toList());
            return join.get("status").in(enumList);
        };
    }

    public static Specification<DoctorEntity> inCity(String city) {
        return (root, query, cb) -> {
            if (city == null) return cb.conjunction();
            query.distinct(true);
            Join<DoctorEntity, AddressEntity> join =
                root.join("address", JoinType.LEFT);
            return cb.equal(cb.lower(join.get("city")), city.toLowerCase());
        };
    }

    public static Specification<DoctorEntity> inHospital(String hospitalName) {
        return (root, query, cb) -> {
            if (hospitalName == null) return cb.conjunction();
            query.distinct(true);
            Join<DoctorEntity, DepartmentEntity> join1 =
                root.join("department", JoinType.LEFT);
            Join<DepartmentEntity, HospitalEntity> join2 =
                join1.join("hospital", JoinType.LEFT);
            return cb.equal(cb.lower(join2.get("name")), hospitalName.toLowerCase());
        };
    }
}