package com.bytedance.lighten.loader;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: FrescoMemoryTrimmableRegistry.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q implements com.facebook.common.f.d {
    private CopyOnWriteArraySet<com.facebook.common.f.c> a;

    /* compiled from: FrescoMemoryTrimmableRegistry.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a {
        private static q a = new q();
    }

    public static q a() {
        return a.a;
    }

    private q() {
        this.a = new CopyOnWriteArraySet<>();
    }

    @Override // com.facebook.common.f.d
    public void a(com.facebook.common.f.c cVar) {
        com.facebook.common.f.c cVar2 = (com.facebook.common.f.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.common.f.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar2 != null) {
            this.a.add(cVar2);
        }
    }

    public void a(com.facebook.common.f.b bVar) {
        Log.d("Lighten:", "trimMemory: trimType=" + bVar + ", memoryTrimmableSet.size=" + this.a.size());
        Iterator<com.facebook.common.f.c> it = this.a.iterator();
        while (it.hasNext()) {
            ((com.facebook.common.f.c) ZeusTransformUtils.preCheckCast(it.next(), com.facebook.common.f.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(bVar);
        }
    }
}
