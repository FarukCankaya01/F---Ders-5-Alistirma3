package tr.edu.medipol.yova.ogrenciWebServisi;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/ogrenci")
public class OgrenciRestApi {

    public record Ogrenci(String adSoyad, String numara, String okul) {}

    private List<Ogrenci> OGRENCI_VERITABANI = new ArrayList<>();

    {
        OGRENCI_VERITABANI.add(new Ogrenci("Ali","100001","Medipol"));
        OGRENCI_VERITABANI.add(new Ogrenci("Ayse","100002","Medipol"));
        OGRENCI_VERITABANI.add(new Ogrenci("Mehmet","100003","Medipol"));
    }

    @GetMapping("/")
    public List<Ogrenci> listele(){
        return OGRENCI_VERITABANI;
    }

    @PostMapping("/")
    public Ogrenci ekle(@RequestBody Ogrenci ogrenci){
        OGRENCI_VERITABANI.add(ogrenci);
        return ogrenci;
    }
}