package com.bytedance.android.live.saas.middleware.di;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: FuncType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/di/FuncType;", "", "(Ljava/lang/String;I)V", "TYPE_INHOUSE", "TYPE_TOB", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum FuncType {
    TYPE_INHOUSE,
    TYPE_TOB;

    public static FuncType valueOf(String str) {
        return (FuncType) ZeusTransformUtils.preCheckCast(Enum.valueOf(FuncType.class, str), FuncType.class, "com.byted.broadcast.lite");
    }
}
