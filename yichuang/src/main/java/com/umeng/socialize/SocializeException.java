package com.umeng.socialize;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class SocializeException extends RuntimeException {
    private static final long b = 1;
    public int a;
    private String c;

    public SocializeException(int i, String str) {
        super(str);
        this.a = 5000;
        this.c = "";
        this.a = i;
        this.c = str;
    }

    public int getErrorCode() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.c;
    }

    public SocializeException(String str, Throwable th) {
        super(str, th);
        this.a = 5000;
        this.c = "";
        this.c = str;
    }

    public SocializeException(String str) {
        super(str);
        this.a = 5000;
        this.c = "";
        this.c = str;
    }
}
