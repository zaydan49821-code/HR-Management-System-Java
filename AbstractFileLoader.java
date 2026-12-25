package finalAd;

import java.io.File;
import java.util.*;

public abstract class AbstractFileLoader<T> {

    protected String basePath = "C:\\Users\\Home\\OneDrive\\Attachments\\dataset\\";

 
    public List<T> load(String fileName) {
        List<T> list = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(basePath + fileName))) {
            sc.nextLine(); 
            while (sc.hasNextLine()) { 
                String[] data = sc.nextLine().split("\t");
                try {
                    list.add(parseLine(data));
                } catch (Exception e) {
                    System.out.println("Can't read this line: " + Arrays.toString(data));
                }
            }
        } catch (Exception e) {
            System.out.println("No file name : " + fileName);
        }
        return list;
    } 


    protected abstract T parseLine(String[] fields);
}
