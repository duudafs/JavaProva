package com.mefs.GerenciamentoDeProdutos.services;

import com.mefs.GerenciamentoDeProdutos.models.ProdutoModel;
import com.mefs.GerenciamentoDeProdutos.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }
    public List<ProdutoModel> buscarProduto(){
        return produtoRepository.findAll();
    }

    public ProdutoModel buscarId(Long id){
        return produtoRepository.findById(id).get();
    }

    public ProdutoModel atualizarProduto(ProdutoModel novoProduto){
        ProdutoModel produto = novoProduto;{
            produto.setId(novoProduto.getId());
            produto.setNome(novoProduto.getNome());
            produto.setPreco(novoProduto.getPreco());
            produto.setDescricao(novoProduto.getDescricao());
            produto.setStatus(novoProduto.getStatus());

            return produtoRepository.save(produto);
        }
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }
}
