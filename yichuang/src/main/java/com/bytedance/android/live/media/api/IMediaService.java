package com.bytedance.android.live.media.api;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.g;
import kotlin.Metadata;

/* compiled from: IMediaService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u001a\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0007H&¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/media/api/IMediaService;", "Lcom/bytedance/android/live/base/IService;", "createView", "Landroid/view/View;", "context", "Landroid/content/Context;", "isPortrait", "", "hideMediaIntroduction", "", "view", "initMediaView", "manager", "Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "prepareReplayWidget", "setInteractionVisibility", "container", "visible", "livemedia-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IMediaService extends IService {
    View createView(Context context, boolean isPortrait);

    void hideMediaIntroduction(View view);

    void initMediaView(View view, g gVar);

    void prepareReplayWidget(View view, boolean isPortrait);

    void setInteractionVisibility(View container, boolean visible);
}
