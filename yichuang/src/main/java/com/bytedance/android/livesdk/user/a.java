package com.bytedance.android.livesdk.user;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsParams.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public String a;
    String b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(AbstractC0011a abstractC0011a) {
        this.a = abstractC0011a.a;
        this.b = abstractC0011a.b;
    }

    /* compiled from: AbsParams.java */
    /* renamed from: com.bytedance.android.livesdk.user.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class AbstractC0011a<T extends AbstractC0011a<T>> {
        String a;
        String b;

        abstract T a();

        public T a(String str) {
            this.a = str;
            return a();
        }

        public T b(String str) {
            this.b = str;
            return a();
        }
    }
}
