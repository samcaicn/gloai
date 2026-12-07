package com.yunke.shenlanvoice.http;
public class IRequest {

    public IRequest()
    {
        return;
    }

    public static com.yunke.shenlanvoice.http.PostRequest downLoadFiled(android.content.Context p1, String p2)
    {
        return new com.yunke.shenlanvoice.http.PostRequest(p1, p2);
    }

    public static com.yunke.shenlanvoice.http.GetRequest get(android.content.Context p1, String p2)
    {
        return new com.yunke.shenlanvoice.http.GetRequest(p1, p2);
    }

    public static com.yunke.shenlanvoice.http.GetRequest get(android.content.Context p1, String p2, java.util.Map p3)
    {
        return new com.yunke.shenlanvoice.http.GetRequest(p1, p2, p3);
    }

    public static com.yunke.shenlanvoice.http.GetRequest get(android.content.Context p1, String p2, java.util.Map p3, boolean p4)
    {
        return new com.yunke.shenlanvoice.http.GetRequest(p1, p2, p3, p4);
    }

    public static com.yunke.shenlanvoice.http.GetRequest get(android.content.Context p1, String p2, boolean p3)
    {
        return new com.yunke.shenlanvoice.http.GetRequest(p1, p2, Boolean.valueOf(p3));
    }

    public static com.yunke.shenlanvoice.http.PostRequest post(android.content.Context p1, String p2)
    {
        return new com.yunke.shenlanvoice.http.PostRequest(p1, p2);
    }

    public static com.yunke.shenlanvoice.http.PostRequest post(android.content.Context p1, String p2, Object p3)
    {
        return new com.yunke.shenlanvoice.http.PostRequest(p1, p2, p3);
    }

    public static com.yunke.shenlanvoice.http.PostRequest post(android.content.Context p1, String p2, java.util.Map p3)
    {
        return new com.yunke.shenlanvoice.http.PostRequest(p1, p2, p3);
    }

    public static com.yunke.shenlanvoice.http.PostRequest post(android.content.Context p1, String p2, java.util.Map p3, int p4)
    {
        return new com.yunke.shenlanvoice.http.PostRequest(p1, p2, p3, p4);
    }

    public static com.yunke.shenlanvoice.http.PostRequest post(android.content.Context p1, String p2, java.util.Map p3, java.util.Map p4)
    {
        return new com.yunke.shenlanvoice.http.PostRequest(p1, p2, p3, p4);
    }

    public static com.yunke.shenlanvoice.http.PostRequest post(android.content.Context p1, String p2, java.util.Map p3, boolean p4)
    {
        return new com.yunke.shenlanvoice.http.PostRequest(p1, p2, p3, p4);
    }
}
