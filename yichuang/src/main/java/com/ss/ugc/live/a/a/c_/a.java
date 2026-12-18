package com.ss.ugc.live.a.a.c_;

/* compiled from: BaseGetResourceException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends RuntimeException {
    private com.ss.ugc.live.a.a.c a;

    public a(String str, com.ss.ugc.live.a.a.c cVar) {
        super(str);
        this.a = cVar;
    }

    public a(String str, Throwable th, com.ss.ugc.live.a.a.c cVar) {
        super(str, th);
        this.a = cVar;
    }

    public long b() {
        return this.a.a();
    }

    public com.ss.ugc.live.a.a.c c() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String runtimeException = super.toString();
        Throwable cause = getCause();
        if (cause == null || cause == this) {
            return runtimeException;
        }
        return runtimeException + "\n" + cause.toString();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.a.toString() + "\navailable disk space:" + com.ss.ugc.live.a.a.e_.c.a() + "KB\n" + super.getMessage();
    }
}
