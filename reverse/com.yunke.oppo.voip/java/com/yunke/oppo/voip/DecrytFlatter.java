package com.yunke.oppo.voip;
public class DecrytFlatter implements com.elvishew.xlog.flattener.Flattener, com.elvishew.xlog.flattener.Flattener2 {
    private android.content.Context mContext;

    public DecrytFlatter(android.content.Context p1)
    {
        this.mContext = p1;
        return;
    }

    public CharSequence flatten(int p7, String p8, String p9)
    {
        return this.flatten(System.currentTimeMillis(), p7, p8, p9);
    }

    public CharSequence flatten(long p2, int p4, String p5, String p6)
    {
        return new StringBuilder().append(com.yunke.oppo.voip.Utils.formatDateTime(p2)).append(124).append(com.elvishew.xlog.LogLevel.getShortLevelName(p4)).append(int v3).append(p5).append(124).append(p6).toString();
    }
}
