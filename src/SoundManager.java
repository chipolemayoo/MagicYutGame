import javax.sound.sampled.*;
import java.io.File;

public class SoundManager {

    // 배경음악 재생 (무한 반복)
    public static void playBGM(String fileName) {
        new Thread(() -> { // 게임이 멈추지 않게 별도 스레드에서 재생
            try {
                File file = new File("sounds/" + fileName);
                if (!file.exists()) {
                    System.out.println("BGM 파일이 없습니다: " + fileName);
                    return;
                }
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY); // 무한 반복 설정
                clip.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    // 효과음 재생 (1회성)
    public static void playEffect(String fileName) {
        new Thread(() -> {
            try {
                File file = new File("sounds/" + fileName);
                if (!file.exists()) {
                    System.out.println("효과음 파일이 없습니다: " + fileName);
                    return;
                }
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}