package com.ss.ugc.live.a.a.c_;

/* compiled from: Md5InvalidException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends a {
    private String a;

    public b(String str, com.ss.ugc.live.a.a.c cVar, String str2) {
        super(str, cVar);
        this.a = str2;
    }

    public b(String str, Throwable th, com.ss.ugc.live.a.a.c cVar, String str2) {
        super(str, th, cVar);
        this.a = str2;
    }

    @Override // com.ss.ugc.live.a.a.c_.a, java.lang.Throwable
    public String getMessage() {
        return "md5:" + this.a + "\n" + super.getMessage();
    }
}
