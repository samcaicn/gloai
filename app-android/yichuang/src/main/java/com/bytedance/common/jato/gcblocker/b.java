package com.bytedance.common.jato.gcblocker;

import android.os.Build;
import android.util.Log;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.d;
import java.io.File;

/* compiled from: GcBlockerManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static volatile com.bytedance.common.jato.gcblocker.a a;

    public static com.bytedance.common.jato.gcblocker.a a() {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    if (!b()) {
                        a = new a();
                    } else if (!d.a()) {
                        a = new a();
                    } else if (Jato.getConfig().b && !com.bytedance.common.jato.b.b.c() && Build.VERSION.SDK_INT == 19) {
                        a = new DvmGcBlocker();
                    } else if (Jato.getConfig().c && Build.VERSION.SDK_INT >= 24) {
                        a = new GcBlocker();
                    } else {
                        a = new a();
                    }
                }
            }
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GcBlockerManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends com.bytedance.common.jato.gcblocker.a {
        @Override // com.bytedance.common.jato.gcblocker.a
        public void a(long j) {
        }

        @Override // com.bytedance.common.jato.gcblocker.a
        public void a(String str) {
        }

        @Override // com.bytedance.common.jato.gcblocker.a
        public void b(String str) {
        }

        private a() {
        }
    }

    private static boolean b() {
        if (!new File("/data/local/tmp/disable-gcblocker").exists()) {
            return (com.bytedance.common.jato.b.b.b() || com.bytedance.common.jato.b.b.a() || Jato.getConfig() == null) ? false : true;
        }
        Log.d("GcBlocker", "gcblock disabled");
        return false;
    }
}
