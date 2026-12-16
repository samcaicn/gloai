package com.bytedance.android.live.pushstream.di;

import com.bytedance.android.live.pushstream.IStreamToBService;
import com.bytedance.android.live.pushstream.PushStream2BService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;

/* compiled from: ToBPushStreamModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/pushstream/di/ToBPushStreamModule;", "", "()V", "provideToBPushStreamService", "Lcom/bytedance/android/live/pushstream/IStreamToBService;", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.live.pushstream.di.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToBPushStreamModule {
    @Provides
    @Singleton
    public final IStreamToBService a() {
        return (IStreamToBService) ZeusTransformUtils.preCheckCast(new PushStream2BService(), IStreamToBService.class, "com.byted.broadcast.lite");
    }
}
