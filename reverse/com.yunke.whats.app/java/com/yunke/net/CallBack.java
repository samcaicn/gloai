package com.yunke.net;
public abstract class CallBack {

    public CallBack()
    {
        return;
    }

    public void netFail(retrofit2.Call p2, String p3)
    {
        com.yunke.util.L.e(new StringBuilder().append("请求失败 ： ").append(p3).toString());
        return;
    }

    public void onError(Object p1)
    {
        return;
    }

    public abstract void onSuccess(Object p0);
}
