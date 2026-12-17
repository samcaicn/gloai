package com.bytedance.android.live.media.impl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.d;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.util.c;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AbsMediaView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0007H'J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0011H&J\u0016\u0010\u0016\u001a\u00020\u00112\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0004R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/media/impl/AbsMediaView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "getWidgetManager", "()Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;", "setWidgetManager", "(Lcom/bytedance/ies/sdk/widgets/RecyclableWidgetManager;)V", "getLayoutId", "initView", "", "prepareReplayWidget", "isPortrait", "", "prepareWidget", "runWithRoomEntered", "consumer", "Lcom/bytedance/android/live/core/utils/functional/Consumer;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.media.impl.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsMediaView extends ConstraintLayout {
    private g a;

    public abstract void a();

    public abstract int getLayoutId();

    /* compiled from: AbsMediaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/live/datacontext/util/Optional;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.media.impl.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<com.bytedance.live.datacontext.a.b<? extends Room>> {
        final /* synthetic */ com.bytedance.android.live.core.utils.a.a a;

        a(com.bytedance.android.live.core.utils.a.a aVar) {
            this.a = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.live.datacontext.a.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.live.datacontext.a.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.live.datacontext.a.b<? extends Room> bVar) {
            com.bytedance.android.live.core.utils.a.a aVar = this.a;
            l.b(bVar, "it");
            aVar.accept(c.a(bVar));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbsMediaView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.media.impl.AbsMediaView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getWidgetManager, reason: from getter */
    public final g getA() {
        return this.a;
    }

    public final void setWidgetManager(g gVar) {
        this.a = gVar;
    }

    public final void a(g gVar) {
        this.a = gVar;
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), getLayoutId(), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        a();
    }

    public final void a(boolean z) {
        com.bytedance.ies.sdk.widgets.a aVar;
        Room room;
        IMediaReplayService iMediaReplayService;
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.video_controller_layout, "id", "video_controller_layout"));
        l.b(findViewById, "findViewById<View>(R.id.video_controller_layout)");
        findViewById.setVisibility(8);
        g gVar = this.a;
        if (gVar == null || (aVar = gVar.j) == null || (room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite")) == null || (iMediaReplayService = (IMediaReplayService) ZeusTransformUtils.preCheckCast(e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        if (iMediaReplayService.isReplaySync(room.getId()) || iMediaReplayService.shouldStartReplay(room)) {
            View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.video_controller_layout, "id", "video_controller_layout"));
            l.b(findViewById2, "findViewById<View>(R.id.video_controller_layout)");
            findViewById2.setVisibility(0);
            g gVar2 = this.a;
            if (gVar2 != null) {
                gVar2.a(ZeusTransformUtils.mapRes(R.id.video_controller_layout, "id", "video_controller_layout"), (Widget) ZeusTransformUtils.preCheckCast(((IMediaReplayService) ZeusTransformUtils.preCheckCast(e.a(IMediaReplayService.class), IMediaReplayService.class, "com.byted.broadcast.lite")).getVideoControlWidget(z), Widget.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final void a(com.bytedance.android.live.core.utils.a.a<Room> aVar) {
        com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "consumer");
        RoomContext.a aVar3 = RoomContext.b;
        g gVar = this.a;
        RoomContext a2 = RoomContext.a.a(aVar3, gVar != null ? gVar.j : null, 0L, 2, null);
        if (a2 != null) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(a2.t().a(), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                aVar2.accept(room);
            } else {
                ((y) ZeusTransformUtils.preCheckCast(a2.t().b().as((ObservableConverter) ZeusTransformUtils.preCheckCast(d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(aVar2), Consumer.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
