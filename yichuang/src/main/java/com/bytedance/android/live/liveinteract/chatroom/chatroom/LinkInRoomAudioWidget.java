package com.bytedance.android.live.liveinteract.chatroom.chatroom;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.ObservableCompat;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.x;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.BaseLinkWidget;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarAudioInteractBehavior;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkAppLogger;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkApplyDialogFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkDataContext;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkInviteDialogFragment;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.AudioTalkBeInvitedDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.p;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.r;
import com.bytedance.android.live.liveinteract.plantform.core.u;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.videotalk.emoji.DynamicEmojiDialog;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.e;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.bz;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.avframework.livestreamv2.c.b;
import com.ss.avframework.livestreamv2.c.b.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.n;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LinkInRoomAudioWidget extends BaseLinkWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, IAudioTalkService, ToolbarAudioInteractBehavior.a, c.a, p.a, WeakHandler.IHandler {
    private int A;
    private boolean B;
    private boolean C;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.c D;
    private AudioTalkAppLogger E;
    private AudioTalkInviteDialogFragment.b F;
    private AudioTalkApplyDialogFragment.b G;
    private CompositeDisposable H;
    private Disposable I;
    private Map<String, Disposable> J;
    private HashSet<String> K;
    private b.e L;
    private h.d M;

    /* renamed from: b, reason: collision with root package name */
    private j f4486b;

    /* renamed from: c, reason: collision with root package name */
    private AudioTalkBeInvitedDialog f4487c;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a d;
    private p e;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b f;
    private u g;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a h;
    private com.ss.avframework.livestreamv2.c.b i;
    private WeakHandler j;
    private com.bytedance.android.live.pushstream.b k;
    private com.bytedance.android.livesdk.chatroom.g.d l;
    private Runnable m;
    private com.bytedance.android.livesdk.chatroom.g.f n;
    private boolean o;
    private e.b p;
    private ToolbarAudioInteractBehavior q;
    private com.bytedance.android.live.liveinteract.api.c.b r;
    private Room s;
    private long t;
    private boolean u;
    private int v;
    private int w;
    private String x;
    private boolean y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Throwable th) throws Exception {
    }

    public /* synthetic */ void a(Throwable th) {
        j.-CC.$default$a(this, th);
    }

    @Override // com.bytedance.android.live.liveinteract.api.BaseLinkWidget
    public int getScene() {
        return 0;
    }

    public /* synthetic */ String j_() {
        return j.-CC.$default$j_(this);
    }

    @Override // androidx.lifecycle.Observer
    public /* synthetic */ void onChanged(com.bytedance.ies.sdk.widgets.d dVar) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(dVar, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass1 implements b.e {
public void a(com.ss.avframework.livestreamv2.c.b bVar, final int i, final long j, final Object... objArr) {
            LinkInRoomAudioWidget.this.H.add(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$1$5UCbXogAdp5c2wQWF7PQkfBHi1k
                public final void accept(Object obj) {
                    LinkInRoomAudioWidget.AnonymousClass1.this.a(i, j, objArr, (Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$1$lNZrxMBVhMP16P7kIGbCiWEZlUQ
                public final void accept(Object obj) {
                    com.bytedance.android.live.liveinteract.api.c.c.a("rtc_info", (Throwable) obj);
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i, long j, Object[] objArr, Integer num) throws Exception {
            switch (i) {
                case 1:
                    LinkInRoomAudioWidget.this.b((int) j);
                    return;
                case 2:
                    LinkInRoomAudioWidget.this.a(j, ((Integer) ZeusTransformUtils.preCheckCast(objArr[0], Integer.class, "com.byted.broadcast.lite")).intValue());
                    return;
                case 3:
                default:
                    return;
                case 4:
                    LinkInRoomAudioWidget.this.t();
                    return;
                case 5:
                    LinkInRoomAudioWidget.this.u();
                    return;
                case 6:
                    LinkInRoomAudioWidget.this.b((String) ZeusTransformUtils.preCheckCast(objArr[0], String.class, "com.byted.broadcast.lite"));
                    return;
                case 7:
                    LinkInRoomAudioWidget.this.c(String.valueOf(objArr[0]));
                    return;
                case 8:
                    LinkInRoomAudioWidget.this.e(String.valueOf(objArr[0]));
                    return;
                case 9:
                    LinkInRoomAudioWidget.this.a((String[]) objArr[0], (boolean[]) objArr[1]);
                    return;
            }
        }

        public void a(com.ss.avframework.livestreamv2.c.b bVar, final int i, final long j, final Exception exc) {
            LinkInRoomAudioWidget.this.H.add(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$1$kMqy4DyQ9PHU5vhFFRJZdVTHNFw
                public final void accept(Object obj) {
                    LinkInRoomAudioWidget.AnonymousClass1.this.a(i, j, exc, (Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$1$NnSAxIswIaEEAYd7fyQUcJq4K2o
                public final void accept(Object obj) {
                    com.bytedance.android.live.liveinteract.api.c.c.a("rtc_error", (Throwable) obj);
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i, long j, Exception exc, Integer num) throws Exception {
            if (i == -3) {
                LinkInRoomAudioWidget.this.d(exc.getMessage());
            } else if (i == -2) {
                LinkInRoomAudioWidget.this.b((int) j, exc.getMessage());
            } else {
                if (i != -1) {
                    return;
                }
                LinkInRoomAudioWidget.this.a((int) j, exc.getMessage());
            }
        }
    }

    public LinkInRoomAudioWidget(com.bytedance.android.live.pushstream.b bVar, com.bytedance.android.livesdk.chatroom.g.f fVar) {
        com.bytedance.android.live.pushstream.b bVar2 = (com.bytedance.android.live.pushstream.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.pushstream.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.g.f fVar2 = (com.bytedance.android.livesdk.chatroom.g.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.chatroom.g.f.class, "com.byted.broadcast.lite");
        this.w = com.bytedance.android.live.liveinteract.plantform.c.a.h;
        this.A = 0;
        this.H = new CompositeDisposable();
        this.J = new HashMap();
        this.K = new HashSet<>();
        this.L = new AnonymousClass1();
        this.M = new h.d() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget.2
            public void onOnlineListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                super.onOnlineListChanged(list2);
                LinkInRoomAudioWidget.this.dataCenter.a("data_online_changed_list", new ArrayList(list2));
                if (LinkInRoomAudioWidget.this.o) {
                    return;
                }
                String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
                boolean z = false;
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
                    if (dVar != null && dVar.a() != null && TextUtils.equals(dVar.a().getId(), b2)) {
                        z = true;
                        break;
                    }
                }
                if (z || LinkInRoomAudioWidget.this.e == null || !LinkInRoomAudioWidget.this.e.o_()) {
                    return;
                }
                LinkInRoomAudioWidget.this.e.j();
            }
        };
        this.k = bVar2;
        this.n = fVar2;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_live_interact_radio, "layout", "ttlive_view_live_interact_radio");
    }

    public void onCreate() {
        super.onCreate();
        n a2 = com.bytedance.live.datacontext.DataContexts.a(new Function0() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$bKPfyAfKvm9w-VbQRslHkOi3ZQ8
            public final Object invoke() {
                return new AudioTalkDataContext();
            }
        });
        AudioTalkDataContext audioTalkDataContext = (AudioTalkDataContext) ZeusTransformUtils.preCheckCast(a2.a(), AudioTalkDataContext.class, "com.byted.broadcast.lite");
        audioTalkDataContext.a().b(this);
        com.bytedance.live.datacontext.h.a(audioTalkDataContext, "audio_talk_context");
        this.H.add((Disposable) ZeusTransformUtils.preCheckCast(a2.b(), Disposable.class, "com.byted.broadcast.lite"));
        this.t = System.currentTimeMillis();
        this.s = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.g = new u(this.s, this.dataCenter);
        this.e = new p(this.s, booleanValue, this.dataCenter);
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b bVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b(this.s, booleanValue, this.g);
        this.f = bVar;
        bVar.attachView(null);
        this.j = new WeakHandler(this);
        this.o = booleanValue;
        this.E = new AudioTalkAppLogger(this.dataCenter);
        this.g.a();
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a(this.s, this.o, (FrameLayout) ZeusTransformUtils.preCheckCast(this.containerView, FrameLayout.class, "com.byted.broadcast.lite"), this.g, this.context, this.n, this.dataCenter);
        this.h = aVar;
        aVar.a();
        this.e.a((p.a) this);
        if (!this.o) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
        } else {
            this.l = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).createLinkInRoomView(this.k, this.context, 0);
        }
        if (this.o) {
            al.a().a(ToolbarButton.RADIO_COVER, 8);
        }
        if (!this.o) {
            HashMap hashMap = new HashMap();
            hashMap.put("live_type", "voice_live");
            com.bytedance.android.livesdk.log.h.a().a("audience_voice_room_show", hashMap, new Object[]{Room.class, s.class});
            com.bytedance.android.live.linkpk.d.h().f4397b = SystemClock.elapsedRealtime();
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_anchor_turn_on, "string", "ttlive_live_interact_anchor_turn_on"));
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.a.f5251a = false;
        this.dataCenter.a("cmd_open_interact_manage_dialog_by_anchor", this);
        this.dataCenter.a("cmd_audio_talk_invite", this);
        this.dataCenter.a("data_member_count", this);
        this.g.a(this.M);
        r();
        if (this.o) {
            this.I = ObservableCompat.f3484a.a(1L, 1L, TimeUnit.MINUTES).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$x8-yOvAg8206skoj8sxyY5dNWBU
                public final void accept(Object obj) {
                    LinkInRoomAudioWidget.this.a((Long) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        if (!this.isViewValid || this.g == null || this.I.isDisposed()) {
            return;
        }
        this.E.a(this.g.f());
    }

    public void onDestroy() {
        if (!this.o && o()) {
            p();
        }
        if (this.o) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.c cVar = this.D;
            if (cVar != null) {
                cVar.a();
            }
            al.a().a(ToolbarButton.RADIO_COVER, 0);
        }
        if (!this.o) {
            HashMap hashMap = new HashMap();
            hashMap.put("live_type", "voice_live");
            long elapsedRealtime = (SystemClock.elapsedRealtime() - com.bytedance.android.live.linkpk.d.h().f4397b) / 1000;
            if (elapsedRealtime < 0 || com.bytedance.android.live.linkpk.d.h().f4397b <= 0) {
                elapsedRealtime = 0;
            }
            hashMap.put("duration", String.valueOf(elapsedRealtime));
            com.bytedance.android.livesdk.log.h.a().a("voice_room_watch_duration", hashMap, new Object[]{Room.class, s.class});
        }
        this.J.clear();
        this.dataCenter.a("data_self_is_silenced", false);
        this.dataCenter.a(this);
        com.bytedance.android.live.linkpk.d.h().a((Boolean) false);
        this.f.detachView();
        this.e.detachView();
        this.h.b();
        u uVar = this.g;
        if (uVar != null) {
            uVar.b(this.M);
            this.g.b();
        }
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a aVar = this.d;
        if (aVar != null && aVar.isShowing()) {
            this.d.dismiss();
        }
        AudioTalkBeInvitedDialog audioTalkBeInvitedDialog = this.f4487c;
        if (audioTalkBeInvitedDialog != null) {
            audioTalkBeInvitedDialog.dismiss();
        }
        com.bytedance.android.livesdk.chatroom.g.d dVar = this.l;
        if (dVar != null) {
            dVar.d();
        }
        com.ss.avframework.livestreamv2.c.b bVar = this.i;
        if (bVar != null) {
            bVar.e();
            this.i.f();
        }
        CompositeDisposable compositeDisposable = this.H;
        if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
            this.H.dispose();
        }
        this.k = null;
        if (this.o) {
            q();
        }
        Disposable disposable = this.I;
        if (disposable != null && !disposable.isDisposed()) {
            this.I.dispose();
        }
        this.E = null;
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Integer) 0);
        w();
        super.onDestroy();
    }

    private void p() {
        long currentTimeMillis = (System.currentTimeMillis() - this.t) / 1000;
        this.E.a(this.v, this.w, this.u, this.x, this.e.f5092a ? "audience" : "anchor", currentTimeMillis);
    }

    private void q() {
        HashMap hashMap = new HashMap();
        hashMap.put("live_type", "voice_live");
        hashMap.put("room_type", "radio");
        if (this.t > 0) {
            hashMap.put("duration", String.valueOf((System.currentTimeMillis() - this.t) / 1000));
        }
        hashMap.put("connect_pcu", String.valueOf(com.bytedance.android.live.linkpk.d.h().f4396a > 0 ? com.bytedance.android.live.linkpk.d.h().f4396a - 1 : 0));
        com.bytedance.android.live.linkpk.d.h().f4396a = 0;
        if (this.e.f5092a) {
            hashMap.put("over_type", "audience");
        } else {
            hashMap.put("over_type", "anchor");
        }
        hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(8));
        hashMap.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_audio_chat_support_send_gift_to_linker", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        com.bytedance.android.livesdk.log.h.a().a("anchor_audience_connection_over", hashMap, new Object[]{new s().a("live_detail").b(ILivePushWrapper.ClickTypeWrapper.LIVE).f("click"), Room.class});
    }

    public void onResume() {
        super.onResume();
        if (this.o && this.B) {
            return;
        }
        this.j.removeCallbacksAndMessages((Object) null);
        this.z = true;
        if (!this.e.o_() || this.i == null) {
            return;
        }
        com.bytedance.android.livesdk.chatroom.g.d dVar = this.l;
        if (dVar != null) {
            dVar.b();
        }
        this.g.h();
        if (this.C) {
            this.i.a(true);
            HashMap hashMap = new HashMap();
            hashMap.put("switch", true);
            com.bytedance.android.live.liveinteract.api.c.c.a("rtc_switch_audio", hashMap, com.bytedance.android.live.linkpk.d.h());
            this.f.b(this.e.c());
        }
        this.i.c(false);
        if (this.o) {
            return;
        }
        this.dataCenter.a("cmd_interact_state_change", new v(3));
    }

    public void onPause() {
        if (this.o && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).broadcastFloatWindowManager() != null && ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).broadcastFloatWindowManager().a(this.s)) {
            this.B = true;
            super.onPause();
            return;
        }
        this.B = false;
        if (this.e.o_() && this.i != null) {
            this.C = this.f.b() == 0;
            this.i.a(false);
            HashMap hashMap = new HashMap();
            hashMap.put("switch", false);
            com.bytedance.android.live.liveinteract.api.c.c.a("rtc_switch_audio", hashMap, com.bytedance.android.live.linkpk.d.h());
            if (this.f.b() == 0) {
                this.f.a(this.e.c());
            }
            com.bytedance.android.livesdk.chatroom.g.d dVar = this.l;
            if (dVar != null) {
                dVar.a();
            }
            this.g.g();
            this.j.sendEmptyMessageDelayed(140000, 180000L);
        }
        this.z = false;
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar = this.h;
        if (aVar != null) {
            aVar.d();
        }
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.live.liveinteract.api.b.event.c cVar) {
        if (this.h == null || !this.z || this.e.a()) {
            return;
        }
        v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r() {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.liveinteract.api.b.event.c.class).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$DaNYygR6pFbh4J1xSEdMqs6x0ZY
            public final void accept(Object obj) {
                LinkInRoomAudioWidget.this.a((com.bytedance.android.live.liveinteract.api.b.event.c) obj);
            }
        });
    }

    public void a(String str) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar;
        if (this.o || (aVar = this.h) == null) {
            return;
        }
        aVar.a(str);
    }

    public boolean a(Runnable runnable, boolean z) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0 || 2 != ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            return false;
        }
        new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).c(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_exit_room_confirm, "string", "ttlive_live_interact_player_exit_room_confirm")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_ok, "string", "ttlive_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$d179kmaLOjBzyEQx1u5y4ScHwIc
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LinkInRoomAudioWidget.this.a(runnable2, dialogInterface, i);
            }
        }).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$Jc5z0vzZaJ55xBeZp0OAamEfhAA
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LinkInRoomAudioWidget.b(dialogInterface, i);
            }
        }).b();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable, DialogInterface dialogInterface, int i) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        long currentTimeMillis = this.t > 0 ? (System.currentTimeMillis() - this.t) / 1000 : 0L;
        AudioTalkAppLogger audioTalkAppLogger = this.E;
        if (audioTalkAppLogger != null) {
            audioTalkAppLogger.a(this.v, this.w, this.u, this.x, "audience", currentTimeMillis);
        }
        dialogInterface2.dismiss();
        this.m = runnable2;
        this.e.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a() {
        Runnable runnable = this.m;
        if (runnable != null) {
            runnable.run();
            this.m = null;
        }
        this.h.e();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(final String str, final String str2) {
        AudioTalkApplyDialogFragment.b bVar = this.G;
        if (bVar != null) {
            bVar.a(str);
        }
        Disposable a2 = ((y) ZeusTransformUtils.preCheckCast(Observable.timer(((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_INTERACT_TIME_OUT.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), TimeUnit.SECONDS).as(autoDisposeWithTransformer()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$ihRlV2U7Gt3_U1Kl05klRN7Dq3c
            public final void accept(Object obj) {
                LinkInRoomAudioWidget.this.a(str, str2, (Long) obj);
            }
        });
        this.H.add(a2);
        this.J.put(str, a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2, Long l) throws Exception {
        p pVar = this.e;
        if (pVar != null) {
            pVar.c(str, str2);
            this.J.remove(str);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(String str, Throwable th) {
        AudioTalkApplyDialogFragment.b bVar = this.G;
        if (bVar != null) {
            bVar.a(str, th);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(ca caVar) {
        AudioTalkBeInvitedDialog audioTalkBeInvitedDialog = this.f4487c;
        if (audioTalkBeInvitedDialog == null || !audioTalkBeInvitedDialog.isShowing()) {
            this.x = "invite";
            AudioTalkBeInvitedDialog a2 = AudioTalkBeInvitedDialog.a(this.s, caVar);
            this.f4487c = a2;
            a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "AudioTalkBeInvitedDialog");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(com.bytedance.android.livesdk.chatroom.model.interact.a aVar, int i) {
        this.f4487c.b();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void b_(Throwable th) {
        if (isViewValid()) {
            com.bytedance.android.live.liveinteract.api.c.c.a("reply_fail", th);
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i_() {
        if (!((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_login_tip, "string", "ttlive_live_interact_login_tip"))).setSource("guest_connection").setFromType(0).build()).compose(getAutoUnbindTransformer()).subscribe(new com.bytedance.android.livesdk.user.g());
            return;
        }
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.c)) {
            return;
        }
        u uVar = this.g;
        if (uVar != null && uVar.d() <= 0 && ((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
            this.e.k();
        } else {
            a(false, "bottom");
        }
    }

    public void handleMsg(Message message) {
        p pVar;
        if (isViewValid() && 140000 == message.what && (pVar = this.e) != null) {
            pVar.j();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void b(Throwable th) {
        if (isViewValid()) {
            c(false);
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                int b2 = ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b();
                if (30010 == b2) {
                    a((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite"));
                    return;
                } else if (b2 == 31011) {
                    ((ac) ZeusTransformUtils.preCheckCast(((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLatestBanRecord(13L).as(autoDisposeWithTransformer()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$ptpxv4IC-t-jFr8gEKgTQFeb6so
                        public final void accept(Object obj) {
                            LinkInRoomAudioWidget.this.a((com.bytedance.android.live.network.response.d) obj);
                        }
                    }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$aBr3PxC9LNm7T_HV6zdtu7RnZr0
                        public final void accept(Object obj) {
                            LinkInRoomAudioWidget.g((Throwable) obj);
                        }
                    });
                    return;
                }
            }
            o.a(this.context, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        LinkBannedUtil.f4580a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), dVar, ZeusTransformUtils.mapRes(R.string.ttlive_inroom_video_ban_title, "string", "ttlive_inroom_video_ban_title"), ZeusTransformUtils.mapRes(R.string.ttlive_interact_ban_time_left_content, "string", "ttlive_interact_ban_time_left_content"), "radio_live_link");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void c() {
        if (isViewValid()) {
            c(false);
            final HashMap hashMap = new HashMap();
            hashMap.put("verify_type", "underage");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_verify_popup_show", hashMap, new Object[]{Room.class, s.class});
            com.bytedance.android.live.liveinteract.plantform.g.e.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "voice_live", new OnBindPhoneListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$69jKaBiXdXK6jYP5uiINcpCo4go
                public final void onBindPhone(boolean z) {
                    LinkInRoomAudioWidget.this.a(hashMap, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Map map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (this.e == null || !z) {
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_bind_success, "string", "ttlive_interact_bind_success"));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_phone_bind_success", map2, new Object[]{Room.class, new s().e("voice_live")});
        this.e.k();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void d() {
        if (isViewValid()) {
            c(false);
            HashMap hashMap = new HashMap();
            hashMap.put("verify_type", "underage");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_verify_popup_show", hashMap, new Object[]{Room.class, s.class});
            new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(true).b(ZeusTransformUtils.mapRes(R.string.ttlive_interact_underage_dialog_title, "string", "ttlive_interact_underage_dialog_title")).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_know, "string", "ttlive_know"), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$Ff409nWRWdgrn__e5Zw4Ctugq4w
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    LinkInRoomAudioWidget.a(dialogInterface, i);
                }
            }).a().show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("verify_type", "underage");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_verify_popup_click", hashMap, new Object[]{Room.class, new s()});
        dialogInterface2.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void e() {
        s();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(List<Object> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null || list2.isEmpty()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_server_error, "string", "ttlive_interact_server_error"));
        }
    }

    private void s() {
        if (isViewValid()) {
            c(false);
            ((x) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).ensureVcdAuthorized((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), com.bytedance.android.live.user.c.d).observeOn(AndroidSchedulers.mainThread()).filter(new Predicate() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$gLjtN2XBhDlduWHJk85ThL-n2Oc
                public final boolean test(Object obj) {
                    boolean booleanValue;
                    booleanValue = ((Boolean) obj).booleanValue();
                    return booleanValue;
                }
            }).as(autoDispose()), x.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$ucgac2bv9OZCJUaIor-PCAcSm_g
                public final void accept(Object obj) {
                    LinkInRoomAudioWidget.this.a((Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) throws Exception {
        this.e.k();
    }

    private void a(com.bytedance.android.live.base.c.b bVar) {
        com.bytedance.android.live.base.model.f.a aVar;
        HashMap hashMap = new HashMap();
        hashMap.put("verify_type", "realname");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_guest_connection_verify_popup_show", hashMap, new Object[]{Room.class, s.class});
        try {
            aVar = (com.bytedance.android.live.base.model.f.a) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(bVar.e(), com.bytedance.android.live.base.model.f.a.class), com.bytedance.android.live.base.model.f.a.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.b("audio_talk_context", e);
            com.bytedance.android.live.core.b.a.b("audio_talk_context", bVar.e());
            aVar = null;
        }
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "voice_live");
        ((ILiveSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite")).handleRealNameConflict(activity, TTCJPayResult.TT_CJ_PAY_PRE_ORDER_EXECUTE, aVar, bundle);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 1) {
            this.e.k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(boolean z, String str) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar;
        boolean h = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h();
        if ((this.o || h) && !this.y) {
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a a2 = com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.a.a(this.dataCenter, (LifecycleOwner) this).a(0, str);
            this.d = a2;
            a2.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "LinkDialog");
            this.d.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$FZqAkG50ngEYajPqIuK6vHd08XM
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    LinkInRoomAudioWidget.this.a(dialogInterface);
                }
            });
            this.y = true;
        }
        if (this.o && (aVar = this.h) != null) {
            aVar.d();
        }
        if (z) {
            this.E.b(h ? "administrator" : "anchor");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        this.y = false;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(boolean z) {
        c(z);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void a(com.bytedance.android.livesdk.chatroom.model.c cVar, int i) {
        if (isViewValid()) {
            boolean booleanValue = cVar.e.booleanValue();
            this.u = booleanValue;
            this.x = "apply";
            this.E.a(this.v, booleanValue);
            c(false);
            if (this.u) {
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_apply_connect_mic_success, "string", "ttlive_apply_connect_mic_success"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void c(Throwable th) {
        if (isViewValid()) {
            c(false);
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_apply_failed, "string", "ttlive_live_interact_apply_failed"));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void f() {
        if (isViewValid() && !this.o) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_close_link, "string", "ttlive_live_interact_guest_close_link"));
            this.w = this.e.f5093b;
            this.h.e();
            p();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void d(Throwable th) {
        if (isViewValid()) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_leave_error, "string", "ttlive_live_interact_player_leave_error"));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void g() {
        if (!isViewValid()) {
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void e(Throwable th) {
        if (isViewValid()) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_player_leave_error, "string", "ttlive_live_interact_player_leave_error"));
        }
    }

    public void a(ToolbarAudioInteractBehavior toolbarAudioInteractBehavior) {
        this.q = toolbarAudioInteractBehavior;
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar = this.h;
        if (aVar != null) {
            aVar.a(toolbarAudioInteractBehavior);
        }
    }

    private void c(boolean z) {
        if (z) {
            if (this.f4486b == null) {
                this.f4486b = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2).c(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_applying, "string", "ttlive_live_interact_applying")).a();
            }
            if (this.f4486b.isShowing()) {
                return;
            }
            this.f4486b.show();
            return;
        }
        com.bytedance.android.livesdk.widget.j jVar = this.f4486b;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        this.f4486b.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void h() {
        if (isViewValid()) {
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().f4411a = SystemClock.currentThreadTimeMillis();
            if (this.s.getStreamUrl().getExtra() != null) {
                this.s.getStreamUrl().getExtra().isEnableH265();
            }
            com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
            com.bytedance.android.live.liveinteract.api.c.c.a("rtc_turn_on", new HashMap(), com.bytedance.android.live.linkpk.d.h());
            this.e.d();
            this.D = new com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.c(this);
            com.ss.avframework.livestreamv2.c.b.e.a i = new com.ss.avframework.livestreamv2.c.b.e.b().a(this.D).i("#1F212C");
            i.a(this.context).g(h.i).c(5).a(a.l.b).e(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_stream_project_key, "string", "ttlive_stream_project_key"))).a(a.e.c).a(300).a(this.o ? a.d.a : a.d.b).d(3).a(true).b(((Long) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_SEI_UPDATE_INTERVAL.getValue(), Long.class, "com.byted.broadcast.lite")).intValue());
            this.D.a(i);
            if (this.o) {
                ((com.bytedance.android.live.broadcast.api.c.d) ZeusTransformUtils.preCheckCast(this.l, com.bytedance.android.live.broadcast.api.c.d.class, "com.byted.broadcast.lite")).a(3553);
                i.h(this.e.e()).e(true).a(a.h.b);
                this.i = ((com.bytedance.android.livesdk.chatroom.g.e) ZeusTransformUtils.preCheckCast(this.l, com.bytedance.android.livesdk.chatroom.g.e.class, "com.byted.broadcast.lite")).a(i);
                this.D.a(i);
            } else {
                i.a(a.h.b);
                this.i = ((com.bytedance.android.live.pushstream.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.pushstream.c.class), com.bytedance.android.live.pushstream.c.class, "com.byted.broadcast.lite")).createGuestClient(this.context, i);
            }
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar = this.h;
            if (aVar != null) {
                aVar.a(this.i);
            }
            this.i.a(this.L);
            this.i.a();
            com.bytedance.android.live.liveinteract.api.c.b bVar = new com.bytedance.android.live.liveinteract.api.c.b();
            this.r = bVar;
            bVar.a(this.i);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void i() {
        if (isViewValid()) {
            com.bytedance.android.livesdk.chatroom.g.d dVar = this.l;
            if (dVar != null) {
                dVar.d();
            }
            if (this.i != null) {
                com.bytedance.android.live.liveinteract.api.c.c.a("rtc_turn_off", new HashMap(), com.bytedance.android.live.linkpk.d.h());
                this.i.e();
                this.i.f();
                com.bytedance.android.live.liveinteract.api.c.b bVar = this.r;
                if (bVar != null) {
                    bVar.a();
                    return;
                }
                return;
            }
            this.e.h();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void j() {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_kick_out_by_anchor, "string", "ttlive_live_radio_kick_out_by_anchor"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void f(Throwable th) {
        if (isViewValid()) {
            com.bytedance.android.live.liveinteract.api.c.c.a("join_fail", th);
            o.a(this.context, th);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public void b(boolean z) {
        com.ss.avframework.livestreamv2.c.b bVar;
        if (isViewValid() && (bVar = this.i) != null) {
            bVar.a(z);
            HashMap hashMap = new HashMap();
            hashMap.put("switch", Boolean.valueOf(z));
            com.bytedance.android.live.liveinteract.api.c.c.a("rtc_switch_audio", hashMap, com.bytedance.android.live.linkpk.d.h());
            ToolbarAudioInteractBehavior toolbarAudioInteractBehavior = this.q;
            if (toolbarAudioInteractBehavior != null) {
                toolbarAudioInteractBehavior.a(z);
            }
            if (z) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unsilince_hint, "string", "ttlive_live_interact_unsilince_hint"));
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_silence_by_anchor, "string", "ttlive_live_interact_silence_by_anchor"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (isViewValid()) {
            com.bytedance.android.live.liveinteract.api.c.c.a("rtc_turn_on_success", new HashMap(), com.bytedance.android.live.linkpk.d.h());
            LinkControlWidget.b("fm", ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            if (!this.o) {
                this.t = System.currentTimeMillis();
                this.E.a(this.v, this.u, this.x);
            }
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(this.e.d().toString(), 0, 0);
            this.e.f();
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(0, 0, null, "audience", "normal", this.e.d().toString());
            if (this.o) {
                v vVar = new v(10);
                vVar.b = this.l;
                this.dataCenter.a("cmd_interact_state_change", vVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", Integer.valueOf(i));
        if (str != null) {
            hashMap.put("error_msg", str);
        }
        com.bytedance.android.live.liveinteract.api.c.c.a("rtc_turn_on_failed", hashMap, com.bytedance.android.live.linkpk.d.h());
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(this.e.d().toString(), 1, i);
        this.e.g();
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_turn_on_failed_common, "string", "ttlive_live_interact_turn_on_failed_common"));
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.a(1, TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED, "code: " + i + ", desc: " + str, "audience", "normal", this.e.d().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.c cVar = this.D;
        if (cVar != null) {
            cVar.a();
        }
        com.bytedance.android.live.liveinteract.api.c.c.a("rtc_turn_off_success", new HashMap(), com.bytedance.android.live.linkpk.d.h());
        LinkControlWidget.r();
        if (this.o) {
            this.dataCenter.a("cmd_interact_state_change", new v(11));
        }
        this.i = null;
        this.e.h();
        this.dataCenter.a("data_interact_debug_info", new com.bytedance.android.live.liveinteract.api.b.event.b(false, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, String str) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e.c cVar = this.D;
        if (cVar != null) {
            cVar.a();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", Integer.valueOf(i));
        if (str != null) {
            hashMap.put("error_msg", str);
        }
        com.bytedance.android.live.liveinteract.api.c.c.a("rtc_turn_off_failed", hashMap, com.bytedance.android.live.linkpk.d.h());
        this.e.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        Logger.w("audio_talk_context", "onWarn: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        com.bytedance.android.live.liveinteract.plantform.model.d a2;
        Disposable disposable;
        HashMap hashMap = new HashMap();
        hashMap.put("guest_linkmic_id", str);
        com.bytedance.android.live.liveinteract.api.c.c.a("rtc_user_join", hashMap, com.bytedance.android.live.linkpk.d.h());
        u uVar = this.g;
        if (uVar == null || (a2 = uVar.a(uVar.b(str), str)) == null || a2.a() == null || (disposable = (Disposable) ZeusTransformUtils.preCheckCast(this.J.remove(a2.a().getId()), Disposable.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        disposable.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put("error_msg", str);
        }
        com.bytedance.android.live.liveinteract.api.c.c.a("rtc_on_error", hashMap, com.bytedance.android.live.linkpk.d.h());
        Logger.e("audio_talk_context", "onError: " + str);
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_unrecoverable_error_happened, "string", "ttlive_live_interact_unrecoverable_error_happened"));
        this.e.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str) {
        u uVar;
        User d;
        p pVar;
        HashMap hashMap = new HashMap();
        hashMap.put("guest_linkmic_id", str);
        com.bytedance.android.live.liveinteract.api.c.c.a("rtc_user_leave", hashMap, com.bytedance.android.live.linkpk.d.h());
        if (this.o && (uVar = this.g) != null && (d = uVar.d(str)) != null && (pVar = this.e) != null) {
            pVar.c(d.getId(), d.getId());
        }
        this.g.a(str);
        this.h.onUserLeaved("", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String[] strArr, boolean[] zArr) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar = this.h;
        if (aVar != null) {
            aVar.a(strArr, zArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, long j2) {
        Logger.d("bitrate_callback", j + " " + j2);
        e.b bVar = this.p;
        if (bVar != null) {
            bVar.a(j, j2);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar;
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        if (a2.equals("cmd_open_interact_manage_dialog_by_anchor")) {
            if (this.o) {
                if (((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).isEnableTalkRoomEmoji()) {
                    DynamicEmojiDialog.Companion.newInstance(this.context, this.dataCenter, true, "seat").show();
                    return;
                } else {
                    new com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.a(this.context, this.f, this.n, this.i, this.k).show();
                    return;
                }
            }
            com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(this.s.getOwner()));
            return;
        }
        if (a2.equals("cmd_audio_talk_invite")) {
            if (this.o || ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
                User user = (User) ZeusTransformUtils.preCheckCast(dVar.b(), User.class, "com.byted.broadcast.lite");
                a(this.s.getId(), user);
                com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(this.o ? "anchor" : "administrator", user.getId(), "card", false);
                return;
            } else {
                if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().g()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(k.a);
                return;
            }
        }
        if (a2.equals("data_member_count")) {
            int intValue = ((Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")).intValue();
            if (this.o && intValue == 0 && (aVar = this.h) != null) {
                aVar.d();
            }
        }
    }

    private boolean a(bz.a aVar) {
        Iterator it = aVar.a.iterator();
        while (it.hasNext()) {
            bz.b bVar = (bz.b) ZeusTransformUtils.preCheckCast(it.next(), bz.b.class, "com.byted.broadcast.lite");
            if (bVar != null && !TextUtils.isEmpty(bVar.a)) {
                return true;
            }
        }
        return false;
    }

    private void v() {
        int c2 = this.h.c();
        if (c2 < 0) {
            return;
        }
        this.h.b(c2);
        if (this.o) {
            this.E.a("anchor");
        } else if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            this.E.a("administrator");
        } else {
            this.E.b();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.p.a
    public boolean a(int i, bz.a aVar) {
        if (this.g.f() >= i) {
            com.bytedance.android.live.core.b.a.b("ttlive_link", "intercept guide since online count hits limit");
            return false;
        }
        if (this.o) {
            if (((Integer) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_member_count", 0), Integer.class, "com.byted.broadcast.lite")).intValue() <= 0 || this.h == null) {
                return false;
            }
            v();
            return true;
        }
        AudioTalkBeInvitedDialog audioTalkBeInvitedDialog = this.f4487c;
        if (audioTalkBeInvitedDialog != null && audioTalkBeInvitedDialog.isShowing()) {
            com.bytedance.android.live.core.b.a.b("ttlive_link", "intercept guide since guest is being invited");
            return false;
        }
        if (!a(aVar) && this.h != null) {
            v();
            return true;
        }
        this.dataCenter.a("data_audio_talk_show_guide", aVar);
        this.E.a();
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarAudioInteractBehavior.a
    public void a(int i) {
        com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.j.a aVar = this.h;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public void b(String str, String str2) {
        if (this.o && !this.e.o_()) {
            this.e.a(str, str2);
            this.e.n();
        } else {
            this.e.b(str, str2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public void a(int i, int i2) {
        if (!this.o) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_version_no_support, "string", "ttlive_version_no_support"));
            return;
        }
        this.v = i2;
        this.e.a(i);
        this.h.d();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public u k() {
        return this.g;
    }

    public void a(long j, final User user) {
        final String id = user.getId();
        if (this.K.contains(id)) {
            com.bytedance.android.live.core.b.a.e("ttlive_link", "invite request already sent for " + user.getId());
            return;
        }
        this.K.add(id);
        this.H.add(((LinkAnchorApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkAnchorApi.class), LinkAnchorApi.class, "com.byted.broadcast.lite")).invite(4, j, 8, user.getId()).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.g.a.o>>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget.3
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.g.a.o> dVar) throws Exception {
                LinkInRoomAudioWidget.this.K.remove(id);
                if (dVar == null || dVar.data == null) {
                    return;
                }
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_invite_toast, "string", "ttlive_interact_video_talk_invite_toast"));
                com.bytedance.android.live.linkpk.d.h().a(((com.bytedance.android.livesdk.chatroom.g.a.o) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g.a.o.class, "com.byted.broadcast.lite")).b);
                if (LinkInRoomAudioWidget.this.F != null) {
                    LinkInRoomAudioWidget.this.F.a((com.bytedance.android.livesdk.chatroom.g.a.o) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.g.a.o.class, "com.byted.broadcast.lite"));
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(user.getId());
            }
        }, new Consumer<Throwable>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget.4
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public void a(Throwable th) throws Exception {
                LinkInRoomAudioWidget.this.K.remove(id);
                if (LinkInRoomAudioWidget.this.F != null) {
                    LinkInRoomAudioWidget.this.F.a(th);
                } else if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                    au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
                }
                com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor.a(user.getId(), th);
                com.bytedance.android.live.core.b.a.b("ttlive_link", th);
            }
        }));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public void a(final long j, final String str, final int i) {
        if (i == dq.b.ordinal()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_version_no_support, "string", "ttlive_interact_version_no_support"));
            this.e.a(j, str, dq.c.ordinal());
        } else {
            if (i == dq.c.ordinal()) {
                this.e.a(j, str, i);
                return;
            }
            final Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (activity == null) {
                return;
            }
            com.bytedance.android.livesdk.ad.f.a(activity).a(new Runnable() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$eIjWfbYNzo1Xes99iCvaBFlN1pQ
                @Override // java.lang.Runnable
                public final void run() {
                    LinkInRoomAudioWidget.a(activity);
                }
            }).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget.5
                public void b(String... strArr) {
                }

                public void a(String... strArr) {
                    PluginType pluginType = PluginType.LiveResource;
                    if (pluginType.isInstalled()) {
                        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
                        LinkInRoomAudioWidget.this.e.a(j, str, i);
                    } else {
                        pluginType.checkInstall(LinkInRoomAudioWidget.this.context, "interact", new AnonymousClass1(pluginType));
                    }
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkInRoomAudioWidget$5$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                public class AnonymousClass1 implements IHostPlugin.Callback {

                    /* renamed from: a, reason: collision with root package name */
                    final /* synthetic */ PluginType f4499a;

                    public void onCancel(String str) {
                    }

                    AnonymousClass1(PluginType pluginType) {
                        this.f4499a = pluginType;
                    }

                    public void onSuccess(String str) {
                        this.f4499a.preload();
                        Observable<Integer> loadShortVideoRes = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).loadShortVideoRes();
                        final long j = j;
                        final String str2 = str;
                        final int i = i;
                        loadShortVideoRes.subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$5$1$J1UjXUiYDg15ryyUuCvqx3Bzxho
                            public final void accept(Object obj) {
                                LinkInRoomAudioWidget.AnonymousClass5.AnonymousClass1.this.a(j, str2, i, (Integer) obj);
                            }
                        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.-$$Lambda$LinkInRoomAudioWidget$5$1$EQas5IC3sDu3PNlIE86DGBwqFr0
                            public final void accept(Object obj) {
                                LinkInRoomAudioWidget.AnonymousClass5.AnonymousClass1.a((Throwable) obj);
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public /* synthetic */ void a(long j, String str, int i, Integer num) throws Exception {
                        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).init();
                        LinkInRoomAudioWidget.this.e.a(j, str, i);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static /* synthetic */ void a(Throwable th) throws Exception {
                        Logger.e(th.getMessage());
                    }
                }
            }, new String[]{"android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE"});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if ("SO-04J".equals(r.a())) {
            activity2.recreate();
        }
    }

    private void w() {
        if (this.o && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_talk_room_admin_allowed_flag", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a("live_chat", ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ev.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            this.dataCenter.a("data_talk_room_admin_allowed_flag", false);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public void l() {
        List e = this.g.e();
        if (e != null) {
            this.A = e.size();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public int m() {
        return this.A;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public void a(AudioTalkApplyDialogFragment.b bVar) {
        this.G = (AudioTalkApplyDialogFragment.b) ZeusTransformUtils.wrapperContextForParams(bVar, AudioTalkApplyDialogFragment.b.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService
    public void n() {
        this.G = null;
    }

    public boolean o() {
        p pVar = this.e;
        if (pVar != null) {
            return pVar.o_();
        }
        return false;
    }
}
