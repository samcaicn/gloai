package com.yunke.shenlanvoice.model;
public class BaseResponse {
    private String code;
    private String message;
    private boolean success;

    public BaseResponse()
    {
        return;
    }

    public String getCode()
    {
        return this.code;
    }

    public String getMessage()
    {
        return this.message;
    }

    public boolean isSuccess()
    {
        return this.success;
    }

    public void setCode(String p1)
    {
        this.code = p1;
        return;
    }

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }

    public String toString()
    {
        return new StringBuilder().append("BaseResponse{message=\'").append(this.message).append(39).append(", code=\'").append(this.code).append(39).append(", success=").append(this.success).append(125).toString();
    }
}
