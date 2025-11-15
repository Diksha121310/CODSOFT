import java.util.Scanner;
import java.net.HttpURLConnection;
import java.net.URL;

public class converter{
    private static double getExRate(String base, String target){
        try{
            String url = "https://open.er-api.com/v6/latest/" + base;
            URL u = new URL(url);
            HttpURLConnection conn = (HttpURLConnection)u.openConnection();
            conn.setRequestMethod("GET");
            Scanner sc = new Scanner(u.openStream());
            StringBuilder result = new StringBuilder();
            while (sc.hasNext()) {
                result.append(sc.nextLine());
            }
            sc.close();
            String searchkey ="\""+target+"\":";
            int i = result.indexOf(searchkey);
            if(i==-1){
                return -1;
            }
            int s = i+searchkey.length();
            int e = result.indexOf(",",s);
            String v = result.substring(s,e);
            return Double.parseDouble(v);
        }
        catch(Exception e){
            System.out.println("Error fetching");
            return -1;
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("\n -------Currency Converter-----");
        System.out.println("Enter Base Currency:");
        String b = sc.next().toUpperCase();
        System.out.println("Enter Target Currency:");
        String t = sc.next().toUpperCase();
        System.out.println("Enter Amount:");
        double a = sc.nextDouble();
        double r = getExRate(b, t);
        if(r==-1){
            System.out.println("Conversion failed");
        }
        else{
            double ca = a*r;
            System.out.println("\n"+b+"="+r+" "+t);
            System.out.println(a+" "+b+"="+ca+" "+t);
        }
    }
}