package com.yunke.net;
public abstract class a extends com.yunke.net.b implements retrofit2.Callback {

    public a()
    {
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        this.netFail(p1, p2.getMessage());
        return;
    }

    public void onResponse(retrofit2.Call p2, retrofit2.Response p3)
    {
        if (com.yunke.net.d.b().c() != null) {
            com.yunke.net.d.b().c().a(p2, p3, this);
        }
        return;
    }
}
