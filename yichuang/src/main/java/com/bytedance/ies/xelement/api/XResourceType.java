package com.bytedance.ies.xelement.api;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IXResourceLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/ies/xelement/api/XResourceType;", "", "(Ljava/lang/String;I)V", "DISK", "ASSET", "x-element-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.ies.xelement.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public enum XResourceType {
    DISK,
    ASSET;

    public static XResourceType valueOf(String str) {
        return (XResourceType) ZeusTransformUtils.preCheckCast(Enum.valueOf(XResourceType.class, str), XResourceType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
