package com.mycompany.aula11_3;


      


import java.util.Scanner;

public class Aula11_03 {

  
    public static void main(String[] args) {
        Scanner grava = new Scanner(System.in);
//        1 - SOLICITE AO USUÁRIO AS SEGUINTES INFORMAÇÕES :
// 
//- VELOCIDADE PERMITIDA NA VIA
//- VELOCIDADE QUE O CARRO ESTA NO MOMENTO
// 
// 
//SE VELOCIDADE ESTIVER ACIMA DE  10KM DO PERMITIDO , O SISTEMA DARA UM AVISO DE "MULTA DE 80,00"
//SE A VELOCIDADE ESTIVER ACIMA  ENTRE 11KM E 39 KM , O SISTEMA DA UM AVISO DE "MULTA DE 120,00"
//SE A VELOCIDADE FOR MAIOR OU IGUAL A 40 KM O SISTEMA DA UM AVISO DE "MULTA DE 200,00"
//        double velocidadePermitida,velocidadeCarro;
//        
//        System.out.print("Qual a Velocidade permitida na via?");
//        velocidadePermitida = grava.nextDouble();
//        
//        System.out.print("Qual a velocidade do carro no momento?");
//        velocidadeCarro = grava.nextDouble();
//        
//        
//        if((velocidadeCarro - velocidadePermitida )<10){
//            System.out.print("Voce Não possui multa");
//        }else if((velocidadeCarro - velocidadePermitida) == 10){
//            System.out.print("Você ultrapassou o limite multa de R$80,00");
//        }else if((velocidadeCarro - velocidadePermitida) <39){
//            System.out.print("Você ultrapassou o limite multa de R$120,00");
//        }else{
//                System.out.print("Voce tomou multa de R$200,00");
//                }
//============================================================================
//2 - Monte um quiz com 4 perguntas e pontuação final para as respostas certas.

//int pontuacao = 0;
//int resposta;
//
//System.out.print("Perguta 01\n");
//
//System.out.println("Qual é a linguagem é usada para desenvolver aplicativos Android?");
//System.out.println("1 Java");
//System.out.println("2 Html");
//System.out.println("3 Python");
//System.out.println("4 C");
//
//resposta = grava.nextInt();
//
//if(resposta == 1){
//    pontuacao++;
//    
//}
//System.out.print("Perguta 02\n");
//
//System.out.println("Qual simbolo é usado para terminar uma instrução em java?");
//System.out.println("1 :");
//System.out.println("2 ;");
//System.out.println("3 .");
//System.out.println("4 ,");
//
//resposta = grava.nextInt();
//
//if(resposta == 2){
//    pontuacao++;
//    
//System.out.print("Perguta 03\n");
//
//System.out.println("Qual palavra é usada para criar uma classe em java?");
//System.out.println("1 function");
//System.out.println("2 def");
//System.out.println("3 class");
//System.out.println("4 struct");
//
//resposta = grava.nextInt();
//
//if(resposta == 3){
//    pontuacao++;
//    
//}
//
//System.out.print("Perguta 04\n");
//
//System.out.println("Qual metodo inicia um programa java?");
//System.out.println("1 start");
//System.out.println("2 main");
//System.out.println("3 run");
//System.out.println("4 init");
//
//resposta = grava.nextInt();
//
//if(resposta == 4){
//    pontuacao++;
//    
//}
//System.out.println("\nPontuação final: " + pontuacao + "de 4");
//if(pontuacao == 4){
//    System.out.println("Excelente! Voce acertou tudo");
//}else if(pontuacao == 2){
//    System.out.println("Bom trabalho!");
//}else{
//    System.out.println("Precisa estudar mais");
//}
//
//}
//============================================================================
//3 - Informe a categoria de acordo com a idade informada.
// 
//CATEGORIAS
//1 ATÉ 1O ANOS- INFANTIL
//11 ATE 13 ANOS - INFANTO-JUVENIL
//14 ATE 17 ANOS - PRE-ADOLESCENTE
//ACIMA DE 18 - ADULTO
//int idade;
//System.out.print("Informe sua idade:");
//idade = grava.nextInt();
//
//if(idade <= 0 && idade == 0){
//    System.out.println("Idade nao compativel");
//    
//}else if(idade >= 1 && idade <=10){
//    System.out.println("Infantil");
//    
//}else if(idade >=11 && idade <= 13){
//    System.out.println("Infanto-Juvenil");
//    
//}else if(idade >= 14 && idade <= 17){
//    System.out.println("Pre-Adolecente");
//    
//}else{
//    System.out.println("Adulto");
//}
//============================================================================
//4 - Cálculo de Imposto de Renda
// 
//Problema:
// 
//Crie um algoritmo que solicite o salário de um funcionário e calcule o imposto 
//        de renda com base nas seguintes faixas:
//double salario, imposto;
//System.out.print("Digite o salario do funcionario:");
//salario= grava.nextDouble();
//
//if(salario <= 1903.98){
//   imposto = 0;
//}else if(salario <= 2826.65){
//    imposto = salario * 0.075;
//    
//}else if(salario <= 3751.05){
//    imposto = salario * 0.15;
//}else if(salario <= 4664.68){
//    imposto = salario * 0.225;
//}else{
//    imposto = salario * 0.275;
//}
//System.out.printf("Salario: R$ %.2f\n ",salario);
//System.out.printf("Imposto de renda: %.2f\n ",imposto);

//=============================================================================

//5 - Sistema de Crédito Bancário Avançado
//Um banco concede empréstimo seguindo as regras:
//Idade entre 21 e 65 anos.
//Renda mínima de R$ 2.500.
//Nome não pode estar negativado.
// 
//Se renda = 5.000 ? aprovado automaticamente. 
//Se renda entre 2.500 e 4.999 ? aprovado somente se tempo de trabalho = 2 anos.
//Caso contrário ? negado.
// 
//Solicite: idade, renda, tempo de trabalho e situação do nome (S/N).
//Mostre o resultado da análise com justificativa.

int idade;
double tempo;
double renda ;
String nome;
System.out.println("===================Sistema de Banco =====================");
System.out.print("Digite sua idade:");
idade = grava.nextInt();
if(idade >= 21 && idade <=65){
    System.out.println("Idade permitida");
}else{
    System.out.println("emprestimo negado: idade nao permitida");
}
System.out.printf("==========================================================");

System.out.printf("Digite a sua renda: ");
renda = grava.nextDouble();

    
System.out.printf("==========================================================");

System.out.println("Quanto tempo de carteira (anos):");
tempo = grava.nextDouble();



System.out.printf("==========================================================");
System.out.println("Esta com o nome negativado?(S/N)");
nome = grava.next();


System.out.printf("==========================================================");

 if (nome.equalsIgnoreCase("S")) {

    System.out.println("Empréstimo negado: cliente com nome negativado.");

} else {

    if (renda >= 5000) {

        System.out.printf("Empréstimo aprovado automaticamente. Renda: %.2f\n", renda);

    } else if (renda >= 2500 && renda <= 4999) {

        if (tempo >= 2) {
            System.out.printf("Empréstimo aprovado. Renda: %.2f e tempo de trabalho suficiente.\n", renda);
        } else {
            System.out.println("Empréstimo negado: tempo de trabalho menor que 2 anos.");
        }

    } else {

        System.out.println("Empréstimo negado: renda abaixo de R$ 2.500.");

    }
 }
    }
}

       

//=============================================================================
//6 - Sistema de Avaliação Escolar Complexo
// 
//Leia:
//3 notas
//Número de faltas
//Percentual mínimo de presença = 75%
// 
//Regras:
// 
//Média = 7 e presença = 75% ? Aprovado
//Média entre 5 e 6.9 e presença = 75% ? Recuperação
//Média < 5 ou presença < 75% ? Reprovado
//Se média = 10 e presença 100% ? "Aprovado com Distinção"

//==============================================================================

//7 - Sistema de Promoção de Loja com Múltiplas Regras
// 
//Leia:
//Valor da compra
//Cliente VIP (S/N)
//Forma de pagamento (1=À vista, 2=Parcelado)
// 
//Regras:
//VIP + À vista ? 20% desconto
//VIP + Parcelado ? 10%
//Não VIP + À vista acima de 500 ? 15%
//Não VIP + Parcelado acima de 500 ? 5%
//Caso contrário ? sem desconto
// 
//Mostrar valor final.

//==============================================================================

//8 - Controle de Acesso Empresarial
// 
//Leia:
//Cargo (1-Gerente, 2-Supervisor, 3-Funcionário)
//Horário de entrada (0–23)
//Dia da semana
// 
//Regras:
// 
//Gerente ? acesso total.
//Supervisor ? acesso das 6h às 22h.
//Funcionário ? acesso das 8h às 18h em dias úteis.
//Caso contrário ? acesso negado.
// 
//Mostrar justificativa.




//============================================================================
//9 - Leia:
// 
//Temperatura
//Tosse (S/N)
//Falta de ar (S/N)
//Saturação de oxigênio
// 
//Regras:
// 
//Temp = 39 e falta de ar = S e saturação < 92 ? Emergência
//Temp = 38 e tosse = S ? Suspeita infecciosa
//Temp < 37.5 ? Normal
//Caso contrário ? Monitoramento
// 
//Exibir classificação clínica. 


//=============================================================================

//10 - CRIE UMA CLASSE QUE SIMULE O FUNCIONAMENTO DE UM CADASTRO 
//DE CLIENTE 
//MENU
//1 - inclusao
//2 - alteracao
//3 - exclusao
//4 - sair 
//Dados a serem cadastrados  somente na opção cadastrar
//numero do cpf 
//numero do rg
//codigo



//==============================================================================


  



    

