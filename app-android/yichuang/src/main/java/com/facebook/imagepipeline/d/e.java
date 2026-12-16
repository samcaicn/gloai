package com.facebook.imagepipeline.d;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.producers.aj;
import com.facebook.imagepipeline.producers.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ProducerToDataSourceAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e<T> extends a<T> {
    public static <T> com.facebook.b.c<T> a(aj<T> ajVar, at atVar, com.facebook.imagepipeline.h.c cVar) {
        return new e((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), atVar, (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private e(aj<T> ajVar, at atVar, com.facebook.imagepipeline.h.c cVar) {
        super((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), atVar, (com.facebook.imagepipeline.h.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.h.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
