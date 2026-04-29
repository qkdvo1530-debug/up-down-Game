package main.java.ch10_collection.practice.model.service;

import main.java.ch10_collection.practice.model.vo.Member;

import java.util.*;

public class LoginService {

    private Scanner sc = new Scanner(System.in);

    // 업다운 게임 시작
    // 1 ~ 100 사이 숫자 중 랜덤하게 한 숫자를 지정하고 업/다운 게임을 진행
    // 맞춘 횟수가 현재 로그인한 회원의 최초 또는 최고 기록인 경우 회원의 highScore 필드 값을 변경
    public void startGame(Member loginMember) {
        Random random = new Random();
        int answer = random.nextInt(100) + 1;
        int count = 0;

        System.out.println("[Game Start...]");
        while (true) {
            int input = sc.nextInt();
            count++;

            if (input > answer) {
                System.out.println("Down");
            } else if (input < answer) {
                System.out.println("Up");
            } else {
                System.out.println("정답!!");
                break;
            }
        }
        if (loginMember.getHighScore() == 0 || loginMember.getHighScore() > count) {
            loginMember.setHighScore(count);
            System.out.println("입력 시도 횟수 : " + count);
            System.out.println("*** 최고 기록 달성 ***");

        }
    }


    // 내 정보 조회
    // 로그인한 멤버의 정보 중 비밀번호를 제외한 나머지 정보만 화면에 출력
    public void selectMyInfo(Member loginMember) {
        System.out.println("[내 정보 조회]");
        System.out.println("아이디 : " + loginMember.getMemberId());
        System.out.println("이름 : " + loginMember.getMemberName());
        System.out.println("최고점수 : " + loginMember.getHighScore());
    }

    // 전체 회원 조회
    // 전체 회원의 아이디, 이름, 최고점수를 출럭
    public void selectAllMember(List<Member> members) {

        System.out.println("[전체 회원 조회]");
        System.out.println("[아이디]\t[이름]\t[최고점수]");
        for (Member member : members) {
            System.out.println(member.getMemberId() + "\t" + member.getMemberName() + "\t" + member.getHighScore());
        }

    }

    // 비밀번호 변경
    // 현재 비밀번호를 입력 받아
    // 같은 경우에만 새 비밀번호를 입력 받아 비밀번호 변경
    public void updatePassword(Member loginMember) {

        System.out.println("[비밀번호 변경]");
        while (true) {
            System.out.println("현재 비밀번호 입력 : ");
            String pw = sc.nextLine();

            if (!pw.equals(loginMember.getMemberPw())) {
                System.out.println("현재 비밀번호가 일치하지 않습니다.");
                continue;
            }
            System.out.println("새 비밀번호 : ");
            String pw1 = sc.nextLine();
            loginMember.setMemberPw(pw1);
            System.out.println("비밀번호가 변경되었습니다.");

            break;
        }


    }


}
