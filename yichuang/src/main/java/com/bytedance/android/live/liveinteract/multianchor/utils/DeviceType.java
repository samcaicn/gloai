package com.bytedance.android.live.liveinteract.multianchor.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: SupportUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/utils/DeviceType;", "", "(Ljava/lang/String;I)V", "NORMAL_MOBILE", "PAD", "FOLD_FULL", "liveinteract-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.j.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum DeviceType {
    NORMAL_MOBILE,
    PAD,
    FOLD_FULL;

    public static DeviceType valueOf(String str) {
        return (DeviceType) ZeusTransformUtils.preCheckCast(Enum.valueOf(DeviceType.class, str), DeviceType.class, "com.byted.broadcast.lite");
    }
}
