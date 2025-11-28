package programa;

//PRIMEIRO PROGRAMA QUE FIZ HAHA :)

import java.time.LocalDate;

import java.time.LocalTime;

import java.time.format.DateTimeFormatter;

import java.util.Calendar;

import java.util.Scanner;



public class projetoFinal {

	public static void main(String[] args) {

	Scanner skt = new Scanner(System.in);



	String nome;

	boolean pag1 = true;

	int decisao;



	System.out.println(" -----------------------------------------");

	System.out.println("Olá usuário, por favor informe o seu nome");

	nome = skt.next();

	System.out.println(" -----------------------------------------");

	System.out.println("--Seja bem vindo " + nome + "!--");



	while (pag1 == true) {

	System.out.println(" -----------------------------------------");

	System.out.println("Qual o serviço você gostaria de acessar ?");

	System.out.println("Digite (1) para mostrar o horário e a data atual");

	System.out.println("Digite (2) para imprimir o calendario do mês ");

	System.out.println("Digite (3) para abrir a calculadora ");

	System.out.println("Digite (4) para abrir o jogo do coelho");

	System.out.println("Digite (5) fim do programa ");

	decisao = skt.nextInt();

	System.out.println("-----------------------------------------");

	switch (decisao) {

	case 1:

	mstrdata();

	break;

	case 2:

	calendario();

	break;

	case 3:

	calculadora();

	break;

	case 4:

	coelhoJogo();

	break;

	case 5:

	pag1 = false;

	System.out.println("Até! " + nome);

	System.out.println("Encerrando...");



	}



	}



	skt.close();

	}



	static void mstrdata() {

	Scanner skt = new Scanner(System.in);

	int voltar = 0;

	LocalDate dataAtual;

	LocalTime horaAtual;

	DateTimeFormatter formatter;

	String horaFormat;

	boolean erro = true;

	int voltz = 0;



	dataAtual = LocalDate.now();



	horaAtual = LocalTime.now();



	formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

	// formata a hor atual

	horaFormat = horaAtual.format(formatter);



	System.out.println("A data de hoje é : " + dataAtual);

	System.out.println("A hora atual é: " + horaFormat);

	// System.out.println("A hora atual é: " + horaAtual);

	// acima irá mostrar a hora caso ela não fosse formatada



	System.out.println("Digite (1) para voltar");

	voltar = skt.nextInt();

	// usei esse if so para não dar erro caso o usuário digite outro número sem ser

	// 1

	if (voltar != 1) {

	while (erro) {

	System.out.println("ERRO ,digite corretamente (1) para sair ");

	voltz = skt.nextInt();

	if (voltz == 1) {

	erro = false;

	}

	}



	}



	}



	static void calculadora() {

	Scanner skt = new Scanner(System.in);

	String conta;

	boolean pcalc = true;

	int tamanho;

	double resultado;



	while (pcalc) {

	System.out.println("Informe qual tipo de operação você deseja fazer ");

	System.out.println("Digite + para soma ");

	System.out.println("Digite - para subtração");

	System.out.println("Digite * para multiplicação");

	System.out.println("Digite / para divisão");

	System.out.println("Digite (0) para sair da calculadora");

	conta = skt.next();



	if (conta.equals("0")) {

	pcalc = false;

	continue; // volta pro menu

	}



	System.out.println("Informe quantos números você vai utilizar na operação");

	tamanho = skt.nextInt();

	double vetor[] = new double[tamanho];



	for (int i = 0; i < tamanho; i++) {

	System.out.println("Informe o " + (i + 1) + "º número:");

	vetor[i] = skt.nextDouble();

	}



	resultado = 0; // aqui é para reiniciar o resultado

	switch (conta) {

	case "+":

	for (int j = 0; j < vetor.length; j++) {

	resultado += vetor[j];

	}

	System.out.println("O resultado final da operação será: " + resultado);

	System.out.println("-----------------------------------------");

	break;



	case "-":

	resultado = vetor[0]; // o resultado começa com o primeiro numero do vetor

	for (int j = 1; j < vetor.length; j++) {

	resultado -= vetor[j];

	}

	System.out.println("O resultado final da operação será: " + resultado);

	System.out.println("-----------------------------------------");

	break;



	case "*":

	resultado = 1; // o resultado começa em 1

	for (int j = 0; j < vetor.length; j++) {

	resultado *= vetor[j];

	}

	System.out.println("O resultado final da operação será: " + resultado);

	System.out.println("-----------------------------------------");

	break;



	case "/":

	resultado = vetor[0]; // o resultado começa com o primeiro nmero d vetor

	for (int j = 1; j < vetor.length; j++) {

	if (vetor[j] != 0) {

	resultado /= vetor[j];

	} else {

	System.out.println("Erro: não tenm como dividir por 0 ");

	System.out.println("-----------------------------------------");

	resultado = 0; // reset

	break;

	}

	}

	System.out.println("O resultado final da operação será: " + resultado);

	System.out.println("-----------------------------------------");

	break;



	default:



	System.out.println("Erro: essa operação não está inserida ou está incorreta, tente novamente");

	System.out.println("-----------------------------------------");

	break;

	}

	}



	}



	static void coelhoJogo() {

	Scanner skt = new Scanner(System.in);



	int matriz[][] = new int[5][5];

	int valor = 1;

	int palpiteL;

	int palpiteC;

	int linhaCoelho;

	int colunaCoelho;



	for (int i = 0; i < 5; i++) {

	for (int j = 0; j < 5; j++) {

	matriz[i][j] = valor++;

	}

	}

	// aleatoriza a posição do coelho

	linhaCoelho = (int) (Math.random() * 5);

	colunaCoelho = (int) (Math.random() * 5);



	System.out.println("-----------------------------------------");

	System.out.println("Bem-vindo ao Jogo do Coelho!");

	System.out.println("Você tem que adivinhar onde o coelho está escondido na matriz 5x5 ");

	System.out.println("Você tem 6 chances para tentar encontrar o coelho");



	// tentativas

	for (int tentativas = 0; tentativas < 6; tentativas++) {

	System.out.println("Tentativa " + (tentativas + 1) + ":");

	System.out.print("Digite a linha (0-5): ");

	palpiteL = skt.nextInt();

	if ((palpiteL > 5) || (palpiteL < 0)) {

	System.out.println(" Valor inexistente na matriz");

	}

	System.out.print("Digite a coluna (0-5): ");

	palpiteC = skt.nextInt();

	if ((palpiteC > 5) || (palpiteC < 0)) {

	System.out.println(" Valor inexistente na matriz");

	}



	// verfica o palpite

	if (palpiteL == linhaCoelho && palpiteC == colunaCoelho) {

	System.out.println("Parabéns! Você encontrou o coelho !");

	System.out.println("Ele estava na posição : [" + linhaCoelho + "][" + colunaCoelho + "]");

	break;

	} else {

	System.out.println("Errado! Tente novamente");

	}



	if (tentativas == 5) {

	System.out.println("-----------------------------------------");

	System.out.println("Você perdeu!");

	System.out.println("Você usou todas as suas tentativas. O coelho estava na posição [" + linhaCoelho

	+ "][" + colunaCoelho + "]");



	}

	}



	// mostra a matriz ao final do jogo

	System.out.println("A matriz era:");

	for (int i = 0; i < 5; i++) {

	for (int j = 0; j < 5; j++) {

	System.out.print(matriz[i][j] + "\t");

	}

	System.out.println();



	}

	System.out.println("Fim de jogo ,obrigado por jogar, voltando ao menu");

	System.out.println("-----------------------------------------");



	}



	static void calendario() {

	Scanner skt = new Scanner(System.in);

	Calendar cal;

	boolean n2 = true;

	int diaSemana;

	int diaMes;

	int escolha2 = 2;



	cal = Calendar.getInstance();

	cal.set(2024, Calendar.SEPTEMBER, 1);



	while (n2) {

	System.out.println("Dom Seg Ter Qua Qui Sex Sab");



	diaSemana = cal.get(Calendar.DAY_OF_WEEK);

	diaMes = cal.getActualMaximum(Calendar.DAY_OF_MONTH);



	for (int i = 1; i < diaSemana; i++) {

	System.out.print(" ");

	}

	// aqui o programa imprime os dias do mes em formato de calendario.

	for (int dia = 1; dia <= diaMes; dia++) {

	System.out.printf("%3d ", dia);

	if ((dia + diaSemana - 1) % 7 == 0) {

	System.out.println();

	}

	}



	System.out.println("\n Digite (1) para voltar ao menu ou (2) para ver o calendario novamente");

	escolha2 = skt.nextInt();

	if (escolha2 == 1) {

	n2 = false;

	} else if (escolha2 != 2) {

	System.out.println("Opção inválida,Retornando ao menu");

	System.out.println(" -----------------------------------------");

	n2 = false;

	}

	}

	}

}