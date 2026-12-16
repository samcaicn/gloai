package com.bytedance.android.annie.bridge.method;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: OpenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/OpenActionStatus;", "", "(Ljava/lang/String;I)V", "BEFORE_OPEN", "AFTER_OPEN", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.q, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public enum OpenActionStatus {
    BEFORE_OPEN,
    AFTER_OPEN;

    public static OpenActionStatus valueOf(String str) {
        return (OpenActionStatus) ZeusTransformUtils.preCheckCast(Enum.valueOf(OpenActionStatus.class, str), OpenActionStatus.class, "com.byted.broadcast.lite");
    }
}
