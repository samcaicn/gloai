package com.bytedance.android.tools.a;

import android.util.Base64;
import android.util.LruCache;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;

/* compiled from: SuperKV.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private static final a a = new a();
    private static transient boolean b = false;

    public static b a() {
        return new b();
    }

    public static e a(String str) {
        return a(str, false);
    }

    public static e a(String str, boolean z) {
        d();
        return a.a(str, z);
    }

    private static void d() {
        if (!b) {
            throw new IllegalStateException("SuperKV must be initialized before using.");
        }
    }

    /* compiled from: SuperKV.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        private String a;
        private int b;
        private int c;
        private int d;
        private boolean e;
        private a f;

        /* compiled from: SuperKV.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface a {
            void a(int i, String str);

            void a(int i, String str, Throwable th);
        }

        private b() {
            this.b = 64;
            this.c = h.a;
            this.d = h.b;
            this.e = false;
        }

        public b a(String str) {
            this.a = str;
            return this;
        }

        public b a(boolean z) {
            this.e = z;
            return this;
        }

        public b a(a aVar) {
            this.f = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public void a() {
            if (i.b) {
                com.bytedance.android.tools.a.b.a(new IllegalStateException("SuperKV must not be initialized twice!"));
            }
            a aVar = this.f;
            if (aVar != null) {
                com.bytedance.android.tools.a.b.b = aVar;
            }
            if (this.b <= 0) {
                com.bytedance.android.tools.a.b.a(new IllegalArgumentException("Cache capacity must > 128"));
            }
            if (this.c <= 128) {
                com.bytedance.android.tools.a.b.a(new IllegalArgumentException("Initial file size must > 128"));
            }
            File file = new File(this.a);
            if (!file.exists()) {
                file.mkdir();
            }
            i.a.a(this.a, this.b);
            d.a = this.b > 0;
            com.bytedance.android.tools.a.b.a = this.e;
            h.a = this.c;
            h.b = this.d;
            boolean unused = i.b = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SuperKV.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private LruCache<String, d> a;
        private String b;
        private int c;

        private a() {
            this.a = new LruCache<String, d>(8) { // from class: com.bytedance.android.tools.a.i.a.1
                @Override // android.util.LruCache
                public /* synthetic */ void entryRemoved(boolean z, String str, d dVar, d dVar2) {
                    a(z, (String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (d) ZeusTransformUtils.preCheckCast(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (d) ZeusTransformUtils.preCheckCast(dVar2, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public void a(boolean z, String str, d dVar, d dVar2) {
                    dVar.b();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, int i) {
            this.b = str;
            this.c = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public d a(String str, boolean z) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(this.a.get(str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar != null) {
                if (dVar.b == z) {
                    return dVar;
                }
                dVar.b();
            }
            try {
                dVar = new d(this.b + File.separator + new String(Base64.encode(str.getBytes(), 2)), this.c, z);
            } catch (IOException e) {
                com.bytedance.android.tools.a.b.a(new IllegalStateException("Failed to create DataStore: " + str, e));
            }
            if (dVar != null) {
                this.a.put(str, dVar);
                return dVar;
            }
            return new d();
        }
    }
}
