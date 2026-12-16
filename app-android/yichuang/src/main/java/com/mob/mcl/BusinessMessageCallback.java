package com.mob.mcl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class BusinessMessageCallback implements BusinessMessageListener {
    public static final int STATUS_NO_RECEIVED = 0;
    public static final int STATUS_RECEIVED = 1;

    public abstract void messageReceived(int i, int i2, String str, String str2);

    @Override // com.mob.mcl.BusinessMessageListener
    public void messageReceived(int i, String str, String str2) {
    }
}
