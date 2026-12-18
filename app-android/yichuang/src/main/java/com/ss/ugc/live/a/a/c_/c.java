package com.ss.ugc.live.a.a.c_;

/* compiled from: NetworkException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c extends a {
    private int a;
    private com.ss.ugc.live.a.a.b_.a b;

    public c(String str, Throwable th, com.ss.ugc.live.a.a.c cVar, int i, com.ss.ugc.live.a.a.b_.a aVar) {
        super(str, th, cVar);
        this.a = i;
        this.b = aVar;
    }

    public int a() {
        return this.a;
    }

    @Override // com.ss.ugc.live.a.a.c_.a, java.lang.Throwable
    public String getMessage() {
        return this.b.toString() + "\n" + super.getMessage();
    }
}
