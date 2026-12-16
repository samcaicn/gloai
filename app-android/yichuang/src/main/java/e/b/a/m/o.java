package e.b.a.m;

import java.util.UUID;

/* compiled from: RequestIdGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o {
    public static e.b.a.m.a<String> a = new a();

    /* compiled from: RequestIdGenerator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a extends e.b.a.m.a<String> {
        @Override // e.b.a.m.a
        public String a(Object[] objArr) {
            return UUID.randomUUID().toString();
        }
    }
}
