package com.bytedance.android.livesdk.gift.guide.di;

import android.content.Context;
import com.bytedance.android.livesdk.gift.guide.view.CommentGiftGuideView;
import com.bytedance.android.livesdk.gift.platform.core.providers.CommentGiftGuideViewFactory;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommentModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/guide/di/CommentModule;", "", "()V", "providerCommentGuideView", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/CommentGiftGuideViewFactory;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.livesdk.gift.guide.di.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentModule {

    /* compiled from: CommentModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/guide/di/CommentModule$providerCommentGuideView$1", "Lcom/bytedance/android/livesdk/gift/platform/core/providers/CommentGiftGuideViewFactory;", "provide", "Lcom/bytedance/android/live/gift/BaseCommentGiftGuideView;", "context", "Landroid/content/Context;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.di.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements CommentGiftGuideViewFactory {
        a() {
        }

        @Override // com.bytedance.android.livesdk.gift.platform.core.providers.CommentGiftGuideViewFactory
        public com.bytedance.android.live.gift.BaseCommentGiftGuideView a(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            return (com.bytedance.android.live.gift.BaseCommentGiftGuideView) ZeusTransformUtils.preCheckCast(new CommentGiftGuideView(context2, null, 0, 6, null), com.bytedance.android.live.gift.BaseCommentGiftGuideView.class, "com.byted.broadcast.lite");
        }
    }

    @Provides
    public final CommentGiftGuideViewFactory a() {
        return (CommentGiftGuideViewFactory) ZeusTransformUtils.preCheckCast(new a(), CommentGiftGuideViewFactory.class, "com.byted.broadcast.lite");
    }
}
