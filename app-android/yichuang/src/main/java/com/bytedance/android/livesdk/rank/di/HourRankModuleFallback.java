package com.bytedance.android.livesdk.rank.di;

import com.bytedance.android.livesdk.rank.view.widget.DefaultWidget;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;

/* compiled from: ModuleFallbacks.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0007¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/rank/di/HourRankModuleFallback;", "Lcom/bytedance/android/brick/runtime/FallbackModuleBase;", "()V", "provideDailyRankClass", "Ljava/lang/Class;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
@Module
/* renamed from: com.bytedance.android.livesdk.rank.di.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HourRankModuleFallback extends com.bytedance.android.brick.a.b {
    @Provides
    @Named("hourrank")
    public final Class<? extends LiveRecyclableWidget> a() {
        return DefaultWidget.class;
    }
}
