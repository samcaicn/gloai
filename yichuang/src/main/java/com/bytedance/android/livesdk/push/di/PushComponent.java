package com.bytedance.android.livesdk.push.di;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.livesdk.push.LivePushImpl;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;

/* compiled from: PushComponent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/push/di/PushComponent;", "", "()V", "providePushService", "Lcom/bytedance/android/live/base/api/push/ILivePushWrapper;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.livesdk.push.di.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PushComponent {
    @Provides
    @Singleton
    public final ILivePushWrapper a() {
        return (ILivePushWrapper) ZeusTransformUtils.preCheckCast(new LivePushImpl(), ILivePushWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
