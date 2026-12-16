package com.bytedance.sdk.bridge;

import kotlin.Metadata;

/* compiled from: IBridgeAuthenticator.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/sdk/bridge/IBridgeAuthenticator;", "T", "", "auth", "", "t", "bridgeMethodInfo", "Lcom/bytedance/sdk/bridge/BridgeMethodInfo;", "(Ljava/lang/Object;Lcom/bytedance/sdk/bridge/BridgeMethodInfo;)Z", "bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IBridgeAuthenticator<T> {
    boolean auth(T t, f fVar);
}
