package com.senac.doador.Client;

import com.senac.doador.Dto.DoacaoDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;


@FeignClient(name = "Matheus", url = "10.136.64.299",path = "/api/doacao")
public interface DoacaoFeignClient {

    @GetMapping ("/criarDoacaoPorID")
    DoacaoDto criarDoacaoPorId();
}


