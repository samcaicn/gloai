package com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk;

import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LinkChijiWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002:\u0001/B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J&\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u0017H\u0016J\n\u0010 \u001a\u0004\u0018\u00010\tH\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\b\u0010%\u001a\u00020\u0017H\u0016J\b\u0010&\u001a\u00020\u0017H\u0016J\u0006\u0010'\u001a\u00020\u0017J\u000e\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u000fJ\u0018\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u0017H\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiWidget;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$SubWidget;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiPresenter$IView;", "contentView", "Landroid/view/View;", "containerView", "Landroid/view/ViewGroup;", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "mInRoomControlPkListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$InRoomPkListener;", "getMInRoomControlPkListener", "()Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$InRoomPkListener;", "setMInRoomControlPkListener", "(Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/InRoomControlWidget$InRoomPkListener;)V", "mParentWidget", "Lcom/bytedance/ies/sdk/widgets/Widget;", "getMParentWidget", "()Lcom/bytedance/ies/sdk/widgets/Widget;", "setMParentWidget", "(Lcom/bytedance/ies/sdk/widgets/Widget;)V", "mPresenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiPresenter;", "chijiMatchReply", "", "channelId", "", "roomId", "replystatus", "", "inviterId", "", "ensureLoadInRoomPkWidget", "getInRoomPkListener", "getLayoutId", "inRoomPkEndInJoinChiji", "", "inRoomPkEndInWarmUpTime", "onCreate", "onDestroy", "reloadChijiBanner", "setParentWidget", "widget", "startChijiPKMatch", "reloadBanner", "chijiPkMatchListener", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiWidget$ChijiPkMatchListener;", "unloadInRoomPkWidget", "ChijiPkMatchListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkChijiWidget extends InRoomControlWidget.SubWidget implements LinkChijiPresenter.a {

    /* renamed from: a, reason: collision with root package name */
    private Widget f4803a;

    /* renamed from: b, reason: collision with root package name */
    private InRoomControlWidget.a f4804b;

    /* renamed from: c, reason: collision with root package name */
    private final LinkChijiPresenter f4805c;

    /* compiled from: LinkChijiWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/inroompk/LinkChijiWidget$ChijiPkMatchListener;", "", "onFailed", "", "onSucceess", "autoMatchModel", "Lcom/bytedance/android/live/liveinteract/api/data/LinkAutoMatchModel;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();

        void a(LinkAutoMatchModel linkAutoMatchModel);
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    public LinkChijiWidget(View view, ViewGroup viewGroup) {
        super(view, viewGroup);
        this.f4805c = new LinkChijiPresenter();
    }

    public final void a(InRoomControlWidget.a aVar) {
        this.f4804b = (InRoomControlWidget.a) ZeusTransformUtils.wrapperContextForParams(aVar, InRoomControlWidget.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget.SubWidget
    public void onCreate() {
        super.onCreate();
        this.f4805c.a((LinkChijiPresenter.a) ZeusTransformUtils.preCheckCast(this, LinkChijiPresenter.a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiPresenter.a
    public void a() {
        Widget widget = this.f4803a;
        if (widget == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget");
        }
        ((InRoomControlWidget) ZeusTransformUtils.preCheckCast(widget, InRoomControlWidget.class, "com.byted.broadcast.lite")).c();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiPresenter.a
    public void a(boolean z, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "chijiPkMatchListener");
        Widget widget = this.f4803a;
        if (widget == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.InRoomControlWidget");
        }
        LinkInRoomPkWidget f4799c = ((InRoomControlWidget) ZeusTransformUtils.preCheckCast(widget, InRoomControlWidget.class, "com.byted.broadcast.lite")).getF4799c();
        if (f4799c != null) {
            f4799c.a(Boolean.valueOf(z), aVar2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.inroompk.LinkChijiPresenter.a
    /* renamed from: b, reason: from getter */
    public InRoomControlWidget.a getF4804b() {
        return this.f4804b;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_link_inroompk, "layout", "ttlive_widget_link_inroompk");
    }

    public final boolean c() {
        return this.f4805c.k_();
    }

    public final boolean d() {
        return this.f4805c.a();
    }

    public final void e() {
        this.f4805c.c();
    }

    public void onDestroy() {
        this.f4805c.detachView();
        super.onDestroy();
    }

    public final void a(Widget widget) {
        l.d(widget, "widget");
        if (ZeusTransformUtils.instanceOf(widget, InRoomControlWidget.class)) {
            this.f4803a = widget;
        }
    }
}
