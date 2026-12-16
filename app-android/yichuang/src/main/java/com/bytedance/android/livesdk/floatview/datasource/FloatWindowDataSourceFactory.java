package com.bytedance.android.livesdk.floatview.datasource;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: FloatWindowDataSourceFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/datasource/FloatWindowDataSourceFactory;", "", "()V", "createDataSource", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$FloatWindowDataSource;", "extra", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity$InnerFloatExtra;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FloatWindowDataSourceFactory {
    public static final FloatWindowDataSourceFactory a = new FloatWindowDataSourceFactory();

    private FloatWindowDataSourceFactory() {
    }

    @JvmStatic
    public static final InnerContextEntity.FloatWindowDataSource a(InnerContextEntity.InnerFloatExtra innerFloatExtra) {
        Long enterRoomId;
        long longValue = (innerFloatExtra == null || (enterRoomId = innerFloatExtra.getEnterRoomId()) == null) ? 0L : enterRoomId.longValue();
        if (longValue > 0) {
            return (InnerContextEntity.FloatWindowDataSource) ZeusTransformUtils.preCheckCast(new FetchRoomDataSource(longValue), InnerContextEntity.FloatWindowDataSource.class, "com.byted.broadcast.lite");
        }
        return (InnerContextEntity.FloatWindowDataSource) ZeusTransformUtils.preCheckCast(new CurrentRoomDataSource(), InnerContextEntity.FloatWindowDataSource.class, "com.byted.broadcast.lite");
    }
}
