package com.bytedance.android.livesdk.gift.doodle.di;

import android.content.Context;
import com.bytedance.android.livesdk.gift.doodle.d_;
import com.bytedance.android.livesdk.gift.doodle.interceptor.DoodleGiftMessageInterceptor;
import com.bytedance.android.livesdk.gift.platform.business.GiftEnumKey;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin;
import com.bytedance.android.livesdk.message.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.ClassKey;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DoodleGiftModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/doodle/di/DoodleGiftModule;", "", "()V", "provideDoodleGiftFactory", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin$IGiftPluginFactory;", "provideDoodleGiftMessageInterceptor", "Lcom/bytedance/android/livesdk/message/IGiftInterceptor;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.livesdk.gift.doodle.di.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DoodleGiftModule {

    /* compiled from: DoodleGiftModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/gift/doodle/di/DoodleGiftModule$provideDoodleGiftFactory$1", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin$IGiftPluginFactory;", "provide", "Lcom/bytedance/android/livesdk/gift/platform/business/IGiftPlugin;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "context", "Landroid/content/Context;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.doodle.di.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IGiftPlugin.a {
        a() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.IGiftPlugin.a
        public IGiftPlugin a(com.bytedance.ies.sdk.widgets.a aVar, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(aVar, "dataCenter");
            l.d(context2, "context");
            return (IGiftPlugin) ZeusTransformUtils.preCheckCast(new d(aVar, context2), IGiftPlugin.class, "com.byted.broadcast.lite");
        }
    }

    @GiftEnumKey(GiftPluginType.TYPE_GIFT_DOODLE)
    @Provides
    @IntoMap
    public final IGiftPlugin.a a() {
        return (IGiftPlugin.a) ZeusTransformUtils.preCheckCast(new a(), IGiftPlugin.a.class, "com.byted.broadcast.lite");
    }

    @Provides
    @ClassKey(af.class)
    @IntoMap
    public final c b() {
        return (c) ZeusTransformUtils.preCheckCast(new DoodleGiftMessageInterceptor(), c.class, "com.byted.broadcast.lite");
    }
}
