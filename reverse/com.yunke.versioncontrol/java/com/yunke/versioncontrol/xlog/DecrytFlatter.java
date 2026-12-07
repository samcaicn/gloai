package com.yunke.versioncontrol.xlog;
public class DecrytFlatter implements com.elvishew.xlog.flattener.Flattener2 {
    private android.content.Context mContext;

    public DecrytFlatter(android.content.Context p1)
    {
        this.mContext = p1;
        return;
    }

    public CharSequence flatten(long p2, int p4, String p5, String p6)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(com.yunke.versioncontrol.utils.TimeUtil.getDateString(p2));
        v0_1.append(32);
        v0_1.append(com.elvishew.xlog.LogLevel.getShortLevelName(p4));
        v0_1.append(47);
        v0_1.append(p5);
        v0_1.append(58);
        v0_1.append(p6);
        return cn.hutool.crypto.SmUtil.sm4("c23q567c901s345h".getBytes()).encryptHex(v0_1.toString().toString().getBytes());
    }
}
