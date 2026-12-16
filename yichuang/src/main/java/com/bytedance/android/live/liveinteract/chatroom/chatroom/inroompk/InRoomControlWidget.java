package com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkInRoomPresenter;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.InRoomPKAnimationView;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSettingInRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InRoomControlWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002()B\u0005¢\u0006\u0002\u0010\u0003J&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0013J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0016J\u0006\u0010\u001f\u001a\u00020\u0013J\b\u0010 \u001a\u00020\u0013H\u0016J\b\u0010!\u001a\u00020\u0013H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0013H\u0016J\u000e\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0005J\b\u0010'\u001a\u00020\u0013H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPresenter$IView;", "()V", "mInRoomPkListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$InRoomPkListener;", "mLinkChijiWidget", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiWidget;", "mLinkInRoomPkWidget", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPkWidget;", "getMLinkInRoomPkWidget", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPkWidget;", "setMLinkInRoomPkWidget", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPkWidget;)V", "mPresenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkInRoomPresenter;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "chijiMatchReply", "", "channelId", "", "roomId", "replystatus", "", "inviterId", "", "ensureLoadChijiWidget", "ensureLoadInRoomPkWidget", "getLayoutId", "getMInRoomPkListener", "joinChannel", "onCreate", "onDestroy", "pkEndInChijiWarmUpTimeOrIsJoin", "", "reloadChijiBanner", "setMInRoomPkListener", "inRoomPkListener", "unloadInRoomPkWidget", "InRoomPkListener", "SubWidget", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InRoomControlWidget extends LiveWidget implements LinkInRoomPresenter.a {

    /* renamed from: a, reason: collision with root package name */
    private a f4797a;

    /* renamed from: b, reason: collision with root package name */
    private final LinkInRoomPresenter f4798b = new LinkInRoomPresenter();

    /* renamed from: c, reason: collision with root package name */
    private LinkInRoomPkWidget f4799c;
    private LinkChijiWidget d;
    private Room e;

    /* compiled from: InRoomControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0005H&¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$InRoomPkListener;", "", "getCurrentMode", "", "setCurrentMode", "", "currentMode", "showChijiGuide", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void e(int i);

        int k();
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    /* renamed from: a, reason: from getter */
    public final LinkInRoomPkWidget getF4799c() {
        return this.f4799c;
    }

    public void onCreate() {
        RoomLinkInfo linkMicInfo;
        BattleSettingInRoom battleSettingInRoom;
        super.onCreate();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.e = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite") : null;
        this.f4798b.a((LinkInRoomPresenter.a) ZeusTransformUtils.preCheckCast(this, LinkInRoomPresenter.a.class, "com.byted.broadcast.lite"));
        Room room = this.e;
        if (room != null && (linkMicInfo = room.getLinkMicInfo()) != null && (battleSettingInRoom = linkMicInfo.battleSetting) != null && ((int) battleSettingInRoom.matchType) == 2) {
            this.f4798b.a(linkMicInfo.channelId);
        }
        b();
    }

    public final void b() {
        enableSubWidgetManager();
        InRoomPKAnimationView inRoomPKAnimationView = (InRoomPKAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_animation, "id", "iv_pk_animation")), InRoomPKAnimationView.class, "com.byted.broadcast.lite");
        if (inRoomPKAnimationView != null) {
            inRoomPKAnimationView.setVisibility(0);
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        LinkChijiWidget linkChijiWidget = new LinkChijiWidget(this.contentView, this.containerView);
        this.d = linkChijiWidget;
        if (linkChijiWidget == null) {
            l.c("mLinkChijiWidget");
        }
        linkChijiWidget.a(this.f4797a);
        LinkChijiWidget linkChijiWidget2 = this.d;
        if (linkChijiWidget2 == null) {
            l.c("mLinkChijiWidget");
        }
        linkChijiWidget2.a((Widget) ZeusTransformUtils.preCheckCast(this, Widget.class, "com.byted.broadcast.lite"));
        h hVar = this.subWidgetManager;
        LinkChijiWidget linkChijiWidget3 = this.d;
        if (linkChijiWidget3 == null) {
            l.c("mLinkChijiWidget");
        }
        hVar.a((Widget) ZeusTransformUtils.preCheckCast(linkChijiWidget3, Widget.class, "com.byted.broadcast.lite"));
    }

    public void c() {
        InRoomPKAnimationView inRoomPKAnimationView;
        if (this.f4799c == null) {
            enableSubWidgetManager();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            Integer num = aVar != null ? (Integer) ZeusTransformUtils.preCheckCast(aVar.b("data_pk_chiji_stage", 0), Integer.class, "com.byted.broadcast.lite") : null;
            if (num != null && num.intValue() == 3 && (inRoomPKAnimationView = (InRoomPKAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_animation, "id", "iv_pk_animation")), InRoomPKAnimationView.class, "com.byted.broadcast.lite")) != null) {
                inRoomPKAnimationView.setVisibility(0);
            }
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            this.f4799c = new LinkInRoomPkWidget(this.contentView, this.containerView);
            this.subWidgetManager.a((Widget) ZeusTransformUtils.preCheckCast(this.f4799c, Widget.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkInRoomPresenter.a
    public void d() {
        InRoomPKAnimationView inRoomPKAnimationView = (InRoomPKAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_pk_animation, "id", "iv_pk_animation")), InRoomPKAnimationView.class, "com.byted.broadcast.lite");
        if (inRoomPKAnimationView != null) {
            inRoomPKAnimationView.setVisibility(8);
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.web_view_container, "id", "web_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        if (this.f4799c != null) {
            this.subWidgetManager.b((Widget) ZeusTransformUtils.preCheckCast(this.f4799c, Widget.class, "com.byted.broadcast.lite"));
            this.f4799c = (LinkInRoomPkWidget) ZeusTransformUtils.preCheckCast((Object) null, LinkInRoomPkWidget.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkInRoomPresenter.a
    public boolean e() {
        LinkChijiWidget linkChijiWidget = this.d;
        if (linkChijiWidget == null) {
            l.c("mLinkChijiWidget");
        }
        if (!linkChijiWidget.c()) {
            LinkChijiWidget linkChijiWidget2 = this.d;
            if (linkChijiWidget2 == null) {
                l.c("mLinkChijiWidget");
            }
            if (!linkChijiWidget2.d()) {
                return false;
            }
        }
        return true;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_link_inroompk, "layout", "ttlive_widget_link_inroompk");
    }

    /* compiled from: InRoomControlWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$SubWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "contentView", "Landroid/view/View;", "containerView", "Landroid/view/ViewGroup;", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "mDataHolder", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "getMDataHolder", "()Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;", "setMDataHolder", "(Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder;)V", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "onCreate", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class SubWidget extends LiveWidget {

        /* renamed from: a, reason: collision with root package name */
        private com.bytedance.android.live.linkpk.c f4800a;

        /* renamed from: b, reason: collision with root package name */
        private Room f4801b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f4802c;

        public SubWidget(View view, ViewGroup viewGroup) {
            this.contentView = view;
            this.containerView = viewGroup;
        }

        public void onCreate() {
            DataCenterCommonFields a2;
            DataCenterCommonFields a3;
            super.onCreate();
            this.f4800a = com.bytedance.android.live.linkpk.c.h();
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            this.f4801b = (aVar == null || (a3 = com.bytedance.android.live.core.utils.l.a(aVar)) == null) ? null : a3.getRoom();
            com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
            this.f4802c = (aVar2 == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar2)) == null) ? false : a2.getIsAnchor();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkInRoomPresenter.a
    public void f() {
        LinkChijiWidget linkChijiWidget = this.d;
        if (linkChijiWidget == null) {
            l.c("mLinkChijiWidget");
        }
        linkChijiWidget.e();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkInRoomPresenter.a
    /* renamed from: g, reason: from getter */
    public a getF4797a() {
        return this.f4797a;
    }

    public void onDestroy() {
        this.f4798b.detachView();
        super.onDestroy();
    }
}
