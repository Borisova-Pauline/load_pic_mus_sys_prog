import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LoadPic {
    String fileURLEx = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR7SddcGeRJo2Xyf4hoFCefkiWWzDNYFZkvsoqEWXhe1w&s=10";
    String savePathEx = "image.png";

    public void downloadImage(String fileURL, String savePath) {
        try{
            URL url = new URL(fileURL);
            InputStream in = url.openStream();
            Path destination = Paths.get(savePath+".png");
            Files.copy(in, destination);
            System.out.println("Скачано");
            in.close();
        }catch(Exception e){
            System.out.println("Ошибка: "+e.getMessage());
        }
    }
}
