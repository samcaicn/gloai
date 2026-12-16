package com.facebook.imagepipeline.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: StagingArea.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class v {
    private static final Class<?> a = v.class;
    private Map<com.facebook.cache.a.d, com.facebook.imagepipeline.g.e> b = new HashMap();

    private v() {
    }

    public static v a() {
        return new v();
    }

    public synchronized void a(com.facebook.cache.a.d dVar, com.facebook.imagepipeline.g.e eVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(dVar2);
        com.facebook.common.internal.h.a(com.facebook.imagepipeline.g.e.e(eVar));
        com.facebook.imagepipeline.g.e.d((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(this.b.put(dVar2, com.facebook.imagepipeline.g.e.a(eVar)), com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        b();
    }

    public boolean a(com.facebook.cache.a.d dVar) {
        com.facebook.imagepipeline.g.e eVar;
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(dVar2);
        synchronized (this) {
            eVar = (com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(this.b.remove(dVar2), com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (eVar == null) {
            return false;
        }
        try {
            return eVar.b();
        } finally {
            eVar.close();
        }
    }

    public synchronized boolean b(com.facebook.cache.a.d dVar, com.facebook.imagepipeline.g.e eVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(dVar2);
        com.facebook.common.internal.h.a(eVar);
        com.facebook.common.internal.h.a(com.facebook.imagepipeline.g.e.e(eVar));
        com.facebook.imagepipeline.g.e eVar2 = (com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(this.b.get(dVar2), com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar2 == null) {
            return false;
        }
        com.facebook.common.g.a<com.facebook.common.f.h> c = eVar2.c();
        com.facebook.common.g.a<com.facebook.common.f.h> c2 = eVar.c();
        if (c != null && c2 != null) {
            try {
                if (c.a() == c2.a()) {
                    this.b.remove(dVar2);
                    com.facebook.common.g.a.c(c2);
                    com.facebook.common.g.a.c(c);
                    com.facebook.imagepipeline.g.e.d(eVar2);
                    b();
                    return true;
                }
            } finally {
                com.facebook.common.g.a.c(c2);
                com.facebook.common.g.a.c(c);
                com.facebook.imagepipeline.g.e.d(eVar2);
            }
        }
        return false;
    }

    public synchronized com.facebook.imagepipeline.g.e b(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(dVar2);
        com.facebook.imagepipeline.g.e eVar = (com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(this.b.get(dVar2), com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar != null) {
            synchronized (eVar) {
                if (!com.facebook.imagepipeline.g.e.e(eVar)) {
                    this.b.remove(dVar2);
                    com.facebook.common.d.a.b(a, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(eVar)), dVar2.a(), Integer.valueOf(System.identityHashCode(dVar2)));
                    return null;
                }
                eVar = com.facebook.imagepipeline.g.e.a(eVar);
            }
        }
        return eVar;
    }

    public synchronized boolean c(com.facebook.cache.a.d dVar) {
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(dVar2);
        if (!this.b.containsKey(dVar2)) {
            return false;
        }
        com.facebook.imagepipeline.g.e eVar = (com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(this.b.get(dVar2), com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (eVar) {
            if (com.facebook.imagepipeline.g.e.e(eVar)) {
                return true;
            }
            this.b.remove(dVar2);
            com.facebook.common.d.a.b(a, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(eVar)), dVar2.a(), Integer.valueOf(System.identityHashCode(dVar2)));
            return false;
        }
    }

    private synchronized void b() {
        com.facebook.common.d.a.a(a, "Count = %d", Integer.valueOf(this.b.size()));
    }
}
