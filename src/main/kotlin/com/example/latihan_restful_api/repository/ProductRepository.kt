package com.example.latihan_restful_api.repository

import com.example.latihan_restful_api.entity.Product
import org.springframework.data.jpa.repository.JpaRepository


interface ProductRepository : JpaRepository<Product, String> {

}