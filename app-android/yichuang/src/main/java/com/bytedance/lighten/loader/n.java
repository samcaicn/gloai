package com.bytedance.lighten.loader;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.producers.ak;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FrescoContextAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class n implements com.bytedance.lighten.a.c.h {
    private ak a;

    public n(ak akVar) {
        this.a = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
