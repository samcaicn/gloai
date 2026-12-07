package com.yunke.module_auxiliary.speech.token;
public class HttpResponse {
    private String errorMessage;
    String result;
    private int statusCode;
    String text;

    public HttpResponse()
    {
        return;
    }

    public String getErrorMessage()
    {
        return this.errorMessage;
    }

    public String getResult()
    {
        return this.result;
    }

    public int getStatusCode()
    {
        return this.statusCode;
    }

    public String getText()
    {
        return this.text;
    }

    public void setErrorMessage(String p1)
    {
        this.errorMessage = p1;
        return;
    }

    public void setResult(String p1)
    {
        this.result = p1;
        return;
    }

    public void setStatusCode(int p1)
    {
        this.statusCode = p1;
        return;
    }

    public void setText(String p1)
    {
        this.text = p1;
        return;
    }
}
