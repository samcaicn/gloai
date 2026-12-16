package com.bytedance.android.live.media.impl;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.media.api.IMediaService;
import com.bytedance.android.live.media.impl.landscape.LandscapeMediaView;
import com.bytedance.android.live.media.impl.portrait.PortraitMediaView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MediaService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J\u0018\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\bH\u0016¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/media/impl/MediaService;", "Lcom/bytedance/android/live/media/api/IMediaService;", "()V", "createView", "Landroid/view/View;", "context", "Landroid/content/Context;", "isPortrait", "", "hideMediaIntroduction", "", "view", "initMediaView", "manager", "Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "prepareReplayWidget", "setInteractionVisibility", "container", "visible", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MediaService implements IMediaService {
    public MediaService() {
        e.a((Class<IService>) IMediaService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public View createView(Context context, boolean isPortrait) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        if (isPortrait) {
            return (View) ZeusTransformUtils.preCheckCast(new PortraitMediaView(context2, null, 0, 6, null), View.class, "com.byted.broadcast.lite");
        }
        return (View) ZeusTransformUtils.preCheckCast(new LandscapeMediaView(context2, null, 0, 6, null), View.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void initMediaView(View view, g gVar) {
        l.d(view, "view");
        l.d(gVar, "manager");
        if (!ZeusTransformUtils.instanceOf(view, AbsMediaView.class)) {
            view = null;
        }
        AbsMediaView absMediaView = (AbsMediaView) ZeusTransformUtils.preCheckCast(view, AbsMediaView.class, "com.byted.broadcast.lite");
        if (absMediaView != null) {
            absMediaView.a(gVar);
        }
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void prepareReplayWidget(View view, boolean isPortrait) {
        if (!ZeusTransformUtils.instanceOf(view, AbsMediaView.class)) {
            view = null;
        }
        AbsMediaView absMediaView = (AbsMediaView) ZeusTransformUtils.preCheckCast(view, AbsMediaView.class, "com.byted.broadcast.lite");
        if (absMediaView != null) {
            absMediaView.a(isPortrait);
        }
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void hideMediaIntroduction(View view) {
        l.d(view, "view");
        if (!ZeusTransformUtils.instanceOf(view, PortraitMediaView.class)) {
            view = null;
        }
        PortraitMediaView portraitMediaView = (PortraitMediaView) ZeusTransformUtils.preCheckCast(view, PortraitMediaView.class, "com.byted.broadcast.lite");
        if (portraitMediaView != null) {
            portraitMediaView.d();
        }
    }

    @Override // com.bytedance.android.live.media.api.IMediaService
    public void setInteractionVisibility(View container, boolean visible) {
        l.d(container, "container");
        if (!ZeusTransformUtils.instanceOf(container, LandscapeMediaView.class)) {
            container = null;
        }
        LandscapeMediaView landscapeMediaView = (LandscapeMediaView) ZeusTransformUtils.preCheckCast(container, LandscapeMediaView.class, "com.byted.broadcast.lite");
        if (landscapeMediaView != null) {
            landscapeMediaView.setInteractionVisibility(visible);
        }
    }
}
