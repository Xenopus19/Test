public class OfficeWorker {
    private final Internet officeNet;

    public  OfficeWorker(Internet internet){
        officeNet = internet;
    }

    public void connect() {
        try {
            officeNet.connectTo("google.com");
            officeNet.connectTo("github.com");

            officeNet.connectTo("facebook.com");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}