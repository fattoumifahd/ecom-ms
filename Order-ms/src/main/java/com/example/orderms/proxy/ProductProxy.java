package com.example.orderms.proxy;


import com.example.orderms.dtos.product.ProductDTO;
import com.example.orderms.dtos.product.UpdateProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "productms", url = "http://localhost:8082/api/product")
public interface ProductProxy {
    @RequestMapping(method = RequestMethod.GET ,value = "/{productId}")
    ProductDTO getProduct(@PathVariable Long productId);

    @RequestMapping( method = RequestMethod.GET, value = "/all")
    List<ProductDTO> getAllProducts() ;

    @RequestMapping(method = RequestMethod.PUT, value ="/edit/{id}")
    ResponseEntity<?> editProduct(@PathVariable Long id, @RequestBody UpdateProductDTO productDTO);

}
