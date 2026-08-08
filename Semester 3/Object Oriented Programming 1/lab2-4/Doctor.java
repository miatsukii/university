public class Doctor {
    private int iddoc;
    private String name;
    private String docspe;

    public Doctor(int iddoc, String name, String docspe) {
        this.iddoc = iddoc;
        this.name = name;
        this.docspe = docspe;
    }
    public int getIddoc() {
        return iddoc;
    }
    public String getName() {
        return name;
    }
    public String getDocspe() {
        return docspe;
    }
    public void setIddoc(int iddoc) {
        this.iddoc = iddoc;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setDocspe(String docspe) {
        this.docspe = docspe;
    }
    @Override
    public String toString() {
        return "Doctor ID: " + iddoc + ", Name: " + name + ", Specialty: " + docspe;
    }
}