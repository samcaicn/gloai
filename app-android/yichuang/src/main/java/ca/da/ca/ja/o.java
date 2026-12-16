package ca.da.ca.ja;

import java.util.UUID;

/* compiled from: RequestIdGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public static ca.da.ca.ja.a<String> f389a = new a();

    /* compiled from: RequestIdGenerator.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a extends ca.da.ca.ja.a<String> {
        @Override // ca.da.ca.ja.a
        public String a(Object[] objArr) {
            return UUID.randomUUID().toString();
        }
    }
}
