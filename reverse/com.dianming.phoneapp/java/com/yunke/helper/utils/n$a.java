package com.yunke.helper.utils;
 class n$a implements com.umeng.message.IUmengRegisterCallback {

    n$a()
    {
        return;
    }

    public void onFailure(String p3, String p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("register device fail ,");
        v0_1.append(p3);
        v0_1.append(",");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }

    public void onSuccess(String p3)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("register device success ,device token: ");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }
}
