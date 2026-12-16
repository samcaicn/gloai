package com.lynx.tasm.behavior.shadow.text;

import android.util.LruCache;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.text.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextRendererCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class w {
    private LruCache<x, v> a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextRendererCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private static w a = new w();
    }

    public static w a() {
        return a.a;
    }

    private w() {
        this.a = new LruCache<>(500);
    }

    public v a(com.lynx.tasm.behavior.j jVar, x xVar) throws v.b {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        v vVar = (v) ZeusTransformUtils.preCheckCast(this.a.get(xVar), v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(jVar2, xVar);
        if (vVar2.d()) {
            this.a.put(xVar, vVar2);
        }
        u.a().a(vVar2.a());
        return vVar2;
    }
}
