package com.bytedance.android.livesdk.gift.fastgift.di;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftPlugin;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV2;
import com.bytedance.android.livesdk.gift.platform.business.GiftEnumKey;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.core.providers.ViewFactory;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.StringKey;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FastGiftModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/fastgift/di/FastGiftModule;", "", "()V", "provideFastGiftPluginFactory", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin$IGiftPluginFactory;", "provideFastGiftView", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/ViewFactory;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.livesdk.gift.fastgift.di.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FastGiftModule {

    /* compiled from: FastGiftModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/fastgift/di/FastGiftModule$provideFastGiftView$1", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/ViewFactory;", "provide", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.di.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ViewFactory {
        b() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.providers.ViewFactory
        public View a(Context context, AttributeSet attributeSet) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            return (View) ZeusTransformUtils.preCheckCast(new FastGiftViewV2(context2, attributeSet2, 0, 4, null), View.class, "com.byted.broadcast.lite");
        }
    }

    @Provides
    @IntoMap
    @StringKey("fast_gift")
    public final ViewFactory a() {
        return (ViewFactory) ZeusTransformUtils.preCheckCast(new b(), ViewFactory.class, "com.byted.broadcast.lite");
    }

    /* compiled from: FastGiftModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/fastgift/di/FastGiftModule$provideFastGiftPluginFactory$1", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin$IGiftPluginFactory;", "provide", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.di.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IGiftPlugin.a {
        a() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin.a
        public IGiftPlugin a(com.bytedance.ies.sdk.widgets.a aVar, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(aVar, "dataCenter");
            l.d(context2, "context");
            return (IGiftPlugin) ZeusTransformUtils.preCheckCast(new FastGiftPlugin(aVar, context2), IGiftPlugin.class, "com.byted.broadcast.lite");
        }
    }

    @GiftEnumKey(GiftPluginType.TYPE_FAST_GIFT)
    @Provides
    @IntoMap
    public final IGiftPlugin.a b() {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(new a(), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }
}
