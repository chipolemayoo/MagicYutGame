import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScoreManager {
    
    // 게임 결과를 파일에 저장하는 메소드
    public static void saveScore(String winnerName) {
        try {
            // 프로젝트 폴더에 "game_history.txt" 파일을 만듭니다.
            File file = new File("game_history.txt");
            
            // true는 '이어쓰기 모드'입니다. (기존 기록을 지우지 않고 아래에 추가)
            BufferedWriter writer = new BufferedWriter(new FileWriter(file, true));
            
            // 현재 날짜와 시간 구하기
            //SimpleDateFormat sdf = new StringUtil("yyyy-MM-dd HH:mm:ss"); // *StringUtil이 아니라 SimpleDateFormat
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String time = format.format(new Date());
            
            // 파일에 쓸 내용: [시간] 승자 이름
            String content = "[" + time + "] " + winnerName + " 승리!\n";
            
            writer.write(content); // 파일에 쓰기
            writer.close();        // 파일 닫기 (저장 완료)
            
            System.out.println("게임 결과 저장 완료: " + content);
            
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("파일 저장 중 에러 발생!");
        }
    }
}