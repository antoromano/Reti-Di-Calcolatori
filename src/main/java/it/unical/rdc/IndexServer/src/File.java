import java.io.Serializable;

public class File implements Serializable{
    private String fileName;
    private String[] keywords;
    private String contenuto;
    
    public File(String f,String[] k,String c){
        super();
        this.fileName=f;this.keywords=k;this.contenuto=c;
    }
    public String getContenuto() {
        return contenuto;
    }
    public String getFileName() {
        return fileName;
    }
    public String[] getKeywords() {
        return keywords;
    }
    
}
