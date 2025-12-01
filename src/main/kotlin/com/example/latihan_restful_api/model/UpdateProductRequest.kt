package com.example.latihan_restful_api.model

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class UpdateProductRequest(

    @field:NotBlank
    val name: String? = null,

    @field:NotNull
    @field:Min(1)
    val price: Long? = null,

    @field:NotNull
    @field:Min(0)
    val quantity: Int? = null

)
