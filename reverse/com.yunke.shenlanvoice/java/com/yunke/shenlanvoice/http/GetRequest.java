package com.yunke.shenlanvoice.http;
public class GetRequest extends com.yunke.shenlanvoice.http.BaseRequest {

    public GetRequest(android.content.Context p1, String p2)
    {
        this.url = p2;
        this.context = p1;
        return;
    }

    public GetRequest(android.content.Context p1, String p2, Boolean p3)
    {
        this.url = p2;
        this.context = p1;
        this.addHeader = p3.booleanValue();
        return;
    }

    public GetRequest(android.content.Context p1, String p2, java.util.Map p3)
    {
        this.url = p2;
        this.context = p1;
        this.params1 = p3;
        return;
    }

    public GetRequest(android.content.Context p1, String p2, java.util.Map p3, boolean p4)
    {
        this.url = p2;
        this.context = p1;
        this.params1 = p3;
        this.addHeader = p4;
        return;
    }

    public void execute1(com.yunke.shenlanvoice.http.RequestListener p5)
    {
        com.yunke.shenlanvoice.http.RequestManager.loadString(this.context, "get", this.params1, this.url, p5);
        return;
    }
}
