package com.bytedance.android.livesdk.gift.guide.di;

import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdk.gift.platform.core.providers.GuideDialogFactory;
import com.bytedance.android.livesdk.gift.platform.core.providers.GuidePresenterFactory;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GuideModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/guide/di/GuideModule;", "", "()V", "provideGuideDialog", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/GuideDialogFactory;", "provideGuidePresenter", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/GuidePresenterFactory;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.livesdk.gift.guide.di.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GuideModule {

    /* compiled from: GuideModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J^\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¨\u0006\u0014"}, d2 = {"com/bytedance/android/livesdk/gift/guide/di/GuideModule$provideGuideDialog$1", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/GuideDialogFactory;", "provide", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "callback", "Lcom/bytedance/android/live/gift/guide/IGiftGuideCallback;", "giftId", "", "description", "", "type", "source", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.di.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements GuideDialogFactory {
        a() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.providers.GuideDialogFactory
        public Dialog a(Context context, Room room, h hVar, com.bytedance.android.live.gift.b_.b bVar, long j, String str, long j2, String str2, com.bytedance.ies.sdk.widgets.a aVar) {
            return (Dialog) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.gift.guide.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), room, (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.gift.b_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.gift.b_.b.class, "com.byted.broadcast.lite"), j, str, j2, str2, aVar), Dialog.class, "com.byted.broadcast.lite");
        }
    }

    @Provides
    public final GuideDialogFactory a() {
        return (GuideDialogFactory) ZeusTransformUtils.preCheckCast(new a(), GuideDialogFactory.class, "com.byted.broadcast.lite");
    }

    /* compiled from: GuideModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/guide/di/GuideModule$provideGuidePresenter$1", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/GuidePresenterFactory;", "provide", "Lcom/bytedance/android/live/gift/guide/AbsGiftGuidePresenter;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.di.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements GuidePresenterFactory {
        b() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.providers.GuidePresenterFactory
        public com.bytedance.android.live.gift.b_.a a(com.bytedance.ies.sdk.widgets.a aVar) {
            l.d(aVar, "dataCenter");
            return (com.bytedance.android.live.gift.b_.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.gift.guide.b(aVar), com.bytedance.android.live.gift.b_.a.class, "com.byted.broadcast.lite");
        }
    }

    @Provides
    public final GuidePresenterFactory b() {
        return (GuidePresenterFactory) ZeusTransformUtils.preCheckCast(new b(), GuidePresenterFactory.class, "com.byted.broadcast.lite");
    }
}
