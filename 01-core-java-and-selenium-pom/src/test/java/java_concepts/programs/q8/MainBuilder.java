package java_concepts.programs.q8;

public class MainBuilder {
    public static void main(String[] args) {
        HttpsRequest postRequest = new HttpsRequest.Builder("Https://example.praveen.ai","POST")
                .setBody("this is body")
                .setTimeoutSeconds(22)
                .build();

        System.out.println(postRequest.toString());


        try{
            HttpsRequest r2 = new HttpsRequest.Builder("Https://example.praveen.ai","GET")
                    .setBody("this is body")
                    .setTimeoutSeconds(-1)
                    .build();

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
