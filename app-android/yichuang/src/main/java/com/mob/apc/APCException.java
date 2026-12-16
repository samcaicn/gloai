package com.mob.apc;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class APCException extends Exception {
    public int errorCode;

    public APCException(String str) {
        super(str);
        this.errorCode = 0;
    }

    public APCException(int i, String str) {
        super(str);
        this.errorCode = 0;
        this.errorCode = i;
    }

    public APCException(Throwable th) {
        super(th);
        this.errorCode = 0;
    }
}
