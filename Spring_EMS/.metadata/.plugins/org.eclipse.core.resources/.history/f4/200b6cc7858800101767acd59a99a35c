package ems.Main;

import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import ems.Service.EmsService;
import ems.Set.EmsSet;

public class MainClass {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
		EmsService emsService = ctx.getBean("emsService", EmsService.class);

		
		while(true) {
			System.out.println("======EMS MENU======");
			System.out.println("1. 등록 2. 삭제 3. 조회 4. 수정 0. 종료");
			System.out.println("메뉴번호 선택: ");
			
			int menu = s.nextInt();
			s.nextLine();
			String sNo, sName, sGender, sMajor;
			int sAge;
			switch(menu) {
				case 1:
					System.out.println("학번: ");
					sNo = s.nextLine();
					System.out.println("성명: ");
					sName = s.nextLine();
					System.out.println("나이: ");
					sAge = s.nextInt();
					s.nextLine();
					System.out.println("성별: ");
					sGender = s.nextLine();
					System.out.println("전공: ");
					sMajor = s.nextLine();
					emsService.insert(new EmsSet(sNo, sName, sAge, sGender, sMajor));
					System.out.println("======생성 완료======");
					System.out.println(" ");
					break;
				case 2:
					System.out.println("삭제할 학번: ");
					sNo = s.nextLine();
					emsService.delete(new EmsSet(sNo));
					System.out.println("======삭제 완료======");
					System.out.println(" ");
					break;
				case 3:
					System.out.println("조회할 학번: ");
					sNo = s.nextLine();
					EmsSet es =emsService.select(new EmsSet(sNo));
					if(es != null) {
						System.out.println("======조회 완료======");
						System.out.println("학번: "+es.getsNo()+" | 이름: "+es.getsName()+" | 나이: "+es.getsAge()+" | 성별: "+es.getsGender()+" | 전공: "+es.getsMajor());
						System.out.println(" ");
					}else{
						System.out.println("x");
					}
					break;
				case 4:
					System.out.println("바꿀 계정 학번: ");
					sNo = s.nextLine();
					System.out.println("성명: ");
					sName = s.nextLine();
					System.out.println("나이: ");
					sAge = s.nextInt();
					s.nextLine();
					System.out.println("성별: ");
					sGender = s.nextLine();
					System.out.println("전공: ");
					sMajor = s.nextLine();
					emsService.update(new EmsSet(sNo, sName, sAge, sGender, sMajor));
					System.out.println("======수정 완료======");
					System.out.println(" ");
					break;
				case 0:
					s.close();
					ctx.close();
					break;
			}
		}

	}

}
