package com.bfhl.api.model;

public class ResponseModel {

    private boolean is_success = true;
    private String official_email = "diya1738.be23@chitkara.edu.in";
    private Object data;

    public ResponseModel(boolean is_success,String official_email,Object data) {
        this.is_success=is_success;
        this.official_email=official_email;
        this.data = data;
    }

    public boolean isIs_success() { return is_success; }
    public String getOfficial_email() { return official_email; }
    public Object getData() { return data; }
}