package com.bytedance.forest.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: constants.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/forest/model/Scene;", "", "(Ljava/lang/String;I)V", "LYNX_TEMPLATE", "LYNX_EXTERNAL_JS", "LYNX_COMPONENT", "LYNX_FONT", "LYNX_I18N", "LYNX_IMAGE", "LYNX_LOTTIE", "LYNX_VIDEO", "LYNX_SVG", "LYNX_CHILD_RESOURCE", "WEB_MAIN_RESOURCE", "WEB_CHILD_RESOURCE", "OTHER", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.b.s, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum Scene {
    LYNX_TEMPLATE,
    LYNX_EXTERNAL_JS,
    LYNX_COMPONENT,
    LYNX_FONT,
    LYNX_I18N,
    LYNX_IMAGE,
    LYNX_LOTTIE,
    LYNX_VIDEO,
    LYNX_SVG,
    LYNX_CHILD_RESOURCE,
    WEB_MAIN_RESOURCE,
    WEB_CHILD_RESOURCE,
    OTHER;

    public static Scene valueOf(String str) {
        return (Scene) ZeusTransformUtils.preCheckCast(Enum.valueOf(Scene.class, str), Scene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
