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
import kotlin.Metadata;

/* compiled from: PreviewComponentProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JZ\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH&¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/feed/preview/IPreviewFactory;", "", "createPreviewComponent", "Lcom/bytedance/android/livesdk/feed/preview/IPreviewComponent;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "adapter", "Lcom/bytedance/android/livesdk/feed/adapter/BaseFeedAdapter;", "swipeRefreshLayout", "Lcom/bytedance/android/livesdk/feed/ui/BannerSwipeRefreshLayout;", "surfaceContainer", "Landroid/view/View;", "iRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "activity", "Landroid/app/Activity;", "eventType", "", "coverView", "Lcom/bytedance/android/livesdk/feed/ui/IFeedLiveCoverInfoView;", "params", "Lcom/bytedance/android/livesdk/feed/IFeedLiveParams;", "createPreviewView", "Lcom/bytedance/android/livesdk/feed/openui/IPreview;", "context", "Landroid/content/Context;", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.preview.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IPreviewFactory {
    IPreview a(Context context);

    IPreviewComponent a(RecyclerView recyclerView, com.bytedance.android.livesdk.feed.adapter.a aVar, BannerSwipeRefreshLayout bannerSwipeRefreshLayout, View view, IRenderView iRenderView, Lifecycle lifecycle, Activity activity, String str, com.bytedance.android.livesdk.feed.ui.d dVar, IFeedLiveParams iFeedLiveParams);
}
