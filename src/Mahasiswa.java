import java.util.*;

public class Mahasiswa {
    public static void main(String[] args){
        List<String> datalist = new ArrayList<>();
        datalist.add("Bayu");
        datalist.add("Arka");
        datalist.add("Oxsa");

        datalist.remove("Arka");

        System.out.println("Data List" + datalist);

        Set<String> dataSet = new HashSet<>();
        dataSet.add("Milo");
        dataSet.add("Hilo");
        dataSet.add("Dancow");

        System.out.println("Data Set:" + dataSet);

        Set<String> dataSet1 = new LinkedHashSet<>();
        dataSet1.add("Nevy");
        dataSet1.add("Mina");
        dataSet1.add("sasa");
        dataSet1.add("Reyma");

        System.out.println("Data Set:" + dataSet1);

        Set<String> dataSet2 = new TreeSet<>();
        dataSet2.add("varnindo");
        dataSet2.add("marfanglo");
        dataSet2.add("Carkang");
        dataSet2.add("Jesvia");
        dataSet2.add("Zirtoman");

        System.out.println("Data Set:" + dataSet2);

        Map<String,Integer> stokBuah = new HashMap<>();
        stokBuah.put("mangga", 50);
        stokBuah.put("alpukat", 80);

        stokBuah.remove ("mangga");

        System.out.println("Stok mangga" + stokBuah.get("mangga"));
        System.out.println("Stok alpukat" + stokBuah.get("alpukat"));
    }
}