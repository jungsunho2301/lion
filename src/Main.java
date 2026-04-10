import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. 사용자 입력을 받기 위한 Scanner 객체 생성
        Scanner scanner = new Scanner(System.in);
        int lionCount = 0;

        // 2. 아기사자 수 입력 및 유효성 검사 (반복문 활용)
        // [체크리스트] 5 미만 입력 시 재입력을 요청하는 반복 처리가 있는가
        while (true) {
            System.out.println("🦁 저장할 아기사자 수를 5 이상 입력해주세요.");

            if (scanner.hasNextInt()) {
                lionCount = scanner.nextInt();
                scanner.nextLine(); // 버퍼 비우기 (엔터 키 제거)

                if (lionCount >= 5) {
                    break; // 5 이상이면 반복문 탈출
                } else {
                    System.out.println("❗ [오류] 5 이상 입력해주세요.");
                }
            } else {
                System.out.println("❗ [오류] 숫자만 입력 가능합니다.");
                scanner.next(); // 숫자가 아닌 입력값 버리기
            }
        }

        // 3. 입력받은 수만큼 이름을 저장할 배열 생성
        // [체크리스트] 입력받은 수만큼 배열을 생성하는가
        String[] lionNames = new String[lionCount];

        // 4. 아기사자 이름 입력 (반복문 활용)
        // [체크리스트] 반복문으로 아기사자 이름을 입력받아 배열에 저장하는가
        System.out.println("✏️ 아기사자 이름을 입력해주세요.");
        for (int i = 0; i < lionCount; i++) {
            lionNames[i] = scanner.nextLine();
        }

        // 5. 최종 명단 순회 및 출력
        // [체크리스트] 최종 명단을 순회하며 출력하는가
        System.out.println("\n📋 아기사자 명단을 최종적으로 출력합니다.");
        for (int i = 0; i < lionNames.length; i++) {
            System.out.println("🦁 " + (i + 1) + ". " + lionNames[i]);
        }

        // 6. 프로그램 종료 문구
        System.out.println("\n종료 코드 0(으)로 완료된 프로세스");

        // 스캐너 자원 해제
        scanner.close();
    }
}