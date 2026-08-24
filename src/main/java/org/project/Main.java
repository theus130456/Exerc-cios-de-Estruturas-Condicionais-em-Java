package org.project;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));
        idade();
        saldo();
        nota();
        temperatura();
        desconto();
        login();
        estoque();
        velocidade();
        presença();
        entrada();
        nivelIdade();
        notas();
        saldoProduto();
        loginVerificacao();
        positivo();
        valorCompra();
        cnh();
        parOuImpar();
        freteGratis();
        verificarAcesso();
        classificacaoIdade();
        conceitoNota();
        faixaSalarial();
        temperaturaDia();
        nivelJogador();
        statusPedido();
        categoriaProduto();
        planoAssinatura();
        imcSimplificado();
        descontoPorTipoCliente();
        maioridadeTernario();
        aprovacaoTernario();
        saldoSuficienteTernario();
        numeroParTernario();
        verificarDescontoTernario();
        verificarLoginTernario();
        verificarPermissaoTernario();
        temperaturaTernario();
        freteTernario();
        bonusSalarialTernario();
        sistemaAprovacaoCompleto();
        sistemaCompra();
        sistemaCinema();
        sistemaLogin();
        descontoProgressivo();

    }

    //static void years(int idade) {
        //String msg = "";
      //  if (idade >= 18) {
            //msg = "Você é maior de idade";
        //    return String.format("Você é maior de idade. Sua idade é: %d", idade);
       // } else {
        //    return String.format("Você não é maior de idade. Sua idade é: %d", idade);
            //msg = "Você não é maior de idade"
        //}
        //return msg;
   // }

    static void idade(){
        IO.println(String.format("EXERC. 1"));
        int idade = 10;
        if (idade >= 18){
            IO.println(String.format("Você é maior de idade"));
        }else {
            IO.println(String.format("Você é menor de idade"));
        }
    }

    static void saldo() {
        IO.println(String.format("EXERC. 2"));
        int saldo = 0;
        if (saldo > 0){
            IO.println(String.format("Você possui saldo disponivel"));
        } else {
            IO.println(String.format("Você não possui saldo disponivel!"));
        }
    }

    static void nota() {
        IO.println("EXERC. 3");
        int nota = 8;
        if (nota >= 7){
            IO.println("Aluno aprovado");
        } else {
            IO.println("Aluno reprovado");
        }

    }

    static void temperatura () {
        IO.println("EXERC. 4");
        int temperatura = 35;
        if (temperatura > 30){
            IO.println("Está muito quente hoje.");
        } else {
            IO.println("Não Está Quente hoje.");
        }
    }

    static void desconto () {
        IO.println("EXERC. 5");
        int valorCompra = 75;
        if (valorCompra >= 100){
            IO.println("Cliente ganhou desconto");
        } else {
            IO.println("Cliente não ganhou desconto");
        }
    }
    static void login () {
        IO.println("EXERC. 6");
        boolean usuarioLogado = true;
        if (usuarioLogado == true) {
            IO.println("Bem vindo ao sistema!");
        } else {
            IO.println("usuário deslogado!");
        }
    }
    static void estoque () {
        IO.println("EXERC. 7");
        int quartidadeEstoque = 10;
        if (quartidadeEstoque > 0) {
            IO.println("Produto disponivel para venda");
        } else {
            IO.println("Produto não disponivel para venda");
        }
    }
    static void velocidade () {
        IO.println("EXERC. 8");
        int velocidadeMaxima = 100;
        if (velocidadeMaxima > 80) {
            IO.println("Você foi multado");
        } else {
            IO.println("Você não foi multado");
        }
    }
    static void presença () {
        IO.println("EXERC. 9");
        int presença = 79;
        if (presença >= 75) {
            IO.println("Aluno possui presença suficiente");
        } else {
            IO.println("Aluno não possui presença suficiente");
        }
    }
    static void entrada () {
        IO.println("EXERC. 10");
        int idade = 27;
        if (idade >= 16) {
            IO.println("Entrada permitida no evento");
        } else {
            IO.println("Entrada não permitida no evento");
        }
    }
    static void nivelIdade(){
        IO.println(String.format("EXERC. 11"));
        int idade = 10;
        if (idade >= 18){
            IO.println(String.format("Maior de idade"));
        }else {
            IO.println(String.format("Menor de idade"));
        }
    }
    static void notas() {
        IO.println("EXERC. 12");
        int nota = 8;
        if (nota >= 7) {
            IO.println("Aprovado");
        } else {
            IO.println("Reprovado");
        }
    }
    static void saldoProduto() {
        IO.println(String.format("EXERC. 13"));
        int saldo = 130;
        int valor = 200;
        if (valor > 130) {
            IO.println(String.format("Saldo insulficiente!"));
        } else {
            IO.println(String.format("Compra Aprovada!"));
        }
    }
    static void loginVerificacao () {
        IO.println("EXERC. 14");
        boolean email = true;
        boolean senha = true;
        if (email == true && senha == true) {
            IO.println("Login realizado com sucesso.");
        } else {
            IO.println("Email ou senha inválidos.");
        }
    }
    static void positivo () {
        IO.println("EXERC. 15");
        int nota = 8;
        if (nota > 0) {
            IO.println("Número positivo.");
        } else {
            IO.println("Número negativo.");
        }
    }
    static void valorCompra () {
        IO.println("EXERC. 16");
        double valorCompra = 250.00;
        if (valorCompra >= 200) {
            double valorFinal = valorCompra * 0.90;
            IO.println("Valor final com desconto: R$ " + valorFinal);
        } else {
            IO.println("Valor original da compra: R$ " + valorCompra);
        }
    }
    static void cnh() {
        IO.println(String.format("EXERC. 17"));
        int idade = 18;
        boolean temCNH = true;
        if (idade >= 18 && temCNH) {
            IO.println(String.format("Pode dirigir."));
        } else {
            IO.println(String.format("Não pode dirigir."));
        }
    }

    static void parOuImpar() {
        IO.println("EXERC. 18");
        int numero = 7;
        if (numero % 2 == 0) {
            IO.println("Número par.");
        } else {
            IO.println("Número ímpar.");
        }
    }

    static void freteGratis() {
        IO.println("EXERC. 19");
        double valorCompra = 120.0;
        if (valorCompra >= 150) {
            IO.println("Frete grátis.");
        } else {
            IO.println("Frete de R$ 20,00.");
        }
    }

    static void verificarAcesso() {
        IO.println("EXERC. 20");
        boolean temPermissao = false;
        if (temPermissao) {
            IO.println("Acesso liberado.");
        } else {
            IO.println("Acesso negado.");
        }
    }

    static void classificacaoIdade() {
        IO.println("EXERC. 21");
        int idade = 45;
        if (idade < 12) {
            IO.println("Criança");
        } else if (idade <= 17) {
            IO.println("Adolescente");
        } else if (idade <= 59) {
            IO.println("Adulto");
        } else {
            IO.println("Idoso");
        }
    }

    static void conceitoNota() {
        IO.println("EXERC. 22");
        double nota = 7.5;
        if (nota >= 9) {
            IO.println("Excelente");
        } else if (nota >= 7) {
            IO.println("Bom");
        } else if (nota >= 5) {
            IO.println("Recuperação");
        } else {
            IO.println("Reprovado");
        }
    }

    static void faixaSalarial() {
        IO.println("EXERC. 23");
        double salario = 3200.0;
        if (salario <= 1500) {
            IO.println("Salário baixo");
        } else if (salario <= 3000) {
            IO.println("Salário médio");
        } else if (salario <= 7000) {
            IO.println("Salário bom");
        } else {
            IO.println("Salário alto");
        }
    }

    static void temperaturaDia() {
        IO.println("EXERC. 24");
        int temperatura = 28;
        if (temperatura < 15) {
            IO.println("Frio");
        } else if (temperatura <= 25) {
            IO.println("Agradável");
        } else if (temperatura <= 35) {
            IO.println("Quente");
        } else {
            IO.println("Muito quente");
        }
    }

    static void nivelJogador() {
        IO.println("EXERC. 25");
        int xp = 5200;
        if (xp < 1000) {
            IO.println("Iniciante");
        } else if (xp <= 4999) {
            IO.println("Intermediário");
        } else if (xp <= 9999) {
            IO.println("Avançado");
        } else {
            IO.println("Lendário");
        }
    }

    static void statusPedido() {
        IO.println("EXERC. 26");
        int statusPedido = 3;
        if (statusPedido == 1) {
            IO.println("Pedido recebido");
        } else if (statusPedido == 2) {
            IO.println("Pedido em preparação");
        } else if (statusPedido == 3) {
            IO.println("Pedido enviado");
        } else if (statusPedido == 4) {
            IO.println("Pedido entregue");
        } else {
            IO.println("Status inválido");
        }
    }

    static void categoriaProduto() {
        IO.println("EXERC. 27");
        int codigoProduto = 2;
        if (codigoProduto == 1) {
            IO.println("Eletrônico");
        } else if (codigoProduto == 2) {
            IO.println("Alimento");
        } else if (codigoProduto == 3) {
            IO.println("Roupa");
        } else if (codigoProduto == 4) {
            IO.println("Livro");
        } else {
            IO.println("Categoria inválida");
        }
    }

    static void planoAssinatura() {
        IO.println("EXERC. 28");
        int plano = 3;
        if (plano == 1) {
            IO.println("Plano Básico - R$ 29,90");
        } else if (plano == 2) {
            IO.println("Plano Intermediário - R$ 59,90");
        } else if (plano == 3) {
            IO.println("Plano Premium - R$ 99,90");
        } else {
            IO.println("Plano inválido");
        }
    }

    static void imcSimplificado() {
        IO.println("EXERC. 29");
        double imc = 27.3;
        if (imc < 18.5) {
            IO.println("Abaixo do peso");
        } else if (imc <= 24.9) {
            IO.println("Peso normal");
        } else if (imc <= 29.9) {
            IO.println("Sobrepeso");
        } else {
            IO.println("Obesidade");
        }
    }

    static void descontoPorTipoCliente() {
        IO.println("EXERC. 30");
        int tipoCliente = 4;
        double valorCompra = 1000.0;
        double descontoPercent = 0.0;
        if (tipoCliente == 1) {
            descontoPercent = 0.0;
        } else if (tipoCliente == 2) {
            descontoPercent = 0.05;
        } else if (tipoCliente == 3) {
            descontoPercent = 0.10;
        } else if (tipoCliente == 4) {
            descontoPercent = 0.15;
        }
        double valorFinal = valorCompra * (1 - descontoPercent);
        IO.println(String.format("Valor final: R$ %.2f", valorFinal));
    }

    static void maioridadeTernario() {
        IO.println("EXERC. 31");
        int idade = 17;
        String resultado = (idade >= 18) ? "Maior de idade" : "Menor de idade";
        IO.println(resultado);
    }

    static void aprovacaoTernario() {
        IO.println("EXERC. 32");
        double nota = 6.5;
        String situacao = (nota >= 7) ? "Aprovado" : "Reprovado";
        IO.println(situacao);
    }

    static void saldoSuficienteTernario() {
        IO.println("EXERC. 33");
        double saldo = 50.0;
        double valorProduto = 40.0;
        String compra = (saldo >= valorProduto) ? "Compra aprovada" : "Saldo insuficiente";
        IO.println(compra);
    }

    static void numeroParTernario() {
        IO.println("EXERC. 34");
        int numero = 10;
        String parImpar = (numero % 2 == 0) ? "Número par." : "Número ímpar.";
        IO.println(parImpar);
    }

    static void verificarDescontoTernario() {
        IO.println("EXERC. 35");
        double valorCompra = 120.0;
        String temDesconto = (valorCompra >= 100) ? "Tem desconto" : "Não tem desconto";
        IO.println(temDesconto);
    }

    static void verificarLoginTernario() {
        IO.println("EXERC. 36");
        boolean usuarioLogado = true;
        String loginMsg = usuarioLogado ? "Usuário logado" : "Usuário desconectado";
        IO.println(loginMsg);
    }

    static void verificarPermissaoTernario() {
        IO.println("EXERC. 37");
        boolean temPermissao = true;
        String acesso = temPermissao ? "Acesso liberado" : "Acesso negado";
        IO.println(acesso);
    }

    static void temperaturaTernario() {
        IO.println("EXERC. 38");
        int temperatura = 22;
        String tempMsg = (temperatura > 25) ? "Calor" : "Frio";
        IO.println(tempMsg);
    }

    static void freteTernario() {
        IO.println("EXERC. 39");
        double valorCompra = 200.0;
        double frete = (valorCompra >= 150) ? 0 : 20;
        IO.println(String.format("Frete: R$ %.2f", frete));
    }

    static void bonusSalarialTernario() {
        IO.println("EXERC. 40");
        double salario = 2800.0;
        double bonus = (salario < 3000) ? 500 : 200;
        IO.println(String.format("Bônus: R$ %.2f", bonus));
    }

    static void sistemaAprovacaoCompleto() {
        IO.println("EXERC. 41");
        double nota = 7.0;
        int presenca = 80;
        if (nota >= 7 && presenca >= 75) {
            IO.println("Aprovado");
        } else if (nota >= 5 && nota < 7) {
            IO.println("Recuperação");
        } else {
            IO.println("Reprovado");
        }
    }

    static void sistemaCompra() {
        IO.println("EXERC. 42");
        double saldo = 30.0;
        double valorProduto = 50.0;
        boolean clienteVip = true;
        if (saldo >= valorProduto) {
            IO.println("Compra aprovada");
        } else if (clienteVip) {
            IO.println("Compra aprovada pelo crédito VIP");
        } else {
            IO.println("Compra recusada");
        }
    }

    static void sistemaCinema() {
        IO.println("EXERC. 43");
        int idade = 20;
        boolean temCarteirinhaEstudante = false;
        if (idade < 12) {
            IO.println("Meia");
        } else if (temCarteirinhaEstudante) {
            IO.println("Meia");
        } else {
            IO.println("Inteira");
        }
    }

    static void sistemaLogin() {
        IO.println("EXERC. 44");
        boolean emailCorreto = true;
        boolean senhaCorreta = true;
        boolean contaAtiva = true;
        if (emailCorreto && senhaCorreta && contaAtiva) {
            IO.println("Login realizado");
        } else if (!contaAtiva) {
            IO.println("Conta bloqueada");
        } else {
            IO.println("Dados inválidos");
        }
    }

    static void descontoProgressivo() {
        IO.println("EXERC. 45");
        double valorCompra = 450.0;
        double porcentagem = 0.0;
        if (valorCompra <= 100) {
            porcentagem = 0.0;
        } else if (valorCompra <= 300) {
            porcentagem = 0.05;
        } else if (valorCompra <= 500) {
            porcentagem = 0.10;
        } else {
            porcentagem = 0.15;
        }
        double valorDesconto = valorCompra * porcentagem;
        double valorFinalCompra = valorCompra - valorDesconto;
        IO.println(String.format("Valor original: R$ %.2f", valorCompra));
        IO.println(String.format("Porcentagem de desconto: %.0f%%", porcentagem * 100));
        IO.println(String.format("Valor do desconto: R$ %.2f", valorDesconto));
        IO.println(String.format("Valor final da compra: R$ %.2f", valorFinalCompra));
    }

}
