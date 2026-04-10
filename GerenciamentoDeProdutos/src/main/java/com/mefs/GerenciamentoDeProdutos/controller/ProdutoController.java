package com.mefs.GerenciamentoDeProdutos.controller;


import com.mefs.GerenciamentoDeProdutos.models.ProdutoModel;
import com.mefs.GerenciamentoDeProdutos.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collections;
import java.util.List;

@ResponseBody
@RequestMapping
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity <ProdutoModel> criarProduto(@RequestBody ProdutoModel produtoModel){
        ProdutoModel produto = produtoService.criarProduto(produtoModel);
        return ResponseEntity.ok().body(produto);
    }

    @GetMapping
    public ResponseEntity <List<ProdutoModel>> buscarProdutos(ProdutoModel produto){
        return ResponseEntity.ok().body(Collections.singletonList(produto));
    }

    @GetMapping("{/id}")
    public ProdutoModel buscarProduto(@PathVariable Long id){
        return produtoService.buscarId(id);
    }

    @DeleteMapping("/{id}")
    public void deletarProduto(@PathVariable Long id){
      produtoService.deletarProduto(id);
    }
}
