package com.bytedance.android.tools.a;

import android.util.LruCache;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.tools.a.f;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FastDataStoreImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements e, f.a {
    static boolean a = true;
    final boolean b;
    private final f c;
    private final LruCache<String, Object> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, int i, boolean z) throws IOException {
        this.b = z;
        this.d = new LruCache<>(i);
        this.c = new h(str, z, this);
    }

    @Override // com.bytedance.android.tools.a.e
    public String a(String str) {
        if (this.b) {
            this.c.b();
        }
        Object obj = this.d.get(str);
        if (obj != null) {
            return (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.bytedance.android.tools.a.a.b a2 = a(str, 8);
        if (a2 == null) {
            return null;
        }
        return a2.i;
    }

    @Override // com.bytedance.android.tools.a.e
    public List<String> b(String str) {
        if (this.b) {
            this.c.b();
        }
        Object obj = this.d.get(str);
        if (obj != null) {
            return (List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.bytedance.android.tools.a.a.b a2 = a(str, 10);
        if (a2 == null) {
            return null;
        }
        return a2.k;
    }

    @Override // com.bytedance.android.tools.a.e
    public void a(String str, String str2) {
        this.c.a(str, str2);
        this.d.put(str, str2);
    }

    @Override // com.bytedance.android.tools.a.e
    public void a(String str, Collection<String> collection) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c.a(str, new ArrayList(collection2));
        this.d.put(str, collection2);
    }

    @Override // com.bytedance.android.tools.a.e
    public void c(String str) {
        this.c.b(str);
        this.d.remove(str);
    }

    @Override // com.bytedance.android.tools.a.f.a
    public void d(String str) {
        this.d.remove(str);
    }

    @Override // com.bytedance.android.tools.a.f.a
    public void a() {
        this.d.evictAll();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.c.a();
    }

    private com.bytedance.android.tools.a.a.b a(String str, int i) {
        com.bytedance.android.tools.a.a.b a2 = this.c.a(str);
        if (a2 == null) {
            return null;
        }
        if (a2.c == i) {
            return a2;
        }
        throw new IllegalStateException("Wrong type with key: " + str + ", expected: " + com.bytedance.android.tools.a.a.b.a(Integer.valueOf(i)) + ", found: " + com.bytedance.android.tools.a.a.b.a(Integer.valueOf(a2.c)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d() {
        this.b = false;
        this.d = new LruCache<>(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
        this.c = new f() { // from class: com.bytedance.android.tools.a.d.1
            @Override // com.bytedance.android.tools.a.f
            public int a(String str, String str2) {
                return 1;
            }

            @Override // com.bytedance.android.tools.a.f
            public int a(String str, List<String> list) {
                return 1;
            }

            @Override // com.bytedance.android.tools.a.f
            public com.bytedance.android.tools.a.a.b a(String str) {
                return null;
            }

            @Override // com.bytedance.android.tools.a.f
            public void a() {
            }

            @Override // com.bytedance.android.tools.a.f
            public void b() {
            }

            @Override // com.bytedance.android.tools.a.f
            public void b(String str) {
            }
        };
    }
}
