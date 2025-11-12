import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import javazoom.jl.player.Player;


public class Main {
    public static void main(String[] args) {
        Thread playMus = new Thread(()->{
            try (FileInputStream inputStream = new FileInputStream("Cheek_To_Cheek.mp3")) {
                Player player = new Player(inputStream);
                player.play();
            } catch (Exception e) {
                System.out.println("Ошибка: "+e.getMessage());
            }
        });
        Thread loadImage = new Thread(()->{
            boolean isNotEnd = true;
            Scanner sc = new Scanner(System.in);
            LoadPic si = new LoadPic();
            while (isNotEnd){
                System.out.println("\nСкачать картинку? 1 – да");
                if(sc.nextInt()==1){
                    System.out.println("Как будет называться скачанный файл?");
                    String nameFle = sc.next();
                    if(nameFle.isEmpty()){
                        nameFle = si.savePathEx;
                    }
                    System.out.println("Пример ссылки:\t"+si.fileURLEx);
                    System.out.println("Вставьте ссылку: ");
                    String url = sc.next();
                    si.downloadImage(url, nameFle);
                }else{
                    isNotEnd = false;
                }
            }
        });
        List<Thread> doThis = Arrays.asList(playMus,
                loadImage);
        doThis.stream().parallel().forEach(Thread::start);

    }
}