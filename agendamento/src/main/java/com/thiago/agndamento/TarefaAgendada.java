package com.thiago.agndamento;

import org.springframework.scheduling.annotation.Scheduled;//importa anotação de tarefa agendada
import org.springframework.stereotype.Component;//importa @Component

import java.time.LocalTime;//importa classe para pegar horario atual

@Component//diz ao string "crie essa classe automaticamente"
public class TarefaAgendada {//classe onde ficara a automação

    @Scheduled(fixedRate = 5000)//executa o método a cada 5seg
    public void mostrarHorario(){//metodo automático

        System.out.println("Horário atual: "+ LocalTime.now());//pega o horário atual e mostra a mensagem no console


    }



}








