package com.bytedance.android.livesdk.rank.entrance.di;

import com.bytedance.android.livesdk.rank.entrance.widget.RankEntranceWidget;
import com.bytedance.android.livesdk.rank.entrance.widget.VerticalRankEntranceWidget;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;

/* compiled from: RankEntranceModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0007J\u0010\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/di/RankEntranceModule;", "", "()V", "provideRankEntranceClass", "Ljava/lang/Class;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "provideVerRankEntranceClass", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.livesdk.rank.entrance.di.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankEntranceModule {
    @Provides
    @Named("rank_entrance")
    public final Class<? extends LiveRecyclableWidget> a() {
        return RankEntranceWidget.class;
    }

    @Provides
    @Named("vertical_rank_entrance")
    public final Class<? extends LiveRecyclableWidget> b() {
        return VerticalRankEntranceWidget.class;
    }
}
