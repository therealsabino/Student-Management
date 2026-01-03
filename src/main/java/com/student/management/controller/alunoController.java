package com.student.management.controller;

import com.student.management.models.aluno;
import com.student.management.models.nota;
import com.student.management.services.alunoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aluno")
public class alunoController {
    alunoService AlunoService;

    public alunoController(alunoService AlunoSerivce){
        this.AlunoService = AlunoSerivce;
    }

    @GetMapping("/aluno")
    public List<aluno> getstu_id(){
        return AlunoService.getstu_id();
    }

    @PostMapping("/aluno")
    public void addNota(@RequestBody nota Nota){
        AlunoService.addNota(Nota);
    }

    @GetMapping("/aluno/average")
    public double CalculateAverage() {
        return AlunoService.CalculateAverage();
    }

    @DeleteMapping("/aluno/{valor}")
    public void removenota(@PathVariable("valor") java.math.BigDecimal valor) {
        AlunoService.removenota(valor);
    }
}
