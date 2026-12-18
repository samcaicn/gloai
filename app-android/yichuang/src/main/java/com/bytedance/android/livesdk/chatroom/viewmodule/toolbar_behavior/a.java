package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.l;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.v;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.ba;
import com.bytedance.android.livesdk.chatroom.event.o;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastStatus;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarMoreSecondRedDotManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.am;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ao;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ap;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.y;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.config.LiveAnchorResolution;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowHelper;
import com.bytedance.android.livesdk.message.model.ak;
import com.bytedance.android.livesdk.message.model.eq;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.popup.b;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.utils.ab;
import com.bytedance.android.livesdk.utils.bf;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.commerce.ICommerceEntranceData;
import com.bytedance.android.livesdkapi.commerce.event.ShowBubbleEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.BroadcastRecordTipConfig;
import com.bytedance.android.livesdkapi.model.RecreationItem;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* compiled from: AbsToolbarMoreBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a implements Observer<d>, n.c, ILiveRecordService.RecordStatusChangeListener, g {
    private boolean A;
    private Disposable B;
    private c C;
    private c D;
    private c E;
    private c F;
    private c G;
    private c H;
    private c I;
    private c J;
    private c K;
    private boolean L;
    private ToolbarMiniAppBehavior M;
    private ToolbarTransformWidgetBehavior N;
    private ToolbarAnchorResolutionBehavior O;
    private c P;
    private c Q;
    private LiveMode R;
    private bf S;
    private ToolbarRoomIntroBehavior T;
    protected List<ToolbarButton> a;
    protected List<ToolbarButton> b;
    protected com.bytedance.ies.sdk.widgets.a c;
    protected Dialog d;
    protected View e;
    protected boolean f;
    protected boolean g;
    protected Context h;
    private LiveCircleProgressView i;
    private LiveMode j;
    private boolean k;
    private LiveMode l;
    private View m;
    private b n;
    private CompositeDisposable o;
    private boolean p;
    private boolean q;
    private RecreationItem r;
    private RecreationItem s;
    private r t;
    private ai u;
    private com.ss.ugc.live.b.a.c_.d v;
    private Room w;
    private eq x;
    private Disposable y;
    private boolean z;

    private boolean q() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public a(Context context, com.bytedance.ies.sdk.widgets.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.p = false;
        this.q = false;
        this.z = false;
        this.L = false;
        this.S = new bf(false);
        this.h = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.c = aVar;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        this.c = aVar;
        this.R = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
        this.m = view;
        this.e = view.findViewById(ZeusTransformUtils.mapRes(R.id.view_red_dot, "id", "view_red_dot"));
        this.i = (LiveCircleProgressView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.progress, "id", "progress")), LiveCircleProgressView.class, "com.byted.broadcast.lite");
        this.p = true;
        this.c = aVar;
        Dialog dialog = this.d;
        if (dialog != null) {
            ((ab) ZeusTransformUtils.preCheckCast(dialog, ab.class, "com.byted.broadcast.lite")).a(this.c);
        }
        this.o = new CompositeDisposable();
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.j = room.getStreamType();
        this.w = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.k = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        d();
        aVar.a("cmd_toolbar_click_filter", this);
        aVar.a("cmd_dismiss_anchor_more_dialog", this);
        aVar.a("cmd_show_audio_close_tips", this);
        aVar.a("cmd_show_aud_backtrack_finished_popup", this);
        this.l = (LiveMode) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (this.k) {
            com.bytedance.android.livesdk.s.a.a.b("START_BROAD_TIMES", com.bytedance.android.livesdk.s.a.a.a("START_BROAD_TIMES", 0) + 1);
        }
        g();
        if (P() || Q() || R() || S()) {
            this.a.clear();
            this.a.addAll(h.k().f().d(aVar));
        } else {
            h.k().e().b(aVar, this.a);
        }
        if (this.a.indexOf(ToolbarButton.DOU_PLUS_PROMOTE_AUDIENCE) != -1) {
            aVar.a("data_dou_plus_share_entry_enable", false);
        }
        c();
        this.o.add(((v) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().i().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), v.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$jqro5vrIkRzRS9OPTvkQCuAnZgU
            public final void accept(Object obj) {
                a.this.a((l) obj);
            }
        }));
        if (!this.k) {
            h.k().e().d(aVar, this.b);
            k();
        }
        f();
        am.a().a(h());
        if (this.k && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            ToolbarMoreSecondRedDotManager.a.a().a(i());
        }
        if (this.k && ZeusTransformUtils.instanceOf(this.h, FragmentActivity.class)) {
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eU.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Disposable a = ((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$rOpgFr0l6Myx9T8PRp3q-uezcQQ
                    public final void accept(Object obj) {
                        a.this.w((Long) obj);
                    }
                });
                Disposable a2 = ((ac) ZeusTransformUtils.preCheckCast(Single.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$VrxKwb0Aw-CeLTIkcjG8hM0wYek
                    public final void accept(Object obj) {
                        a.this.v((Long) obj);
                    }
                });
                this.o.add(a);
                this.o.add(a2);
            } else if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dG.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dS.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$826SWjy02N1Qfsgf-X0F_iLwUQU
                    public final void accept(Object obj) {
                        a.this.u((Long) obj);
                    }
                }));
            } else if (com.bytedance.android.livesdk.utils.b.h()) {
                this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$mtEwdcL4kdhVoFUbxIGQ1o6NVyY
                    public final void accept(Object obj) {
                        a.this.t((Long) obj);
                    }
                }));
            } else if (((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_room_audio_comment_anchor_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ci.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.w.getRoomAuthStatus().enableAudioComment != 2) {
                this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$6a60MackyKDSQjbrLeu_vVshI4k
                    public final void accept(Object obj) {
                        a.this.s((Long) obj);
                    }
                }));
            } else if (D() && com.bytedance.android.livesdk.chatroom.record.h.a(this.k, room)) {
                this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(((BroadcastRecordTipConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.BROADCAST_RECORD_TIP_CONFIG.getValue(), BroadcastRecordTipConfig.class, "com.byted.broadcast.lite")).recordPopupTime, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$n_I8R3a4MAwkjpHuiEV5gt3rAgg
                    public final void accept(Object obj) {
                        a.this.r((Long) obj);
                    }
                }));
            } else if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ADMIN_BARRAGE_WEAKEN.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fx.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(90L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$Kq279f4Fifz8lHVQiYrhJFdx30U
                    public final void accept(Object obj) {
                        a.this.q((Long) obj);
                    }
                }));
            }
        } else if (!this.k) {
            if (com.bytedance.android.livesdk.chatroom.record.h.a(false, room)) {
                if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.D.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$pg2qtGxdwISxOUBvfA9jNdX4hvU
                        public final void accept(Object obj) {
                            a.this.p((Long) obj);
                        }
                    }));
                } else if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.F.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$rnchTl6fCRvqxoqj6JGLfhRXCHw
                        public final void accept(Object obj) {
                            a.this.o((Long) obj);
                        }
                    }));
                }
            } else if (VideoFloatWindowHelper.a.b()) {
                this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(0L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$LeL8Gs-h112X056GDsbOG-DyBR4
                    public final void accept(Object obj) {
                        a.this.n((Long) obj);
                    }
                }));
            }
        }
        this.L = false;
        h.k().j().addRecordStatsChangeListener(this);
        if (this.k) {
            if ((TTLiveService.getLiveService() != null && ((ILiveMiniAppService) ZeusTransformUtils.preCheckCast(e.a(ILiveMiniAppService.class), ILiveMiniAppService.class, "com.byted.broadcast.lite")).supportMiniApp()) && ((ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(aVar.b("data_live_mini_app_commerce_status", new ToolbarBroadcastStatus()), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite")).getB()) {
                z = true;
            }
            com.bytedance.android.livesdk.commerce.c.a(this.w);
            if (z) {
                if (this.M == null) {
                    ToolbarMiniAppBehavior toolbarMiniAppBehavior = new ToolbarMiniAppBehavior(this.h);
                    this.M = toolbarMiniAppBehavior;
                    toolbarMiniAppBehavior.a(true);
                }
                al.b().a(ToolbarButton.MINI_APP, this.M);
            }
            if (LiveAdUtils.a(this.R)) {
                if (this.N == null) {
                    this.N = new ToolbarTransformWidgetBehavior(this.h, true);
                }
                al.b().a(ToolbarButton.TRANSFORM_WIDGET_MORE, this.N);
            }
            if (this.R == LiveMode.VIDEO && ((LiveAnchorResolution) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ANCHOR_CLARITY_DICT.getValue(), LiveAnchorResolution.class, "com.byted.broadcast.lite")).getLive_anchor_clarity_open()) {
                if (this.O == null) {
                    this.O = new ToolbarAnchorResolutionBehavior();
                }
                al.b().a(ToolbarButton.IN_ROOM_RESOLUTION.extended(), this.O);
            }
            if (this.T == null) {
                this.T = new ToolbarRoomIntroBehavior(this.w);
            }
            al.b().a(ToolbarButton.ROOM_INTRO, this.T);
        }
        aVar.a("data_live_mini_app_commerce_status", this, true);
        aVar.a("data_has_interact_more", this);
        aVar.a("data_interact_dot_show", this);
        aVar.a("data_user_in_room", this);
        aVar.a("data_backtrack_progress_changed", this);
        aVar.a("data_backtrack_state_changed", this);
        aVar.a("cmd_anchor_backtrack_tip", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(l lVar) throws Exception {
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Long l) throws Exception {
        O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Long l) throws Exception {
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(Long l) throws Exception {
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(Long l) throws Exception {
        y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(Long l) throws Exception {
        d(this.h.getString(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_online_tips, "string", "ttlive_audio_comment_online_tips")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Long l) throws Exception {
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(Long l) throws Exception {
        F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(Long l) throws Exception {
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(Long l) throws Exception {
        t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Long l) throws Exception {
        K();
    }

    private void c() {
        n();
        o();
        b();
    }

    private void d() {
        LiveCircleProgressView liveCircleProgressView = this.i;
        if (liveCircleProgressView != null) {
            liveCircleProgressView.setProgressColor(-1);
            this.i.setCircleWidth(an.a(2.0f));
            this.i.setBgCircleWidth(an.a(2.0f));
            this.i.setBgCircleColor(1308622847);
            this.i.setMaxProgress(100);
        }
    }

    private void a(boolean z, int i) {
        LiveCircleProgressView liveCircleProgressView = this.i;
        if (liveCircleProgressView != null) {
            if (z) {
                liveCircleProgressView.setVisibility(0);
                this.i.setProgress(i);
            } else {
                liveCircleProgressView.setVisibility(8);
            }
            this.S.a("DOT_SWITCH_TAG_PROGRESS", !z);
            e();
        }
    }

    private void e() {
        if (this.e != null) {
            if (this.S.a()) {
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
        }
    }

    public List<ToolbarButton> a() {
        return this.a;
    }

    private void f() {
        this.o.add(com.bytedance.android.livesdk.ak.a.a().a(ba.class).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$zpDHfU2VJEGANpHmxPvyCuizTCg
            public final void accept(Object obj) {
                a.this.a((ba) obj);
            }
        }, j.b()));
        this.o.add(com.bytedance.android.livesdk.ak.a.a().a(ShowBubbleEvent.class).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$F41uhu-RWQqBQlF4ckp8AIrMkgI
            public final void accept(Object obj) {
                a.this.a((ShowBubbleEvent) obj);
            }
        }, j.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ba baVar) throws Exception {
        L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ShowBubbleEvent showBubbleEvent) throws Exception {
        if (showBubbleEvent.getShow()) {
            L();
        }
    }

    private void g() {
        this.o.add(com.bytedance.android.livesdk.ak.a.a().a(ToolbarClearScreenEvent.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$bQUqrFpyoOJgjb0eMogClcSxP2Q
            public final void accept(Object obj) {
                a.this.a((ToolbarClearScreenEvent) obj);
            }
        }));
    }

    private List<String> h() {
        List<ToolbarButton> list = this.a;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList(this.a.size());
            Iterator<ToolbarButton> it = this.a.iterator();
            while (it.hasNext()) {
                arrayList.add(((ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite")).name());
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    private List<String> i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ap.FansGroup.name());
        return arrayList;
    }

    private void j() {
        RecreationItem a = ao.a(2L);
        this.r = a;
        if (a != null) {
            com.bytedance.android.live.core.b_.a.c("ToolbarMoreBehavior", "load drive");
            this.t = new r(this.r);
            al.b().a(ToolbarButton.DRIVE, this.t);
        }
        RecreationItem a2 = ao.a(1L);
        this.s = a2;
        if (a2 != null) {
            com.bytedance.android.live.core.b_.a.c("ToolbarMoreBehavior", "load turn table");
            this.u = new ai(this.s);
            al.b().a(ToolbarButton.TURNTABLE_V2, this.u);
            return;
        }
        y.a();
    }

    private void k() {
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.c.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.v = dVar;
        if (dVar != null) {
            dVar.a(MessageType.DRIVE_GIFT_MESSAGE.getIntType(), this);
            this.v.a(MessageType.TURN_TABLE_BURST_V2.getIntType(), this);
        }
        this.c.a("data_is_portrait", this);
        j();
        m();
        l();
    }

    private void l() {
        this.o.add(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.TobGoldBoxHelper.h.class).compose(j.a()).subscribe(new Consumer<com.bytedance.android.livesdk.TobGoldBoxHelper.h>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.a_.1
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((com.bytedance.android.livesdk.TobGoldBoxHelper.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.TobGoldBoxHelper.h.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.livesdk.TobGoldBoxHelper.h hVar) throws Exception {
                if (a.this.t == null || a.this.r == null || TextUtils.isEmpty(a.this.r.getSchemaUrl())) {
                    return;
                }
                a aVar = a.this;
                aVar.a(aVar.r.getSchemaUrl());
                a.this.t.a(a.this.r.getIconUrl());
                com.bytedance.android.livesdk.ao.b.bV.setValue(0L);
            }
        }, j.b()));
    }

    private void m() {
        eq eqVar;
        ai aiVar = this.u;
        if (aiVar == null || (eqVar = this.x) == null) {
            return;
        }
        aiVar.a(eqVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle(this.h, Uri.parse(new UrlBuilder(str).build()));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, ak.class) && bVar2.getIntType() == MessageType.DRIVE_GIFT_MESSAGE.getIntType()) {
            ak akVar = (ak) ZeusTransformUtils.preCheckCast(bVar2, ak.class, "com.byted.broadcast.lite");
            if (akVar.a().longValue() <= 0 || TextUtils.isEmpty(akVar.b())) {
                return;
            }
            a(akVar.b());
            com.bytedance.android.livesdk.ao.b.bV.setValue(akVar.a());
            com.bytedance.ies.sdk.widgets.a aVar = this.c;
            if (aVar != null) {
                o oVar = (o) ZeusTransformUtils.preCheckCast(aVar.b("cmd_gift_dialog_switch", (Object) null), o.class, "com.byted.broadcast.lite");
                if (oVar != null && oVar.a) {
                    this.z = true;
                } else {
                    b(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_drive_parked_in_garage, "string", "ttlive_drive_parked_in_garage")));
                }
            }
            r rVar = this.t;
            if (rVar != null) {
                rVar.a((ak) ZeusTransformUtils.preCheckCast(bVar2, ak.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, eq.class) && bVar2.getIntType() == MessageType.TURN_TABLE_BURST_V2.getIntType()) {
            a((eq) ZeusTransformUtils.preCheckCast(bVar2, eq.class, "com.byted.broadcast.lite"));
        }
    }

    private void b(String str) {
        if (TextUtils.isEmpty(str) || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.bW.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        c(str);
        com.bytedance.android.livesdk.ao.b.bW.setValue(true);
    }

    private void a(eq eqVar) {
        ai aiVar = this.u;
        if (aiVar != null) {
            aiVar.a(eqVar);
        }
        this.x = eqVar;
        Disposable disposable = this.y;
        if (disposable != null && !disposable.isDisposed()) {
            this.y.dispose();
        }
        this.y = com.bytedance.android.livesdk.utils.c.b.a(1L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.a_.2
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public void a(Long l) throws Exception {
                if (a.this.x != null) {
                    a.this.x.a(a.this.x.a() - 1);
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
        h.k().j().removeRecordStatsChangeListener(this);
        Dialog dialog = this.d;
        if (dialog != null) {
            dialog.dismiss();
        }
        aVar.a(this);
        CompositeDisposable compositeDisposable = this.o;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        com.ss.ugc.live.b.a.c_.d dVar = this.v;
        if (dVar != null) {
            dVar.a(this);
        }
        a(false);
        Disposable disposable = this.y;
        if (disposable != null && !disposable.isDisposed()) {
            this.y.dispose();
        }
        this.x = null;
        this.z = false;
        if (P() || Q() || R()) {
            al.b().b(ToolbarButton.MINI_APP, this.M);
            al.b().b(ToolbarButton.TRANSFORM_WIDGET_MORE, this.N);
        }
        ToolbarMiniAppBehavior toolbarMiniAppBehavior = this.M;
        if (toolbarMiniAppBehavior != null) {
            toolbarMiniAppBehavior.a();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!Lists.isEmpty(this.a)) {
            this.q = true;
            Dialog dialog = this.d;
            if (dialog != null) {
                dialog.show();
            }
            s();
            N();
            C();
        }
        HashMap hashMap = new HashMap();
        if (this.k) {
            hashMap.put("notice_type", this.e.getVisibility() == 0 ? "red_dot" : "");
            com.bytedance.android.livesdk.log.h.a().a("anchor_more_function_click", hashMap, new Object[]{new s().a("live_take_detail").b("live_take"), new com.bytedance.android.livesdk.log.model.v(), Room.class});
        } else {
            ICommerceEntranceData iCommerceEntranceData = (ICommerceEntranceData) ZeusTransformUtils.preCheckCast(this.c.e("cmd_douyin_commerce_ready"), ICommerceEntranceData.class, "com.byted.broadcast.lite");
            String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            if (iCommerceEntranceData != null) {
                hashMap.put("is_cart_show", iCommerceEntranceData.isShowEntrance() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            } else {
                hashMap.put("is_cart_show", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            }
            if (!((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_more_dialog_is_show_interact_more", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("is_connection_button", str);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_click_more_function_button", hashMap, new Object[]{new s(), Room.class});
        }
        if (this.k && !Lists.isEmpty(this.a) && this.a.contains(ToolbarButton.MINI_APP)) {
            HashMap hashMap2 = new HashMap();
            Room room = this.w;
            if (room != null) {
                hashMap2.put("anchor_id", room.getOwnerUserId());
                hashMap2.put(DefaultLivePlayerActivity.ROOM_ID, this.w.getIdStr());
            }
            hashMap2.put("_param_live_platform", "live");
            hashMap2.put("live_status_type", "live_on");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_mp_anchor_show", hashMap2, new Object[0]);
        }
    }

    public void a(d dVar) {
        if (dVar != null) {
            if ("cmd_toolbar_click_filter".equals(dVar.a()) || "data_has_interact_more".equals(dVar.a()) || "data_interact_dot_show".equals(dVar.a())) {
                b();
                return;
            }
            if ("data_user_in_room".equals(dVar.a())) {
                com.bytedance.android.live.base.model.user.h hVar = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
                if (!this.k && hVar != null && hVar.getUserAttr() != null) {
                    hVar.getUserAttr().b();
                    this.a.remove(ToolbarButton.MANAGE);
                }
                n();
                o();
                return;
            }
            if ("cmd_dismiss_dialog_end".equals(dVar.a()) || "cmd_dismiss_anchor_more_dialog".equals(dVar.a())) {
                Dialog dialog = this.d;
                if (dialog != null) {
                    dialog.dismiss();
                    return;
                }
                return;
            }
            if ("data_live_mini_app_commerce_status".equals(dVar.a())) {
                ToolbarBroadcastStatus toolbarBroadcastStatus = (ToolbarBroadcastStatus) ZeusTransformUtils.preCheckCast(dVar.b(), ToolbarBroadcastStatus.class, "com.byted.broadcast.lite");
                if (toolbarBroadcastStatus != null) {
                    if (toolbarBroadcastStatus.g() == 0) {
                        this.a.remove(ToolbarButton.COMMERCE_MORE);
                    } else {
                        this.a.add(ToolbarButton.COMMERCE_MORE);
                    }
                    if (toolbarBroadcastStatus.e() == 0) {
                        this.a.remove(ToolbarButton.MINI_APP);
                    } else if (!this.a.contains(ToolbarButton.MINI_APP)) {
                        this.a.add(ToolbarButton.MINI_APP);
                    }
                    if (toolbarBroadcastStatus.c() == 0 && LiveAdUtils.a(this.R)) {
                        this.a.remove(ToolbarButton.TRANSFORM_WIDGET_MORE);
                        return;
                    } else {
                        if (this.a.contains(ToolbarButton.TRANSFORM_WIDGET_MORE) || !LiveAdUtils.a(this.R)) {
                            return;
                        }
                        this.a.add(ToolbarButton.TRANSFORM_WIDGET_MORE);
                        return;
                    }
                }
                return;
            }
            if ("cmd_show_audio_close_tips".equals(dVar.a())) {
                this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$tYLgjLbLwCzne1VPWXy8dilUgdw
                    public final void accept(Object obj) {
                        a.this.m((Long) obj);
                    }
                }));
                return;
            }
            if ("cmd_anchor_backtrack_tip".equals(dVar.a())) {
                com.bytedance.android.livesdk.chatroom.backtrack.g gVar = (com.bytedance.android.livesdk.chatroom.backtrack.g) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.backtrack.g.class, "com.byted.broadcast.lite");
                if (gVar != null) {
                    e(gVar.a());
                    return;
                }
                return;
            }
            if ("data_backtrack_state_changed".equals(dVar.a())) {
                a(false, 0);
                return;
            }
            if ("data_backtrack_progress_changed".equals(dVar.a())) {
                com.bytedance.android.livesdk.chatroom.backtrack.e eVar = (com.bytedance.android.livesdk.chatroom.backtrack.e) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.chatroom.backtrack.e.class, "com.byted.broadcast.lite");
                if (eVar != null) {
                    a(true, eVar.a());
                    return;
                }
                return;
            }
            if ("cmd_show_aud_backtrack_finished_popup".equals(dVar.a())) {
                v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(Long l) throws Exception {
        d(this.h.getString(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_close_tips, "string", "ttlive_audio_comment_close_tips")));
    }

    private void n() {
        if (!this.k && ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.a.remove(ToolbarButton.REVOKE_AUTH);
            f user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
            if (user.d() && user.e()) {
                this.a.add(ToolbarButton.REVOKE_AUTH);
            }
        }
    }

    private void o() {
        if (!this.k && ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.a.remove(ToolbarButton.MESSAGE_BOX);
            if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                int indexOf = this.a.indexOf(ToolbarButton.RECHARGE_RECORD);
                if (indexOf >= 0) {
                    this.a.add(indexOf, ToolbarButton.MESSAGE_BOX);
                } else {
                    this.a.add(ToolbarButton.MESSAGE_BOX);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        IToolbarBubbleManager iToolbarBubbleManager;
        Context context;
        View view;
        if (this.m == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class)) {
            this.m.setVisibility(((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l.class, "com.byted.broadcast.lite")).a());
        }
        if (ZeusTransformUtils.instanceOf(aVar, IconBubbleCommand.class)) {
            IconBubbleCommand iconBubbleCommand = (IconBubbleCommand) ZeusTransformUtils.preCheckCast(aVar, IconBubbleCommand.class, "com.byted.broadcast.lite");
            RoomContext a = RoomContext.b.a(this.c, 0L);
            if (a == null || (iToolbarBubbleManager = (IToolbarBubbleManager) ZeusTransformUtils.preCheckCast(a.x().c(), IToolbarBubbleManager.class, "com.byted.broadcast.lite")) == null || (context = this.h) == null || (view = this.m) == null) {
                return;
            }
            iToolbarBubbleManager.a(iconBubbleCommand, new ToolbarBubble(context, view), new Function0() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$jClP-ofq1ZV0iQdwP6PPmPzovQw
                public final Object invoke() {
                    Object U;
                    U = a.this.U();
                    return U;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object U() {
        onClick(this.m);
        return kotlin.ab.a;
    }

    public void b() {
        this.f = false;
        if (r()) {
            a(0);
            return;
        }
        if ((this.j == LiveMode.VIDEO || this.j == LiveMode.AUDIO) && (q() || p())) {
            if (this.L) {
                return;
            }
            this.f = true;
            a(0);
            return;
        }
        if (this.k && (com.bytedance.android.livesdk.utils.b.f() || com.bytedance.android.livesdk.utils.b.g())) {
            a(0);
            return;
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        boolean z = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.dK.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ToolbarMoreSecondRedDotManager.a.a().a(ap.FansGroup.name());
        if ((this.g && !this.L) || z) {
            a(0);
            return;
        }
        if (this.k && !this.L && ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_room_audio_comment_anchor_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cf.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cg.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue())) {
            a(0);
            return;
        }
        if (com.bytedance.android.livesdk.chatroom.record.h.b(this.k, this.w) && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.G.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(0);
            return;
        }
        if (!this.k && VideoFloatWindowHelper.a.d() && !this.L) {
            a(0);
            return;
        }
        com.bytedance.android.livesdk.w.a a = com.bytedance.android.livesdk.w.b.a.a();
        if (!this.k && a != null && a.c()) {
            a(0);
        } else {
            a(8);
        }
    }

    public void a(int i) {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (this.L) {
            view.setVisibility(8);
        }
        if (i == 0) {
            this.S.a("DOT_SWITCH_TAG_NORMAL", true);
        } else if (!this.g && !this.f) {
            this.S.a("DOT_SWITCH_TAG_NORMAL", false);
        }
        e();
    }

    private boolean p() {
        return am.a().b();
    }

    private boolean r() {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        if (aVar != null) {
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_has_interact_more", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_interact_dot_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            if (booleanValue && !booleanValue2) {
                return true;
            }
        }
        return false;
    }

    private void c(String str) {
        a(false);
        if (this.n == null) {
            b c = ((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).a(ZeusTransformUtils.mapRes(R.layout.ttlive_layout_turn_table_bubble_tip, "layout", "ttlive_layout_turn_table_bubble_tip")), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).a(new PopupWindow.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$RAiifNktP0_15fgFNLlZoce4lY8
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    a.this.T();
                }
            }), c.class, "com.byted.broadcast.lite")).c();
            this.n = c;
            c.g().setOnClickListener(this);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(this.n.g().findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(str);
        this.n.a(this.m, 1, 0, 0, an.a(-4.0f));
        long a = ao.a();
        if (a <= 0) {
            a = 5000;
        }
        this.B = Observable.timer(a, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$hbMqGlsFdq_g3tkN_CfB-kbal8I
            public final void accept(Object obj) {
                a.this.l((Long) obj);
            }
        }, j.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T() {
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(Long l) throws Exception {
        a(true);
    }

    private void a(boolean z) {
        Disposable disposable = this.B;
        if (disposable != null && !disposable.isDisposed()) {
            this.B.dispose();
        }
        b bVar = this.n;
        if (bVar == null || !bVar.i()) {
            return;
        }
        this.n.j();
    }

    private void s() {
        b bVar = this.n;
        if (bVar == null || !bVar.i()) {
            return;
        }
        this.n.j();
    }

    private void t() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.F.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.p) {
            com.bytedance.android.livesdk.ao.b.F.setValue(false);
            this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$NZ6RayEi46Bf5H0LvdG8XNRL8lY
                public final void accept(Object obj) {
                    a.this.k((Long) obj);
                }
            }));
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_audience_record_tip, "layout", "ttlive_view_audience_record_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$Uu-kRHjgENN9BRMSvmp4WFpmb0E
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.j(view);
                }
            });
            c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            this.Q = cVar;
            cVar.a(this.m, 1, 1, an.a(80.0f), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(Long l) throws Exception {
        u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(View view) {
        s();
    }

    private void u() {
        c cVar = this.Q;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.Q.j();
    }

    private void v() {
        if (this.p) {
            this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$bFzKlXUi-S4-kNUrOJ2g82AYLv4
                public final void accept(Object obj) {
                    a.this.j((Long) obj);
                }
            }));
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_audience_backtrace_tip, "layout", "ttlive_view_audience_backtrace_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$RR4yes7xSNL4zelYq6SUMJnu0A8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.i(view);
                }
            });
            c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            this.P = cVar;
            cVar.a(this.m, 1, 1, an.a(80.0f), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Long l) throws Exception {
        w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(View view) {
        s();
    }

    private void w() {
        c cVar = this.P;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.P.j();
    }

    private void x() {
        if (this.p) {
            com.bytedance.android.livesdk.ao.b.dS.setValue(false);
            this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$qtiv-Tu_gzUesLCvfahjBwbjTQI
                public final void accept(Object obj) {
                    a.this.i((Long) obj);
                }
            }));
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_record_tip, "layout", "ttlive_view_record_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$Vdo99ptQimHMh4qrRIO5k6WSjhw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.h(view);
                }
            });
            ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_publish_live_record_tip, "string", "ttlive_publish_live_record_tip"));
            this.D = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            if (((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.D.a(this.m, 1, 1, an.a(80.0f), 0);
            } else {
                this.D.a(this.m, 2, 1, an.a(80.0f), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Long l) throws Exception {
        B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        s();
    }

    private void d(String str) {
        if (this.w.getRoomAuthStatus().enableAudioComment == 2 || !this.p) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.ci.setValue(true);
        this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$KD3mmREqVlgzzVzwc9QPX9NgJyE
            public final void accept(Object obj) {
                a.this.h((Long) obj);
            }
        }));
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_audio_comment_broadcast_tip, "layout", "ttlive_view_audio_comment_broadcast_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(str);
        c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
        this.I = cVar;
        cVar.a(this.m, 1, 4, an.a(2.0f), an.a(-4.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Long l) throws Exception {
        C();
    }

    private void y() {
        if (this.p) {
            com.bytedance.android.livesdk.utils.b.i();
            this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$2fOqIPQpzZC6KV7ap-2ggIEHY30
                public final void accept(Object obj) {
                    a.this.g((Long) obj);
                }
            }));
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_toolbar_more_tip, "layout", "ttlive_layout_toolbar_more_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_anchor_backtrack_guide_tip_room, "string", "ttlive_anchor_backtrack_guide_tip_room"));
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$LJahoRIXmYr95_FcUjQ6T9wbO5E
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.g(view);
                }
            });
            c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            this.E = cVar;
            cVar.a(this.m, 1, 1, an.a(42.0f), an.a(-4.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(Long l) throws Exception {
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(View view) {
        z();
    }

    private void z() {
        c cVar = this.E;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.E.j();
    }

    private void e(String str) {
        this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$nhKuB7b559wWwQmyVkHNroagubs
            public final void accept(Object obj) {
                a.this.f((Long) obj);
            }
        }));
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_toolbar_more_tip, "layout", "ttlive_layout_toolbar_more_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(str);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$kmvBYMiDmRHdcn084NYWcPljGMY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.f(view);
            }
        });
        c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
        this.F = cVar;
        cVar.a(this.m, 1, 1, an.a(42.0f), an.a(-4.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(Long l) throws Exception {
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(View view) {
        z();
    }

    private void A() {
        c cVar = this.F;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.F.j();
    }

    private void B() {
        c cVar = this.D;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.D.j();
    }

    private void C() {
        c cVar = this.I;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.I.j();
    }

    private boolean D() {
        return this.k && this.R != LiveMode.SCREEN_RECORD && com.bytedance.android.livesdk.s.a.a.a("START_BROAD_TIMES", 0) >= 4 && !com.bytedance.android.livesdk.s.a.a.a("broadcast_has_used_record", false) && com.bytedance.android.livesdk.s.a.a.a("broadcast_enable_record_tip", true);
    }

    private void E() {
        com.bytedance.ies.sdk.widgets.a aVar = this.c;
        boolean booleanValue = aVar != null ? ((Boolean) ZeusTransformUtils.preCheckCast(aVar.b("data_hiboard_showing", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false;
        if (!com.bytedance.android.livesdk.s.a.a.a("broadcast_enable_record_tip", true) || com.bytedance.android.livesdk.s.a.a.a("broadcast_has_used_record", false) || !this.p || booleanValue) {
            return;
        }
        com.bytedance.android.livesdk.s.a.a.b("broadcast_enable_record_tip", false);
        this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$HRcenn3h2EbUMOuoFdjSiMpxqG8
            public final void accept(Object obj) {
                a.this.e((Long) obj);
            }
        }));
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_record_recommend_tip, "layout", "ttlive_view_record_recommend_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$vWFyLT8Uwrv59bUJnEqQ0Ym0dlM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.e(view);
            }
        });
        c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
        this.G = cVar;
        cVar.a(this.m, 1, 1, an.a(80.0f), an.a(-4.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Long l) throws Exception {
        G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(View view) {
        G();
    }

    private void F() {
        if (this.p) {
            com.bytedance.android.livesdk.ao.b.fx.setValue(true);
            com.bytedance.android.livesdk.ao.b.dr.setValue(true);
            this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$Sh-pafdwHhVDDaL-sK7_dgaGfzI
                public final void accept(Object obj) {
                    a.this.d((Long) obj);
                }
            }));
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_audio_comment_broadcast_tip, "layout", "ttlive_view_audio_comment_broadcast_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_admin_barrage_hint, "string", "ttlive_broadcast_admin_barrage_hint")));
            c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            this.J = cVar;
            cVar.a(this.m, 1, 4, an.a(2.0f), an.a(-4.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Long l) throws Exception {
        J();
    }

    private void G() {
        c cVar = this.G;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.G.j();
    }

    private void H() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.D.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && this.p) {
            com.bytedance.android.livesdk.ao.b.D.setValue(false);
            com.bytedance.android.livesdk.ao.b.F.setValue(false);
            this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$qnuz9gLX3tg-TsibUueyHb0-rC4
                public final void accept(Object obj) {
                    a.this.c((Long) obj);
                }
            }));
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_record_tip, "layout", "ttlive_view_record_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$ozUYhNuguuqvj8xbDhc6qfy2OoA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.d(view);
                }
            });
            c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            this.C = cVar;
            cVar.a(this.m, 1, 1, an.a(80.0f), an.a(-4.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Long l) throws Exception {
        N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(View view) {
        s();
    }

    private void I() {
        c cVar = this.K;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.K.j();
    }

    private void J() {
        c cVar = this.J;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.J.j();
    }

    private void K() {
        if (VideoFloatWindowHelper.a.b() && this.p) {
            VideoFloatWindowHelper.a.c();
            this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$zBqJe-lJzHofs8jJD2aApa2HG7U
                public final void accept(Object obj) {
                    a.this.b((Long) obj);
                }
            }));
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_float_window_tip, "layout", "ttlive_view_float_window_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$3Lm1CbI5-auem6wHX24Bpv2Er18
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.c(view);
                }
            });
            c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
            this.K = cVar;
            cVar.a(this.m, 1, 1, an.a(40.0f), an.a(-4.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Long l) throws Exception {
        I();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        s();
    }

    private void L() {
        String id = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId();
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveAdUtils.a(id).getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        LiveAdUtils.a(id).setValue(true);
        this.o.add(((ac) ZeusTransformUtils.preCheckCast(Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(this.h, FragmentActivity.class, "com.byted.broadcast.lite"))), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$vsdDGkIF_JbBwcu6N7ugwww0pcs
            public final void accept(Object obj) {
                a.this.a((Long) obj);
            }
        }));
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_view_transform_widget_tip, "layout", "ttlive_view_transform_widget_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_transform_widget_tip, "string", "ttlive_transform_widget_tip"));
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$ZVy5tRyPcKqfTgXRicwCTjpXubc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.b(view);
            }
        });
        this.H = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        M();
    }

    private void M() {
        c cVar = this.H;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.H.j();
    }

    private void N() {
        c cVar = this.C;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.C.j();
    }

    private void O() {
        s();
        Context context = this.h;
        if (context == null) {
            return;
        }
        String string = context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_pause_popup_hint, "string", "ttlive_broadcast_pause_popup_hint"));
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.h), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_hash_tag_tip, "layout", "ttlive_layout_hash_tag_tip"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite")).setText(string);
        inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$a$N6KbEEMF1pIhj4faukuoeTAaq0U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(view);
            }
        });
        b c = ((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b(this.h).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c();
        this.n = c;
        c.a(this.m, 1, 1, an.a(42.0f), an.a(-14.0f));
        com.bytedance.android.livesdk.ao.b.eU.setValue(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ToolbarClearScreenEvent toolbarClearScreenEvent) {
        if (toolbarClearScreenEvent.getA()) {
            this.A = true;
        } else {
            this.A = false;
        }
    }

    private boolean P() {
        return this.k && this.l == LiveMode.VIDEO;
    }

    private boolean Q() {
        return this.k && this.l == LiveMode.AUDIO;
    }

    private boolean R() {
        return this.k && this.l == LiveMode.SCREEN_RECORD;
    }

    private boolean S() {
        return this.k && this.l == LiveMode.THIRD_PARTY;
    }

    public void onChange(ILiveRecordService.RecordStatus recordStatus) {
        if (recordStatus == ILiveRecordService.RecordStatus.RECORDING) {
            this.L = true;
            this.S.a("DOT_SWITCH_TAG_NORMAL", false);
            a(8);
        } else {
            this.L = false;
            b();
        }
    }
}
