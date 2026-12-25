package com.productHub.specification;

import org.springframework.data.jpa.domain.Specification;

import com.productHub.entity.Product;

public class ProductSpecification {

    public static Specification<Product> hasKeyword(String keyword) {

        return (root, query, cb) ->

                keyword == null || keyword.isBlank()

                        ? null

                        : cb.like(
                                cb.lower(root.get("name")),
                                "%" + keyword.toLowerCase() + "%");
    }

    public static Specification<Product> hasMenu(Long menuId) {

        return (root, query, cb) ->

                menuId == null

                        ? null

                        : cb.equal(
                                root.get("subMenu")
                                        .get("menu")
                                        .get("id"),
                                menuId);
    }

    public static Specification<Product> hasSubMenu(Long subMenuId) {

        return (root, query, cb) ->

                subMenuId == null

                        ? null

                        : cb.equal(
                                root.get("subMenu")
                                        .get("id"),
                                subMenuId);
    }

    public static Specification<Product> isNewLaunch(Boolean value) {

        return (root, query, cb) ->

                value == null

                        ? null

                        : cb.equal(root.get("newLaunch"), value);
    }

    public static Specification<Product> isBestSeller(Boolean value) {

        return (root, query, cb) ->

                value == null

                        ? null

                        : cb.equal(root.get("bestSeller"), value);
    }

    public static Specification<Product> isFeatured(Boolean value) {

        return (root, query, cb) ->

                value == null

                        ? null

                        : cb.equal(root.get("featured"), value);
    }

    public static Specification<Product> isTrending(Boolean value) {

        return (root, query, cb) ->

                value == null

                        ? null

                        : cb.equal(root.get("trending"), value);
    }

    public static Specification<Product> isActive() {

        return (root, query, cb) ->

                cb.isTrue(root.get("active"));
    }

}