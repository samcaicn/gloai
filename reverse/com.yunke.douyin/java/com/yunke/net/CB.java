package com.yunke.net;
public abstract class CB extends com.yunke.net.CallBack implements retrofit2.Callback {

    public CB()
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
        if (com.yunke.net.YunkeNet.getInstance().getmCallBackHandler() != null) {
            com.yunke.net.YunkeNet.getInstance().getmCallBackHandler().onHandle(p2, p3, this);
        }
        return;
    }
}
