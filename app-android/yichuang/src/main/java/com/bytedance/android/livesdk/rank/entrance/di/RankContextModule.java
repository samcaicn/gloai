package com.bytedance.android.livesdk.rank.entrance.di;

import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.rank.IRankContext;
import com.bytedance.android.livesdk.rank.entrance.RankContext;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RankContextModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/di/RankContextModule;", "", "()V", "provideRankContext", "Lcom/bytedance/android/livesdk/rank/IRankContext;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.livesdk.rank.entrance.di.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankContextModule {
    @Provides
    public final IRankContext a(i iVar) {
        l.d(iVar, "roomContext");
        return (IRankContext) ZeusTransformUtils.preCheckCast(new RankContext(iVar), IRankContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
