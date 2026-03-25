package com.linkcode.inhrHierachical3;

public class girl extends father{
	public void job() {
		System.out.println("job");
	}
	public static void main(String[] args) {
		girl Girl=new girl();
		Girl.job();
		Girl.work();
		boy Boy=new boy();
		Boy.study();
	}
}
