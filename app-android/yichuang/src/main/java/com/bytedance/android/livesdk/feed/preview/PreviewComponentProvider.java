package com.bytedance.android.livesdk.feed.preview;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.feed.IFeedLiveParams;
import com.bytedance.android.livesdk.feed.openui.IPreview;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PreviewComponentProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJX\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/feed/preview/PreviewComponentProvider;", "", "()V", "<set-?>", "Lcom/bytedance/android/livesdk/feed/preview/IPreviewFactory;", "previewFactory", "getPreviewFactory", "()Lcom/bytedance/android/livesdk/feed/preview/IPreviewFactory;", "setPreviewFactory", "(Lcom/bytedance/android/livesdk/feed/preview/IPreviewFactory;)V", "createPreviewView", "Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "context", "Landroid/content/Context;", "providePreviewComponent", "Lcom/bytedance/android/livesdk/feed/preview/IPreviewComponent;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lcom/bytedance/android/livesdk/feed/adapter/BaseFeedAdapter;", "swipeRefreshLayout", "Lcom/bytedance/android/livesdk/feed/ui/BannerSwipeRefreshLayout;", "surfaceContainer", "Landroid/view/View;", "iRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "activity", "Landroid/app/Activity;", "eventType", "", "coverView", "Lcom/bytedance/android/livesdk/feed/ui/IFeedLiveCoverInfoView;", "params", "Lcom/bytedance/android/livesdk/feed/IFeedLiveParams;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.preview.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PreviewComponentProvider {
    public static final PreviewComponentProvider a;
    private static IPreviewFactory b;

    static {
        PreviewComponentProvider previewComponentProvider = new PreviewComponentProvider();
        a = previewComponentProvider;
        com.bytedance.android.livesdk.feed.di.a.a().a(previewComponentProvider);
    }

    private PreviewComponentProvider() {
    }

    @Inject
    public final void a(IPreviewFactory iPreviewFactory) {
        b = (IPreviewFactory) ZeusTransformUtils.wrapperContextForParams(iPreviewFactory, IPreviewFactory.class, "com.byted.broadcast.lite");
    }

    public final IPreviewComponent a(RecyclerView recyclerView, com.bytedance.android.livesdk.feed.adapter.a aVar, BannerSwipeRefreshLayout bannerSwipeRefreshLayout, View view, IRenderView iRenderView, Lifecycle lifecycle, Activity activity, String str, com.bytedance.android.livesdk.feed.ui.d dVar, IFeedLiveParams iFeedLiveParams) {
        IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.ui.d dVar2 = (com.bytedance.android.livesdk.feed.ui.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.livesdk.feed.ui.d.class, "com.byted.broadcast.lite");
        IFeedLiveParams iFeedLiveParams2 = (IFeedLiveParams) ZeusTransformUtils.wrapperContextForParams(iFeedLiveParams, IFeedLiveParams.class, "com.byted.broadcast.lite");
        l.d(recyclerView, "recyclerView");
        l.d(aVar, "adapter");
        l.d(bannerSwipeRefreshLayout, "swipeRefreshLayout");
        l.d(view, "surfaceContainer");
        l.d(iRenderView2, "iRenderView");
        l.d(lifecycle, "lifecycle");
        l.d(activity2, "activity");
        l.d(str, "eventType");
        l.d(dVar2, "coverView");
        l.d(iFeedLiveParams2, "params");
        IPreviewFactory iPreviewFactory = b;
        if (iPreviewFactory != null) {
            return iPreviewFactory.a(recyclerView, aVar, bannerSwipeRefreshLayout, view, iRenderView2, lifecycle, activity2, str, dVar2, iFeedLiveParams2);
        }
        return null;
    }

    public final IPreview a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        IPreviewFactory iPreviewFactory = b;
        if (iPreviewFactory != null) {
            return iPreviewFactory.a(context2);
        }
        return null;
    }
}
