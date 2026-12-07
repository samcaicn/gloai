package com.yunke.shenlanvoice.http;
public class PostRequest extends com.yunke.shenlanvoice.http.BaseRequest {

    public PostRequest(android.content.Context p1, String p2)
    {
        this.url = p2;
        this.context = p1;
        return;
    }

    public PostRequest(android.content.Context p1, String p2, Object p3)
    {
        this.url = p2;
        this.context = p1;
        this.params = com.yunke.shenlanvoice.http.GsonUtils.toJson(p3);
        return;
    }

    public PostRequest(android.content.Context p1, String p2, java.util.Map p3)
    {
        this.url = p2;
        this.context = p1;
        this.params1 = p3;
        this.params = com.yunke.shenlanvoice.http.GsonUtils.toJson(p3);
        return;
    }

    public PostRequest(android.content.Context p1, String p2, java.util.Map p3, int p4)
    {
        this.url = p2;
        this.context = p1;
        this.params1 = p3;
        this.timeOut = p4;
        this.params = com.yunke.shenlanvoice.http.GsonUtils.toJson(p3);
        return;
    }

    public PostRequest(android.content.Context p1, String p2, java.util.Map p3, java.util.Map p4)
    {
        this.url = p2;
        this.context = p1;
        this.params1 = p3;
        this.fileParams = p4;
        return;
    }

    public PostRequest(android.content.Context p1, String p2, java.util.Map p3, boolean p4)
    {
        this.url = p2;
        this.context = p1;
        this.params = com.yunke.shenlanvoice.http.GsonUtils.toJson(p3);
        this.addHeader = p4;
        return;
    }

    public void execute(com.yunke.shenlanvoice.http.RequestListener p4)
    {
        com.yunke.shenlanvoice.http.RequestManager.loadString(this.context, this.params, this.url, p4);
        return;
    }

    public void execute1(com.yunke.shenlanvoice.http.RequestListener p5)
    {
        com.yunke.shenlanvoice.http.RequestManager.loadString(this.context, "post", this.params1, this.url, p5);
        return;
    }

    public void execute2(com.yunke.shenlanvoice.http.RequestListener p5)
    {
        com.yunke.shenlanvoice.http.RequestManager.loadString(this.context, this.params1, this.fileParams, this.url, p5);
        return;
    }

    public void execute3(com.yunke.shenlanvoice.http.RequestListener p5)
    {
        com.yunke.shenlanvoice.http.RequestManager.loadStringLog(this.context, this.params1, this.fileParams, this.url, p5);
        return;
    }
}
