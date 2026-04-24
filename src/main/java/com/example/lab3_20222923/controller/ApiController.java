package com.example.lab3_20222923.controller;

import com.example.lab3_20222923.entity.Apis;
import com.example.lab3_20222923.entity.Endpoints;
import com.example.lab3_20222923.repository.ApiRepository;
import com.example.lab3_20222923.repository.EndpointRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/")
public class ApiController {

    final ApiRepository apiRepository;
    final EndpointRepository endpointRepository;

    public ApiController(ApiRepository apiRepository, EndpointRepository endpointRepository) {
        this.apiRepository = apiRepository;
        this.endpointRepository = endpointRepository;
    }

    @GetMapping("")
    public String listarApis(Model model){
        List<Apis> listaApis =apiRepository.findAll();

        model.addAttribute("listaApis", listaApis);
        //model.addAttribute("busquedaAnterior", buscar);
        return "listaApis";
    }

    @GetMapping("/endpoints")
    public String verEndpointPorApi(Model model, @RequestParam("id") int id){
        Optional<Apis> optApi = apiRepository.findById(id);

        List<Endpoints> listaEndpointsPorApi = endpointRepository.findEndpointPorApi(id);

        if (optApi.isPresent()){
            Apis api = optApi.get();
            model.addAttribute("api", api);
            model.addAttribute("listaEndpointsPorApi", listaEndpointsPorApi);
            return "detalleApiConEndpoints";
        }else {
            return "redirect:/listaApis";
        }


    }


}
