package com.bytedance.android.live.media.impl.landscape;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.media.impl.AbsMediaView;
import com.bytedance.android.live.media.impl.widget.count.MediaCountWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LandscapeMediaView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fJ\u001a\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/media/impl/landscape/LandscapeMediaView;", "Lcom/bytedance/android/live/media/impl/AbsMediaView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mediaCountWidget", "Lcom/bytedance/android/live/media/impl/widget/count/MediaCountWidget;", "showOnlineCount", "", "getLayoutId", "prepareWidget", "", "setInteractionVisibility", "visible", "translateY", "view", "Landroid/view/View;", "y", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.media.impl.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LandscapeMediaView extends AbsMediaView {
    private MediaCountWidget a;
    private boolean b;

    /* compiled from: LandscapeMediaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.media.impl.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements com.bytedance.android.live.core.utils.a.a<Room> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
        }

        public final void a(Room room) {
            boolean z = LandscapeMediaView.this.b;
            l.b(room, "it");
            if (z != (!room.isHideOnlineCount())) {
                LandscapeMediaView.this.b = room.isHideOnlineCount();
                if (room.isHideOnlineCount()) {
                    g widgetManager = LandscapeMediaView.this.getA();
                    if (widgetManager != null) {
                        widgetManager.b((Widget) ZeusTransformUtils.preCheckCast(LandscapeMediaView.this.a, Widget.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
                g widgetManager2 = LandscapeMediaView.this.getA();
                if (widgetManager2 != null) {
                }
            }
        }
    }

    public /* synthetic */ LandscapeMediaView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LandscapeMediaView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            r3 = 1
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.media.impl.landscape.LandscapeMediaView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // com.bytedance.android.live.media.impl.AbsMediaView
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_landscape_media_view, "layout", "ttlive_landscape_media_view");
    }

    @Override // com.bytedance.android.live.media.impl.AbsMediaView
    public void a() {
        com.bytedance.ies.sdk.widgets.a aVar;
        g widgetManager = getA();
        Room room = (widgetManager == null || (aVar = widgetManager.j) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        boolean z = (room == null || room.isHideOnlineCount()) ? false : true;
        this.b = z;
        if (z) {
            g widgetManager2 = getA();
            this.a = widgetManager2 != null ? (MediaCountWidget) ZeusTransformUtils.preCheckCast(widgetManager2.a(ZeusTransformUtils.mapRes(R.id.media_count_online_container, "id", "media_count_online_container"), MediaCountWidget.class), MediaCountWidget.class, "com.byted.broadcast.lite") : null;
        }
        g widgetManager3 = getA();
        if (widgetManager3 != null) {
        }
        g widgetManager4 = getA();
        if (widgetManager4 != null) {
        }
        a(false);
        a((com.bytedance.android.live.core.utils.a.a<Room>) ZeusTransformUtils.preCheckCast(new a(), com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite"));
    }

    public final void setInteractionVisibility(boolean visible) {
        a(findViewById(ZeusTransformUtils.mapRes(R.id.media_count_online_container, "id", "media_count_online_container")), visible ? 0 : ay.b(-120));
        a(findViewById(ZeusTransformUtils.mapRes(R.id.media_anchor_container, "id", "media_anchor_container")), visible ? 0 : ay.b(-92));
        a(findViewById(ZeusTransformUtils.mapRes(R.id.media_title_container, "id", "media_title_container")), visible ? 0 : ay.b(-92));
        a(findViewById(ZeusTransformUtils.mapRes(R.id.video_controller_layout, "id", "video_controller_layout")), visible ? 0 : ay.b(46));
        IMediaReplayService iMediaReplayService = (IMediaReplayService) ZeusTransformUtils.preCheckCast(e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite");
        if (iMediaReplayService != null) {
            iMediaReplayService.setInteractionVisibility((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), visible);
        }
    }

    private final void a(View view, int i) {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator translationY;
        if (view == null || (animate = view.animate()) == null || (duration = animate.setDuration(200L)) == null || (translationY = duration.translationY(i)) == null) {
            return;
        }
        translationY.start();
    }
}
