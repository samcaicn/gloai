package com.bytedance.android.live.liveinteract.multianchor.presenter;

import android.content.Context;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.linker.f;
import com.bytedance.android.livesdk.message.model.br;
import com.bytedance.android.livesdk.message.model.cd;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCloseContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent;
import com.bytedance.common.utility.Logger;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MultiAnchorLinkPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0013\u001a\u00020\u0011H\u0016J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0006\u0010\u0017\u001a\u00020\u0011R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/presenter/MultiAnchorLinkPresenter;", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "Lcom/bytedance/android/live/liveinteract/multianchor/presenter/IMultiAnchorLinkView;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "isAnchor", "", "()Z", "setAnchor", "(Z)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "attachView", "", "t", "detachView", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "startSwitchPk", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MultiAnchorLinkPresenter extends n<IMultiAnchorLinkView> implements g {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5689a;

    /* renamed from: b, reason: collision with root package name */
    private Room f5690b;

    /* compiled from: MultiAnchorLinkPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/message/linker/SwitchSceneData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<d<f>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final void a(d<f> dVar) {
            f fVar = (f) ZeusTransformUtils.preCheckCast(dVar.data, glide.class, "com.byted.broadcast.lite");
            if (fVar != null) {
                c.h().i = false;
                IMultiAnchorLinkView iMultiAnchorLinkView = (IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(MultiAnchorLinkPresenter.this.getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite");
                if (iMultiAnchorLinkView != null) {
                    iMultiAnchorLinkView.a(fVar.a, fVar.b);
                }
            }
        }
    }

    /* compiled from: MultiAnchorLinkPresenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.h.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f5692a = new b();

        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    public /* synthetic */ void a(j jVar) {
        a((IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite"), IMultiAnchorLinkView.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), IMultiAnchorLinkView.class, "com.byted.broadcast.lite"));
    }

    public void a(IMultiAnchorLinkView iMultiAnchorLinkView) {
        super.a((j) ZeusTransformUtils.preCheckCast((IMultiAnchorLinkView) ZeusTransformUtils.wrapperContextForParams(iMultiAnchorLinkView, IMultiAnchorLinkView.class, "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite"));
        Object b2 = this.c.b("data_is_anchor", false);
        l.b(b2, "mDataCenter.get(WidgetCo…nt.DATA_IS_ANCHOR, false)");
        this.f5689a = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.f5690b = (Room) ZeusTransformUtils.preCheckCast(this.c.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.d.a(MessageType.LINKER.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        this.d.a(MessageType.LINK_MIC_SIGNAL.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
        this.d.a(MessageType.LINK_MIC_BATTLE.getIntType(), (g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"));
    }

    public void detachView() {
        if (this.f5689a && c.h().O == 1 && !c.h().Z && !c.h().aX) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_link_random_be_cut_short, "string", "ttlive_interact_anchor_link_random_be_cut_short"), 0);
            af afVar = new af();
            afVar.c = 3;
            if (getViewInterface() != null) {
                afVar.h = ((IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")).f();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(com.bytedance.android.live.liveinteract.multianchor.ui.g.b.b(), com.bytedance.android.live.liveinteract.multianchor.ui.g.b.d());
                layoutParams.topMargin = com.bytedance.android.live.liveinteract.multianchor.ui.g.b.a();
                layoutParams.leftMargin = com.bytedance.android.live.liveinteract.multianchor.ui.g.b.c();
                afVar.g = layoutParams;
                afVar.d = com.bytedance.android.live.liveinteract.multianchor.ui.g.b.a() + com.bytedance.android.live.liveinteract.multianchor.ui.g.b.d();
                this.c.a("cmd_multi_state_change", afVar);
            }
        }
        super.detachView();
    }

    public final void a() {
        LinkAnchorApi linkAnchorApi = (LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite");
        long j = c.h().f4368c;
        Room room = this.f5690b;
        ((ac) ZeusTransformUtils.preCheckCast(linkAnchorApi.switchScene(j, room != null ? room.getRoomId() : 0L, 7, 1).as((SingleConverter) ZeusTransformUtils.preCheckCast(r(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(b.f5692a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        IMultiAnchorLinkView iMultiAnchorLinkView;
        IMultiAnchorLinkView iMultiAnchorLinkView2;
        LinkerCloseContent linkerCloseContent;
        LinkerLeaveContent linkerLeaveContent;
        IMultiAnchorLinkView iMultiAnchorLinkView3;
        IMultiAnchorLinkView iMultiAnchorLinkView4;
        com.bytedance.android.livesdk.message.linker.d dVar;
        f fVar;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            int i = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a;
            if (i == 2) {
                if ((((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 7 || ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 2) && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).b == c.h().f4368c) {
                    if ((this.f5689a && (linkerCloseContent = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).g) != null && linkerCloseContent.source == 1) || (iMultiAnchorLinkView2 = (IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    iMultiAnchorLinkView2.a((Runnable) null, "receive_link_message_2");
                    return;
                }
                return;
            }
            if (i == 7) {
                if (this.f5689a || (linkerLeaveContent = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).i) == null) {
                    return;
                }
                String str = linkerLeaveContent != null ? linkerLeaveContent.mUserId : null;
                Room room = this.f5690b;
                if (!l.a(str, room != null ? room.getOwnerUserId() : null) || (iMultiAnchorLinkView3 = (IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                iMultiAnchorLinkView3.a((Runnable) null, "");
                return;
            }
            if (i != 13) {
                if (i == 31 && this.f5689a && (dVar = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).x) != null && (fVar = dVar.a) != null) {
                    c.h().i = true;
                    ((IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")).a(fVar.a, fVar.b);
                    return;
                }
                return;
            }
            if ((((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 7 || ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).c == 2) && ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).b == c.h().f4368c && this.f5689a && (iMultiAnchorLinkView4 = (IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")) != null) {
                iMultiAnchorLinkView4.a((Runnable) null, "receive_link_message_13");
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, cd.class)) {
            if (this.f5689a && ((cd) ZeusTransformUtils.preCheckCast(bVar2, cd.class, "com.byted.broadcast.lite")).b() != null) {
                com.bytedance.android.livesdk.message.f b2 = ((cd) ZeusTransformUtils.preCheckCast(bVar2, cd.class, "com.byted.broadcast.lite")).b();
                try {
                    if (b2.i == 100102) {
                        ((IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")).a(b2.g != null ? b2.g : b2.f, true);
                        return;
                    } else {
                        if (b2.i == 100101) {
                            ((IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")).a(b2.g != null ? b2.g : b2.f, false);
                            return;
                        }
                        return;
                    }
                } catch (NumberFormatException e) {
                    Logger.e(e.toString());
                    return;
                }
            }
            return;
        }
        if (!ZeusTransformUtils.instanceOf(bVar2, br.class) || (iMultiAnchorLinkView = (IMultiAnchorLinkView) ZeusTransformUtils.preCheckCast(getViewInterface(), IMultiAnchorLinkView.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        BattleSetting battleSetting = ((br) ZeusTransformUtils.preCheckCast(bVar2, br.class, "com.byted.broadcast.lite")).a;
        l.b(battleSetting, "message.mBattleSetting");
        iMultiAnchorLinkView.a(battleSetting);
    }
}
