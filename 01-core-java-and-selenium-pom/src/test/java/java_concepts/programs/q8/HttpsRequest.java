package java_concepts.programs.q8;

import java.util.HashMap;

public class HttpsRequest {
    private String url;
    private String method;
    private  HashMap<Integer,Integer> header;
    private String body;
    private int timeoutSeconds;

    public HttpsRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.header =  null;
        this.body = builder.body;
        this.timeoutSeconds = builder.timeoutSeconds;
    }

    @Override
    public String toString() {
        return "HttpsRequest{" +
                "url='" + url + '\'' +
                ", method='" + method + '\'' +
                ", header=" + header +
                ", body='" + body + '\'' +
                ", timeoutSeconds=" + timeoutSeconds +
                '}';
    }

    public static class Builder{
        private String url;
        private String method;

        private HashMap<Integer,Integer> header;
        private String body;
        private int timeoutSeconds;
        public Builder(String url , String method){
            this.url = url;
            this.method = method;
        }

        public Builder setHeader(HashMap<Integer, Integer> header) {
            this.header = header;
            return this;
        }

        public Builder setBody(String body) {
            this.body = body;
            return this;
        }

        public Builder setTimeoutSeconds(int timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }

        public HttpsRequest build(){

            if( timeoutSeconds <0 ){
                throw new IllegalArgumentException("This request is invalid");
            }
           return new HttpsRequest(this);
        }



    }
}
