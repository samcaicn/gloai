package com.bytedance.android.live.lynx.di;

import com.bytedance.android.live.lynx.components.LiveLynxComponent;
import com.bytedance.android.live.lynx.components.LiveLynxFragment;
import com.bytedance.android.live.lynx.data.LynxComponentDataHolder;
import com.bytedance.android.live.lynx.open.OpenLynxComponent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import dagger.Subcomponent;
import kotlin.Metadata;

/* compiled from: LynxSubComponent.kt */
@Subcomponent
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/lynx/di/LynxSubComponent;", "", "inject", "", "component", "Lcom/bytedance/android/live/lynx/components/LiveLynxComponent;", "fragment", "Lcom/bytedance/android/live/lynx/components/LiveLynxFragment;", "dataHolder", "Lcom/bytedance/android/live/lynx/data/LynxComponentDataHolder;", "Lcom/bytedance/android/live/lynx/open/OpenLynxComponent;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.di.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LynxSubComponent {
    void a(LynxComponentDataHolder lynxComponentDataHolder);

    void a(LiveLynxComponent liveLynxComponent);

    void a(LiveLynxFragment liveLynxFragment);

    void a(OpenLynxComponent openLynxComponent);
}
