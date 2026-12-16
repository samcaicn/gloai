package com.bytedance.android.livesdk.feed.di;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livehostapi.business.depend.feed.IDrawerFeedAction;
import com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ModuleFallbacks.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/feed/di/DrawerCategoryModuleFallback;", "", "()V", "provideDrawerCategoryService", "Lcom/bytedance/android/livesdk/feed/drawer/IDrawerCategoryService;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@Module
/* renamed from: com.bytedance.android.livesdk.feed.di.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawerCategoryModuleFallback {

    /* compiled from: ModuleFallbacks.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/feed/di/DrawerCategoryModuleFallback$provideDrawerCategoryService$1", "Lcom/bytedance/android/livesdk/feed/drawer/IDrawerCategoryService;", "provideFragment", "Landroidx/fragment/app/Fragment;", "action", "Lcom/bytedance/android/livehostapi/business/depend/feed/IDrawerFeedAction;", "supportMultiTab", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.di.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IDrawerCategoryService {
        @Override // com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService
        public boolean a() {
            return false;
        }

        a() {
        }

        @Override // com.bytedance.android.livesdk.feed.drawer.IDrawerCategoryService
        public Fragment a(IDrawerFeedAction iDrawerFeedAction) {
            IDrawerFeedAction iDrawerFeedAction2 = (IDrawerFeedAction) ZeusTransformUtils.wrapperContextForParams(iDrawerFeedAction, IDrawerFeedAction.class, "com.byted.broadcast.lite");
            l.d(iDrawerFeedAction2, "action");
            com.bytedance.android.livesdk.feed.f.b a = com.bytedance.android.livesdk.feed.drawerfeed.e.a(iDrawerFeedAction2);
            l.b(a, "DrawerFeedLiveFragment.newInst(action)");
            return (Fragment) ZeusTransformUtils.preCheckCast(a, Fragment.class, "com.byted.broadcast.lite");
        }
    }

    @Provides
    public final IDrawerCategoryService a() {
        return (IDrawerCategoryService) ZeusTransformUtils.preCheckCast(new a(), IDrawerCategoryService.class, "com.byted.broadcast.lite");
    }
}
