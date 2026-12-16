package com.bytedance.ies.xelement.video.base.a;

import android.util.Log;

/* compiled from: Logger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static int a = 4;
    private static AbstractC0077b b = a.a();

    public static int a() {
        return a;
    }

    public static void a(String str, String str2) {
        if (str2 != null && b.a(3)) {
            b.a(str, str2);
        }
    }

    /* compiled from: Logger.java */
    /* renamed from: com.bytedance.ies.xelement.video.base.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class AbstractC0077b {
        public void a(String str, String str2) {
        }

        public boolean a(int i) {
            return b.a() <= i;
        }
    }

    /* compiled from: Logger.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class a extends AbstractC0077b {
        private a() {
        }

        static a a() {
            return C0076a.a;
        }

        @Override // com.bytedance.ies.xelement.video.base.a.b.AbstractC0077b
        public void a(String str, String str2) {
            Log.d(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Logger.java */
        /* renamed from: com.bytedance.ies.xelement.video.base.a.b$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class C0076a {
            private static final a a = new a();
        }
    }
}
