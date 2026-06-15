package com.entity;

import java.util.Random;

public class Aluno {
	private String nome;
	private String turma;
	private int[] nota;
	private static final Random r = new Random();
	private int matricula = r.nextInt(100000);
	private int notaCounter = 0;

	public Aluno(String nome, int quantidadeDeProvas, String turma){
		this.nome = nome;
		nota = new int[quantidadeDeProvas];
		this.turma = turma;
	}

	public String getNome() {
	    return this.nome;
	}

	public void setNome(String nome) {
	    this.nome = nome;
	}

	public String getTurma() {
	    return this.turma;
	}

	public void setTurma(String turma) {
	    this.turma = turma;
	}

	public int getMatricula() {
	    return this.matricula;
	}


	public void addNota(int nota){
		if (notaCounter < this.nota.length) {
			this.nota[notaCounter] = nota;
			notaCounter++;
		} else{
			System.out.println("Todas as notas já foram preenchidas");
		}
	}


	public void exibirNotas(){
		System.out.println("Notas de " + nome + ": ");
		for (int i = 0; i < notaCounter; i++) {
			System.out.println("Prova " + (i+1) + ": " + nota[i]);
		}
	}

	public double mediaNotas(){
		if (notaCounter==0) 
			return 0;

		int soma =0;
		for (int i = 0; i < notaCounter; i++) {
			 soma+=nota[i];
		}
		return (double) soma / notaCounter;
	}

}
