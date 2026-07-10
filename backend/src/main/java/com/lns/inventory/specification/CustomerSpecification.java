package com.lns.inventory.specification;

import com.lns.inventory.entity.Customer;
import org.springframework.data.jpa.domain.Specification;


    public class CustomerSpecification {
        public static Specification<Customer> hasCustomerName(String customerName) {
            return (root, query, cb) ->
                    customerName == null || customerName.isBlank()
                            ? null
                            : cb.like(
                            cb.lower(root.get("customerName")),
                            "%" + customerName.toLowerCase() + "%"
                    );
        }

        public static Specification<Customer> hasEmail(String email) {
            return (root, query, cb) ->
                    email == null || email.isBlank()
                            ? null
                            : cb.like(
                            cb.lower(root.get("email")),
                            "%" + email.toLowerCase() + "%"
                    );
        }

        public static Specification<Customer> hasCity(String city) {
            return (root, query, cb) ->
                    city == null || city.isBlank()
                            ? null
                            : cb.equal(
                            cb.lower(root.get("city")),
                            city.toLowerCase()
                    );
        }

        public static Specification<Customer> hasStatus(Boolean status) {
            return (root, query, cb) ->
                    status == null
                            ? null
                            : cb.equal(
                            root.get("status"),
                            status
                    );
        }
    }

