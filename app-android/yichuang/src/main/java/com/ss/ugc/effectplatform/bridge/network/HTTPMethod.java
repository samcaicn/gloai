package com.ss.ugc.effectplatform.bridge.network;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: INetworkClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/bridge/network/HTTPMethod;", "", "(Ljava/lang/String;I)V", "GET", "POST", "effect_bridge_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum HTTPMethod {
    GET,
    POST;

    public static HTTPMethod valueOf(String str) {
        return (HTTPMethod) ZeusTransformUtils.preCheckCast(Enum.valueOf(HTTPMethod.class, str), HTTPMethod.class, "com.byted.broadcast.lite");
    }
}
