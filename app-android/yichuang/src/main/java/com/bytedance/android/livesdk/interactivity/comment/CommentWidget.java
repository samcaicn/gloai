package com.bytedance.android.livesdk.interactivity.comment;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.event.e;
import com.bytedance.android.live.browser.jsbridge.event.h;
import com.bytedance.android.live.browser.jsbridge.event.r;
import com.bytedance.android.live.browser.jsbridge.event.u;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.profit.privilege.model.PrivilegeBarrageResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.api.IExchangeResultListener;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ad.f;
import com.bytedance.android.livesdk.chatroom.event.AudioCommentFailureClickEvent;
import com.bytedance.android.livesdk.chatroom.event.MockChatMessageEvent;
import com.bytedance.android.livesdk.chatroom.event.ToolbarLandscapeBlockEvent;
import com.bytedance.android.livesdk.chatroom.event.av;
import com.bytedance.android.livesdk.chatroom.event.bh;
import com.bytedance.android.livesdk.chatroom.model.Barrage;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.interactivity.api.comment.ICommentWidget;
import com.bytedance.android.livesdk.interactivity.api.comment.c.a;
import com.bytedance.android.livesdk.interactivity.api.comment.event.CommentEventUtils;
import com.bytedance.android.livesdk.interactivity.api.comment.event.c;
import com.bytedance.android.livesdk.interactivity.comment.a;
import com.bytedance.android.livesdk.interactivity.comment.audio.LiveAudioResendDialog;
import com.bytedance.android.livesdk.interactivity.comment.view.CommentWidgetAnimator;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdk.message.model.dr;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.q.k;
import com.bytedance.android.livesdk.u.c.p;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.c.v;
import com.bytedance.android.livesdk.u.j;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdk.utils.w;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class CommentWidget extends ICommentWidget implements View.OnClickListener, Observer<d>, a.InterfaceC0150a {
    private static final int v = an.a(200.0f);
    private static final int w = an.a(128.0f);
    private String C;
    private bh.a D;
    private ImageView F;
    private View G;
    private CommentWidgetAnimator H;
    private TextView a;
    private View b;
    private ImageView c;
    private View d;
    private View e;
    private LottieAnimationView f;
    private View g;
    private boolean i;
    private Room j;
    private Activity k;
    private String l;
    private String m;
    private boolean n;
    private boolean p;
    private a q;
    private String r;
    private boolean s;
    private boolean t;
    private dr u;
    private boolean o = true;
    private int x = 0;
    private int y = 0;
    private Boolean z = false;
    private com.bytedance.android.livesdk.interactivity.api.comment.c.a A = null;
    private com.bytedance.android.livesdk.interactivity.api.comment.c.b B = new com.bytedance.android.livesdk.interactivity.api.comment.c.b();
    private CompositeDisposable E = new CompositeDisposable();
    private boolean I = false;
    private a.b J = new a.b() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.1
        @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a.b
        public void a(String str, boolean z, int i, boolean z2, String str2, Map<String, Object> map) {
            CommentWidget.this.a(str, z, i, z2, false, str2, false);
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a.b
        public void a(String str, long j, boolean z) {
            if (CommentWidget.this.o()) {
                CommentWidget.this.q.a(str, j, z);
            }
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a.b
        public void a(com.bytedance.android.livesdk.interactivity.api.comment.c.b bVar) {
            CommentWidget.a(CommentWidget.this, (com.bytedance.android.livesdk.interactivity.api.comment.c.a) null);
            CommentWidget.this.B = bVar;
        }
    };
    private Runnable K = new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.6
        @Override // java.lang.Runnable
        public void run() {
            if (CommentWidget.this.isViewValid()) {
                CommentWidget.this.dataCenter.a("cmd_show_recharge_dialog", new av(1, "live_detail"));
            }
        }
    };
    private a.InterfaceC0149a L = new a.InterfaceC0149a() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.7
        @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a.InterfaceC0149a
        public boolean b() {
            if (CommentWidget.this.dataCenter != null) {
                return ((Boolean) ZeusTransformUtils.preCheckCast(CommentWidget.this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
            return true;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a.InterfaceC0149a
        public void a() {
            CommentWidget.this.containerView.post(CommentWidget.this.K);
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.comment.c.a.InterfaceC0149a
        public void a(boolean z) {
            if (CommentWidget.this.dataCenter != null) {
                CommentWidget.this.dataCenter.a("data_pre_show_keyboard", Boolean.valueOf(z));
            }
        }
    };
    private bh M = null;
    private com.bytedance.android.livesdkapi.base.Observer<Integer> N = new com.bytedance.android.livesdkapi.base.Observer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$IP0C9cRWzlgb3lE3MMrc2zwOVt8
        public final void onChanged(Object obj) {
            CommentWidget.this.a((Integer) obj);
        }
    };

    private void a(String str) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    static /* synthetic */ com.bytedance.android.livesdk.interactivity.api.comment.c.a a(CommentWidget commentWidget, com.bytedance.android.livesdk.interactivity.api.comment.c.a aVar) {
        com.bytedance.android.livesdk.interactivity.api.comment.c.a aVar2 = (com.bytedance.android.livesdk.interactivity.api.comment.c.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.interactivity.api.comment.c.a.class, "com.byted.broadcast.lite");
        commentWidget.A = aVar2;
        return aVar2;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.p = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            if (room != null && !room.isMediaRoom() && !this.p) {
                return ZeusTransformUtils.mapRes(R.layout.ttlive_view_comment_input_land, "layout", "ttlive_view_comment_input_land");
            }
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_comment_input, "layout", "ttlive_view_comment_input");
    }

    public void a(Object... objArr) {
        this.i = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.j = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.p = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.m = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
        this.k = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.q = new a();
        com.bytedance.android.livesdk.ao.b.cl.setValue(Integer.valueOf(this.x));
        j();
        j.b().b("ttlive_comment", "CommentWidget onInit");
    }

    public void b(Object... objArr) {
        CommentWidgetAnimator commentWidgetAnimator;
        this.E.add(com.bytedance.android.livesdk.ak.a.a().a(bh.class).compose(getAutoUnbindTransformer()).subscribe(new Consumer<bh>() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.8
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((bh) ZeusTransformUtils.preCheckCast(obj, bh.class, "com.byted.broadcast.lite"));
            }

            public void a(bh bhVar) throws Exception {
                if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !CommentWidget.this.w()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_at_in_landscape_block_tip, "string", "ttlive_at_in_landscape_block_tip"));
                } else {
                    CommentWidget.this.a(bhVar);
                }
            }
        }));
        this.E.add(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.interactivity.a.a.a.class).compose(getAutoUnbindTransformer()).subscribe(new Consumer<com.bytedance.android.livesdk.interactivity.a.a.a>() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.9
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((com.bytedance.android.livesdk.interactivity.a.a.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.interactivity.a.a.a.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.livesdk.interactivity.a.a.a aVar) throws Exception {
                if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !CommentWidget.this.w()) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_at_in_landscape_block_tip, "string", "ttlive_at_in_landscape_block_tip"));
                } else {
                    CommentWidget.this.a(aVar);
                }
            }
        }));
        this.E.add(com.bytedance.android.livesdk.ak.a.a().a(AudioCommentFailureClickEvent.class).compose(getAutoUnbindTransformer()).subscribe(new Consumer<AudioCommentFailureClickEvent>() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.10
            public /* synthetic */ void accept(Object obj) throws Exception {
                a((AudioCommentFailureClickEvent) ZeusTransformUtils.preCheckCast(obj, AudioCommentFailureClickEvent.class, "com.byted.broadcast.lite"));
            }

            public void a(AudioCommentFailureClickEvent audioCommentFailureClickEvent) throws Exception {
                CommentWidget.this.a(audioCommentFailureClickEvent);
            }
        }));
        this.E.add(com.bytedance.android.livesdk.ak.a.a().a(MockChatMessageEvent.class).compose(getAutoUnbindTransformer()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$MhQbp02y_sI8Zrw89Ig_lAgjypY
            public final void accept(Object obj) {
                CommentWidget.this.a((MockChatMessageEvent) obj);
            }
        }));
        this.E.add(com.bytedance.android.livesdk.ak.a.a().a(h.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$LpS0pW9ylADTXW1lajdARLrQ0p4
            public final void accept(Object obj) {
                CommentWidget.this.a((h) obj);
            }
        }));
        this.E.add(com.bytedance.android.livesdk.ak.a.a().a(ToolbarLandscapeBlockEvent.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$TWmlmo1dpd_47USFlxxbZKlRp00
            public final void accept(Object obj) {
                CommentWidget.this.a((ToolbarLandscapeBlockEvent) obj);
            }
        }));
        if (this.j == null || this.contentView == null) {
            return;
        }
        this.i = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.j = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.p = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.m = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
        this.k = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.q.a2((a.InterfaceC0150a) this);
        this.dataCenter.a("cmd_do_send_message", this).a("data_screen_record_is_open", this).a("cmd_wanna_send_message", this).a("data_room_audio_comment_enable", this).a("data_link_state", this).b("data_keyboard_status", this).b("cmd_hide_other_toolbar", this).b("cmd_hide_in_douyin_commerce", this).a("cmd_widget_loaded", this);
        com.bytedance.android.live.liveinteract.api.a.a.a.a().b(this.N);
        if (this.p) {
            if (this.i) {
                this.d.setOnClickListener(this);
                this.d.setVisibility(0);
                UIUtils.setViewVisibility(this.b, 8);
            } else {
                View view = this.d;
                if (view != null) {
                    view.setVisibility(8);
                }
                UIUtils.setViewVisibility(this.b, 0);
            }
        } else {
            UIUtils.setViewVisibility(this.b, 0);
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (commentWidgetAnimator = this.H) != null) {
                commentWidgetAnimator.c();
            }
        }
        m();
        if (this.p) {
            if (this.b != null) {
                Room room = this.j;
                if (room != null && room.isD3Room()) {
                    this.b.setBackground(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_edit_message_d3, "drawable", "ttlive_bg_edit_message_d3")));
                } else {
                    this.b.setBackground(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_edit_message, "drawable", "ttlive_bg_edit_message")));
                }
            }
            this.a.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_comment_hint_text_color, "color", "ttlive_comment_hint_text_color")));
        } else {
            if (this.b != null) {
                Room room2 = this.j;
                if (room2 != null && room2.isD3Room()) {
                    this.b.setBackground(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_edit_message_d3, "drawable", "ttlive_bg_edit_message_d3")));
                } else {
                    this.b.setBackground(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_edit_message_land, "drawable", "ttlive_bg_edit_message_land")));
                }
            }
            this.a.setTextColor(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
        }
        k();
        if (!this.p) {
            UIUtils.updateLayoutMargin(this.containerView, an.a(0.0f), -3, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
            if (this.b != null) {
                Room room3 = this.j;
                if (room3 != null && room3.isD3Room()) {
                    this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_edit_message_d3, "drawable", "ttlive_bg_edit_message_d3"));
                } else if (!com.bytedance.android.livesdk.utils.b.b.a()) {
                    this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_edit_message_land_new_with_border, "drawable", "ttlive_bg_edit_message_land_new_with_border"));
                } else {
                    this.b.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_edit_message_land_new, "drawable", "ttlive_bg_edit_message_land_new"));
                }
            }
            if (ZeusTransformUtils.instanceOf(this.a, LiveTextView.class)) {
                this.a.setTextColor(Color.parseColor("#CCFFFFFF"));
            }
        }
        this.x++;
        com.bytedance.android.livesdk.ao.b.cl.setValue(Integer.valueOf(this.x));
        j.b().b("ttlive_comment", "CommentWidget onLoad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ToolbarLandscapeBlockEvent toolbarLandscapeBlockEvent) {
        CommentWidgetAnimator commentWidgetAnimator;
        if (toolbarLandscapeBlockEvent == null || (commentWidgetAnimator = this.H) == null || commentWidgetAnimator.getD() == toolbarLandscapeBlockEvent.getA()) {
            return;
        }
        this.H.a(toolbarLandscapeBlockEvent.getA(), false);
    }

    public void onResume() {
        super.onResume();
        j.b().b("ttlive_comment", "CommentWidget onResume");
    }

    public void onPause() {
        super.onPause();
        j.b().b("ttlive_comment", "CommentWidget onPause");
    }

    public void a_() {
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
        this.q.detachView();
        this.E.clear();
        this.n = false;
        this.o = true;
        this.r = null;
        this.s = false;
        this.t = false;
        this.u = null;
        com.bytedance.android.livesdk.interactivity.api.comment.c.a aVar = this.A;
        if (aVar != null) {
            aVar.dismissAllowingStateLoss();
            this.A = null;
        }
        com.bytedance.android.livesdk.interactivity.api.comment.c.b bVar = this.B;
        if (bVar != null) {
            bVar.a("");
        }
        com.bytedance.android.live.liveinteract.api.a.a.a.a().a(this.N);
        j.b().b("ttlive_comment", "CommentWidget onUnload");
    }

    private void j() {
        Room room;
        this.a = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.edit_btn_audience, "id", "edit_btn_audience")), TextView.class, "com.byted.broadcast.lite");
        this.d = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.edit_btn_anchor, "id", "edit_btn_anchor"));
        this.e = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_small_edit_btn, "id", "ttlive_small_edit_btn"));
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.comment_icon, "id", "comment_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.b = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.edit_btn_audience_container, "id", "edit_btn_audience_container"));
        if (this.p) {
            this.F = (ImageView) ZeusTransformUtils.preCheckCast(this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.audio_comment_switch, "id", "audio_comment_switch")), ImageView.class, "com.byted.broadcast.lite");
            this.G = this.containerView.findViewById(ZeusTransformUtils.mapRes(R.id.audio_comment_switch_divider, "id", "audio_comment_switch_divider"));
        }
        if (!this.p && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (room = this.j) != null && !room.isMediaRoom()) {
            this.g = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.iv_danmaku_switch, "id", "iv_danmaku_switch")), LottieAnimationView.class, "com.byted.broadcast.lite");
            this.f = lottieAnimationView;
            lottieAnimationView.setImageAssetsFolder("comment/images");
            this.f.setOnClickListener(this);
            this.H = new CommentWidgetAnimator(this.b, this.g, this.a, this.f, Color.parseColor("#4D000000"));
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        ImageView imageView = this.F;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        this.B.c(this.i);
        this.l = this.k.getSharedPreferences("feed_live_span", 0).getInt("span_count", 0) > 1 ? "live_small_picture" : "live_big_picture";
        m();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.ICommentWidget
    public void b(boolean z) {
        this.I = z;
        k();
    }

    private void k() {
        TextView textView;
        if (this.I && (textView = this.a) != null) {
            textView.setText("说点什么");
            return;
        }
        Room room = this.j;
        String str = (room == null || room.commentConfig == null) ? "" : this.j.commentConfig.placeholder;
        this.B.b(str);
        if (this.i) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            UIUtils.setText(this.a, str);
        }
        Room room2 = this.j;
        if (room2 != null && room2.commentConfig != null && this.j.commentConfig.icon != null) {
            ImageView imageView = this.c;
            if (imageView != null) {
                l.a(imageView, this.j.commentConfig.icon);
                UIUtils.setViewVisibility(this.c, 0);
            }
            TextView textView2 = this.a;
            if (textView2 != null) {
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                if (ZeusTransformUtils.instanceOf(layoutParams, RelativeLayout.LayoutParams.class)) {
                    ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin = 0;
                    return;
                }
                return;
            }
            return;
        }
        UIUtils.setViewVisibility(this.c, 8);
    }

    private void m() {
        final ViewGroup.LayoutParams layoutParams = this.contentView.getLayoutParams();
        layoutParams.width = -1;
        this.contentView.setLayoutParams(layoutParams);
        if (this.p) {
            return;
        }
        this.contentView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.11
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int width = CommentWidget.this.contentView.getWidth();
                if (CommentWidget.this.p) {
                    if (width > CommentWidget.w) {
                        layoutParams.width = CommentWidget.w;
                    }
                } else {
                    if (CommentWidget.this.y <= 0 || CommentWidget.this.containerView == null || CommentWidget.this.containerView.getVisibility() == 0) {
                        if (width > CommentWidget.v) {
                            layoutParams.width = CommentWidget.v;
                        }
                    } else {
                        layoutParams.width = CommentWidget.this.y;
                    }
                    if (layoutParams.width <= 0) {
                        layoutParams.width = CommentWidget.v;
                    }
                    CommentWidget.this.y = layoutParams.width;
                }
                CommentWidget.this.contentView.setLayoutParams(layoutParams);
                if (Build.VERSION.SDK_INT >= 16) {
                    CommentWidget.this.contentView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    CommentWidget.this.contentView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.edit_btn_anchor, "id", "edit_btn_anchor") || id == ZeusTransformUtils.mapRes(R.id.edit_btn_audience, "id", "edit_btn_audience") || id == ZeusTransformUtils.mapRes(R.id.ttlive_small_edit_btn, "id", "ttlive_small_edit_btn")) {
            this.C = "live";
            n();
        } else {
            if (id == ZeusTransformUtils.mapRes(R.id.iv_danmaku_switch, "id", "iv_danmaku_switch")) {
                CommentWidgetAnimator commentWidgetAnimator = this.H;
                if (commentWidgetAnimator != null) {
                    commentWidgetAnimator.d();
                    return;
                }
                return;
            }
            if (id == ZeusTransformUtils.mapRes(R.id.audio_comment_switch, "id", "audio_comment_switch")) {
                com.bytedance.android.livesdk.u.h.a().a("livesdk_voice_comment_input_entrance_click", new Object[]{Room.class, s.class});
                d(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        if (this.A != null || !this.isViewValid) {
            return false;
        }
        Room room = this.j;
        if (room != null && room.mRoomAuthStatus != null && !this.j.mRoomAuthStatus.enableChat) {
            com.bytedance.android.live.uikit.c.a.a(this.k, ZeusTransformUtils.mapRes(R.string.ttlive_cannot_comment, "string", "ttlive_cannot_comment"));
            return false;
        }
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        if (iUserService != null && !iUserService.user().d()) {
            iUserService.user().a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setSource("comment").setFromType(-1).build()).compose(getAutoUnbindTransformer()).subscribe(new g());
            return false;
        }
        if (iUserService.user().a(com.bytedance.android.livesdk.user.h.a)) {
            return false;
        }
        if (this.B.a()) {
            com.bytedance.android.live.uikit.c.a.a(this.k, ZeusTransformUtils.mapRes(R.string.ttlive_live_user_text_banned, "string", "ttlive_live_user_text_banned"));
            return false;
        }
        Room room2 = this.j;
        if (room2 != null && !room2.isMediaRoom() && !this.p && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        d(false);
        return true;
    }

    private void d(boolean z) {
        if (z) {
            if (o()) {
                if (!com.bytedance.android.livesdk.ad.d.b(this.context, "android.permission.RECORD_AUDIO")) {
                    f.a(this.k).a(new com.bytedance.android.livesdk.ad.b.f() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.12
                        @Override // com.bytedance.android.livesdk.ad.b.f
                        public void b(String... strArr) {
                        }

                        @Override // com.bytedance.android.livesdk.ad.b.f
                        public void a(String... strArr) {
                            com.bytedance.android.livesdk.u.h.a().a("livesdk_vocal_message_toast_show", new Object[]{Room.class, s.class});
                            CommentWidget.this.e(true);
                        }
                    }, "android.permission.RECORD_AUDIO");
                    return;
                } else {
                    e(true);
                    return;
                }
            }
            return;
        }
        e(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o() {
        com.bytedance.android.livesdk.user.f user;
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        if (iUserService == null || (user = iUserService.user()) == null) {
            return false;
        }
        if (!user.d()) {
            user.a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setSource("comment_live").setFromType(-1).build()).compose(getAutoUnbindTransformer()).subscribe(new g());
            return false;
        }
        return !user.a(com.bytedance.android.livesdk.user.h.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(boolean z) {
        this.n = !z;
        this.dataCenter.a("data_pre_show_keyboard", Boolean.valueOf(this.n));
        Room room = this.j;
        if (room != null && room.mRoomAuthStatus != null) {
            this.B.d(this.j.mRoomAuthStatus.enableDanmaku);
        }
        Room room2 = this.j;
        if (room2 != null && !room2.allowGift()) {
            String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_disable_send_gift, "string", "ttlive_broadcast_disable_send_gift"));
            if (this.j.getRoomAuthStatus().offReason != null && !TextUtils.isEmpty(this.j.getRoomAuthStatus().offReason.gift)) {
                string = this.j.getRoomAuthStatus().offReason.gift;
            }
            this.B.c(string);
        }
        com.bytedance.android.livesdk.interactivity.api.comment.c.b bVar = this.B;
        if (bVar != null) {
            bVar.i = this.z.booleanValue();
            this.B.j = z;
        }
        com.bytedance.android.livesdk.interactivity.comment.input.a a = com.bytedance.android.livesdk.interactivity.comment.input.a.a(this.B, this.L);
        this.A = a;
        a.a(this.dataCenter);
        this.A.a(this.J);
        try {
            this.A.a(this.k, "INPUT");
            z();
        } catch (IllegalStateException unused) {
            this.A = null;
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.ICommentWidget
    public void a(boolean z) {
        if (!isViewValid() || this.i) {
            return;
        }
        this.B.a(z);
        com.bytedance.android.livesdk.interactivity.api.comment.c.a aVar = this.A;
        if (aVar != null) {
            aVar.a(z);
        }
        if (z) {
            b("");
        } else {
            a("");
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(u uVar, com.bytedance.android.livesdk.message.model.s sVar) {
        dr drVar;
        if (isViewValid()) {
            p();
            if (ZeusTransformUtils.instanceOf(this.k, FragmentActivity.class)) {
                ((IHostApp) ZeusTransformUtils.preCheckCast(e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).checkBindHelpShow((FragmentActivity) ZeusTransformUtils.preCheckCast(this.k, FragmentActivity.class, "com.byted.broadcast.lite"), "live_comment");
            }
            com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                dVar.a(sVar, true);
            }
            com.bytedance.android.livesdk.ak.a.a().a(new c(sVar));
            if (this.i) {
                return;
            }
            HashMap hashMap = new HashMap();
            if (this.j != null) {
                hashMap.put("live_type", ar.a.a(this.j.getStreamType()));
                hashMap.putAll(ar.a.a(this.j));
            }
            String str = this.r;
            if (str != null && str.equals(sVar.a()) && this.t && (drVar = this.u) != null) {
                b.a(drVar, hashMap);
                this.u = null;
            } else {
                try {
                    hashMap.put("comment_id", String.valueOf(sVar.baseMessage.messageId));
                    hashMap.put("to_user_id", this.j.getOwner().getId());
                    hashMap.put("live_source", this.l);
                    if (!TextUtils.isEmpty(this.j.getSourceType())) {
                        hashMap.put("moment_room_source", this.j.getSourceType());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                boolean z = !Lists.isEmpty(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).parseEmojiIndexList(sVar.a()));
                String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
                hashMap.put("with_emoji", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.put("request_page", uVar.b().equals(e.a.c) ? "lottery" : "normal");
                Iterator it = uVar.c().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (ZeusTransformUtils.instanceOf(entry.getValue(), String.class)) {
                        hashMap.put(entry.getKey(), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                    }
                }
                hashMap.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
                hashMap.put("is_voice", String.valueOf(0));
                if (!CommentEventUtils.a.a(uVar)) {
                    str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                }
                hashMap.put("is_from_voice_pannel", str2);
                if (this.j.getAutoCover() != 0) {
                    hashMap.put("cover_type", this.j.getAutoCover() == 1 ? "autocover" : "other");
                }
                hashMap.put("prompt", sVar.a());
                hashMap.put("send_type", "success");
                LiveAccessibilityHelper.a(hashMap, this.context);
                com.bytedance.android.livesdk.u.h.a().a("audience_live_message", hashMap, new Object[]{p.class, new s().b("live_interact"), Room.class, new v(), com.bytedance.android.livesdk.u.c.u.class, com.bytedance.android.livesdk.u.c.j.a()});
            }
            com.bytedance.android.livesdk.u.c.a(this.dataCenter, "live_comment", this.j.getOwnerUserId(), String.valueOf(this.j.getId()));
            if (com.bytedance.android.live.core.feed.a.d().a(Long.valueOf(this.j.getId()))) {
                com.bytedance.android.livesdk.u.c.a(this.dataCenter, "draw_ad", "click", this.j.getOwnerUserId(), String.valueOf(this.j.getId()));
            }
        }
    }

    private void p() {
        com.bytedance.android.livesdk.interactivity.api.comment.c.a aVar = this.A;
        if (aVar != null) {
            aVar.a("");
        } else {
            this.B.a("");
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(Exception exc) {
        if (ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.base.c.b.class)) {
            com.bytedance.android.live.base.c.b bVar = (com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite");
            int b = bVar.b();
            if (50001 == b) {
                a(true);
                com.bytedance.android.live.uikit.c.a.a(this.k, bVar.c());
            } else if (50004 == b) {
                p();
                b();
                com.bytedance.android.live.uikit.c.a.a(this.k, bVar.c());
            } else if (b == 50019) {
                b();
                com.bytedance.android.livesdk.interactivity.a.a.b.a(this.k, "send_message", new OnBindPhoneListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$MKv-rvWRhp5fdzu_1EIpD9keD84
                    @Override // com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener
                    public final void onBindPhone(boolean z) {
                        CommentWidget.this.i(z);
                    }
                }, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$cDHyQBoICcdASnucOyErRcOM0zs
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CommentWidget.this.b(view);
                    }
                });
            } else {
                com.bytedance.android.live.uikit.c.a.a(this.k, bVar.c());
            }
            a(bVar);
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_chat_send_failed, "string", "ttlive_live_chat_send_failed"));
        Logger.e("CommentWidget", "unknown exception " + exc.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(boolean z) {
        if (isViewValid() && z) {
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    private void a(Context context) {
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildFullScreenWebPage((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "http://www.cac.gov.cn/2017-08/25/c_1121541842.htm").a();
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(r rVar, com.bytedance.android.livesdk.message.model.d dVar) {
        com.ss.ugc.live.b.a.c.d dVar2 = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar2 != null) {
            dVar2.a(dVar, true);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(r rVar, com.bytedance.android.livesdk.message.model.e eVar) {
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(eVar, true);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("is_voice", String.valueOf(1));
        hashMap.put("send_type", eVar.l ? "resend" : "success");
        hashMap.put("duration", String.valueOf(eVar.e));
        hashMap.put("prompt", String.valueOf(eVar.b));
        hashMap.put("is_from_voice_pannel", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        LiveAccessibilityHelper.a(hashMap, this.context);
        com.bytedance.android.livesdk.u.h.a().a("audience_live_message", hashMap, new Object[]{p.class, new s().b("live_interact"), Room.class, new v(), com.bytedance.android.livesdk.u.c.u.class, com.bytedance.android.livesdk.u.c.j.a()});
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(Exception exc, com.bytedance.android.livesdk.message.model.e eVar) {
        if (ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.base.c.b.class)) {
            int b = ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b();
            if (b == 50005 && !TextUtils.isEmpty(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c())) {
                au.a(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            } else if (50001 == b) {
                a(true);
                com.bytedance.android.live.uikit.c.a.a(this.k, ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            } else {
                com.bytedance.android.live.uikit.c.a.a(this.k, ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
            }
        }
        com.ss.ugc.live.b.a.c.d dVar = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a(eVar, true);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("is_voice", String.valueOf(1));
        hashMap.put("send_type", eVar.l ? "resend" : "fail");
        hashMap.put("duration", String.valueOf(eVar.e));
        hashMap.put("is_from_voice_pannel", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        LiveAccessibilityHelper.a(hashMap, this.context);
        com.bytedance.android.livesdk.u.h.a().a("audience_live_message", hashMap, new Object[]{p.class, new s().b("live_interact"), Room.class, new v(), com.bytedance.android.livesdk.u.c.u.class, com.bytedance.android.livesdk.u.c.j.a()});
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void c(boolean z) {
        this.B.d(z);
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void c() {
        Room room = this.j;
        if (room == null || room.mRoomAuthStatus == null) {
            return;
        }
        UIUtils.setViewVisibility(this.containerView, this.j.mRoomAuthStatus.enableChat ? 0 : 8);
        this.dataCenter.a("data_room_comment_status", Boolean.valueOf(this.j.mRoomAuthStatus.enableChat));
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(com.bytedance.android.live.browser.jsbridge.event.s sVar, PrivilegeBarrageResponse privilegeBarrageResponse) {
        boolean z;
        if (isViewValid()) {
            p();
            if (TextUtils.isEmpty(privilegeBarrageResponse.getOrderId())) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_send_failed, "string", "ttlive_live_danmaku_send_failed"));
                a(sVar.b());
                return;
            }
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null) {
                iWalletService.walletCenter().a(privilegeBarrageResponse.getLeftDiamond());
            }
            if (((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).messageManagerHelper().a() == null || !isViewValid()) {
                z = false;
            } else {
                dc dcVar = new dc();
                dcVar.a = (User) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(), User.class, "com.byted.broadcast.lite");
                dcVar.b = sVar.a();
                dcVar.d = sVar.b();
                dcVar.isLocalInsertMsg = true;
                dcVar.setBaseMessage(CommonMessageData.fake(this.j.getId(), true));
                ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).messageManagerHelper().a().a(dcVar, true);
                z = Lists.notEmpty(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).parseEmojiIndexList(dcVar.b));
            }
            au.a(this.context, privilegeBarrageResponse.getToast());
            HashMap hashMap = new HashMap();
            hashMap.put("with_emoji", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            try {
                hashMap.put("live_source", this.l);
                if (!TextUtils.isEmpty(this.j.getSourceType())) {
                    hashMap.put("moment_room_source", this.j.getSourceType());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            hashMap.put("request_page", sVar.c().equals(e.a.c) ? "lottery" : "normal");
            Iterator it = sVar.d().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(entry.getValue(), String.class)) {
                    hashMap.put(entry.getKey(), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
            }
            hashMap.put("danmu_level", String.valueOf(sVar.b()));
            hashMap.put("screen_layout", ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "portrait" : "landscape");
            hashMap.put("user_type", this.i ? "anchor" : "user");
            com.bytedance.android.livesdk.u.h.a().a("send_barrage", hashMap, new Object[]{new s().b("live_interact"), p.class, Room.class, com.bytedance.android.livesdk.u.c.j.a()});
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(com.bytedance.android.live.browser.jsbridge.event.s sVar, Barrage barrage) {
        boolean z;
        if (isViewValid()) {
            p();
            if (TextUtils.isEmpty(barrage.getOrderId())) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_send_failed, "string", "ttlive_live_danmaku_send_failed"));
                a(sVar.b());
                return;
            }
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null) {
                iWalletService.walletCenter().a(barrage.getLeftDiamond());
            }
            if (((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).messageManagerHelper().a() == null || !isViewValid()) {
                z = false;
            } else {
                eg a = com.bytedance.android.livesdk.chatroom.bl.b.a(barrage);
                if (a != null) {
                    a.isLocalInsertMsg = true;
                    ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).messageManagerHelper().a().a(a);
                }
                z = Lists.notEmpty(((com.bytedance.android.live.emoji.api.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.emoji.api.a.class), com.bytedance.android.live.emoji.api.a.class, "com.byted.broadcast.lite")).parseEmojiIndexList(a.g()));
            }
            HashMap hashMap = new HashMap();
            hashMap.put("with_emoji", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            try {
                hashMap.put("live_source", this.l);
                if (!TextUtils.isEmpty(this.j.getSourceType())) {
                    hashMap.put("moment_room_source", this.j.getSourceType());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            hashMap.put("request_page", sVar.c().equals(e.a.c) ? "lottery" : "normal");
            Iterator it = sVar.d().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(entry.getValue(), String.class)) {
                    hashMap.put(entry.getKey(), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
            }
            hashMap.put("danmu_level", IHostAction.IBeautyValueChangeService.GENDER_MALE);
            hashMap.put("screen_layout", ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "portrait" : "landscape");
            com.bytedance.android.livesdk.u.h.a().a("send_barrage", hashMap, new Object[]{new s().b("live_interact"), p.class, Room.class, com.bytedance.android.livesdk.u.c.j.a()});
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.comment.a.InterfaceC0150a
    public void a(Exception exc, int i) {
        if (ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.base.c.b.class)) {
            com.bytedance.android.live.base.c.b bVar = (com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite");
            int b = bVar.b();
            if (50001 == b) {
                a(true);
                com.bytedance.android.live.uikit.c.a.a(this.k, bVar.c());
            } else if (50004 == b || 50014 == b || 80074 == b) {
                p();
                b();
                com.bytedance.android.live.uikit.c.a.a(this.k, bVar.c());
            } else if (40001 == b) {
                com.bytedance.android.live.uikit.c.a.a(this.k, bVar.c());
                q();
            } else if (b == 50019) {
                b();
                com.bytedance.android.livesdk.interactivity.a.a.b.a(this.k, "send_barrage", new OnBindPhoneListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$53tLxEZLSWZLoNH15edR9rE-0NY
                    @Override // com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener
                    public final void onBindPhone(boolean z) {
                        CommentWidget.this.h(z);
                    }
                }, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$I-jYAc1vrHSsQX37s2Es_u0AAGU
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CommentWidget.this.a(view);
                    }
                });
            } else {
                o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar);
            }
            a(bVar);
        } else {
            au.a(this.context, ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_send_failed, "string", "ttlive_live_danmaku_send_failed"), 0);
            Logger.d("CommentWidget", "unknown exception " + exc.toString());
        }
        a(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(boolean z) {
        if (isViewValid() && z) {
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    private void a(int i) {
        HashMap hashMap = new HashMap();
        com.bytedance.android.live.base.model.user.h a = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        hashMap.put("user_id", String.valueOf(a.getId()));
        hashMap.put("privilege_level", String.valueOf(a.getUserHonor().f()));
        hashMap.put("danmu_level", String.valueOf(i));
        hashMap.put("screen_layout", ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "portrait" : "landscape");
        com.bytedance.android.livesdk.u.h.a().a("livesdk_send_barrage_fail", hashMap, new Object[]{s.class, Room.class});
    }

    private void q() {
        long j = 1;
        if (LiveRechargeUtils.a.a(j)) {
            ((IRechargeService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRechargeService.class), IRechargeService.class, "com.byted.broadcast.lite")).showExchangeDialogWithCallBack(this.context, ExchangeType.EXCHANGE_TYPE_BARRAGE, null, j, new IExchangeResultListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.13
                @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                public void a() {
                    CommentWidget commentWidget = CommentWidget.this;
                    commentWidget.a(commentWidget.B.d, true, 0, false, CommentWidget.this.t, null, false);
                }

                @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                public void b() {
                    CommentWidget.this.x();
                }

                @Override // com.bytedance.android.live.recharge.api.IExchangeResultListener
                public void a(Throwable th) {
                    CommentWidget.this.x();
                }
            });
        } else {
            x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            this.dataCenter.a("cmd_show_recharge_dialog", new av(1, "live_detail"));
        }
    }

    private void a(com.bytedance.android.live.base.c.b bVar) {
        if (!o.a(bVar) || com.bytedance.android.live.m.e.a(IHostApp.class) == null) {
            return;
        }
        ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).startBindPhoneDialogFragment(this.k, "live_detail", "live_detail", new OnBindPhoneListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.-$$Lambda$CommentWidget$R8RJnicAwhnxDG57T25BT6-v53c
            @Override // com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener
            public final void onBindPhone(boolean z) {
                CommentWidget.this.g(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(boolean z) {
        if (isViewValid() && z) {
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, boolean z, int i, boolean z2, boolean z3, String str2, boolean z4) {
        this.r = str;
        this.s = z;
        this.t = z3;
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user == null) {
            return;
        }
        if (!user.d()) {
            user.a(this.context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_message, "string", "ttlive_core_login_dialog_message"))).setSource("comment").setFromType(-1).build()).compose(getAutoUnbindTransformer()).subscribe(new g());
            return;
        }
        if (user.a(com.bytedance.android.livesdk.user.h.a)) {
            return;
        }
        if (this.o) {
            com.bytedance.android.livesdk.ak.a.a().a(new k(true, 0));
            this.o = false;
        }
        if (z) {
            if (str.length() > 15) {
                com.bytedance.android.live.uikit.c.a.a(this.context, ZeusTransformUtils.mapRes(R.string.ttlive_live_danmaku_too_long, "string", "ttlive_live_danmaku_too_long"));
                return;
            } else {
                this.q.a(str, i, e.a.b, this.m);
                return;
            }
        }
        this.q.a(str, e.a.b, this.m, z2);
    }

    private void b(final bh bhVar) {
        if ((!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.du.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || w()) && this.M != bhVar) {
            this.M = bhVar;
            this.C = null;
            this.D = null;
            if (bhVar.getType() == 1) {
                this.contentView.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (CommentWidget.this.isViewValid()) {
                            String a = w.a("@%s ", new Object[]{bhVar.a()});
                            if (CommentWidget.this.A != null) {
                                CommentWidget.this.A.a(a);
                                CommentWidget.this.a(bhVar.c());
                                return;
                            }
                            CommentWidget.this.B.a(a);
                            if (bhVar.c() != null) {
                                CommentWidget.this.C = bhVar.c().c();
                                CommentWidget.this.D = bhVar.c();
                            }
                            if (CommentWidget.this.n()) {
                                CommentWidget.this.a(bhVar.c());
                            }
                        }
                    }
                }, 500L);
            } else if (bhVar.getType() == 2) {
                this.contentView.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (CommentWidget.this.isViewValid()) {
                            if (CommentWidget.this.A != null) {
                                CommentWidget.this.A.b(bhVar.b());
                            } else {
                                CommentWidget.this.B.b(bhVar.b());
                                CommentWidget.this.n();
                            }
                        }
                    }
                }, 500L);
            } else {
                n();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(bh.a aVar) {
        if (aVar == null) {
            return;
        }
        if (aVar.d() == 2) {
            HashMap hashMap = new HashMap(1);
            hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
            hashMap.put("to_user_id", String.valueOf(aVar.b()));
            com.bytedance.android.livesdk.u.h.a().a("livesdk_long_press_message", hashMap, new Object[]{Room.class, s.class});
            return;
        }
        if (aVar.d() == 3) {
            HashMap hashMap2 = new HashMap(1);
            hashMap2.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
            hashMap2.put("to_user_id", String.valueOf(aVar.b()));
            hashMap2.put("user_type", TextUtils.equals(y(), aVar.b()) ? "anchor" : "audience");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_card_click_at", hashMap2, new Object[]{Room.class, s.class});
        }
    }

    private String y() {
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        return currentRoom != null ? currentRoom.getOwnerUserId() : "";
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.comment.ICommentWidget
    public void b() {
        if (this.A == null || !isViewValid()) {
            return;
        }
        this.A.a();
        this.dataCenter.a("data_pre_show_keyboard", false);
    }

    public void a(bh bhVar) {
        b(bhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final AudioCommentFailureClickEvent audioCommentFailureClickEvent) {
        if (this.q == null) {
            return;
        }
        if (w()) {
            new LiveAudioResendDialog(this.context, audioCommentFailureClickEvent, this.q).show();
        } else if (com.bytedance.android.livesdk.utils.b.b.a(false) || com.bytedance.android.livesdk.utils.b.b.a(false, this.j.isMediaRoom())) {
            new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4).c(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_resend_content, "string", "ttlive_audio_comment_resend_content")).a(0, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_resend, "string", "ttlive_audio_comment_resend")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    CommentWidget.this.q.a(audioCommentFailureClickEvent.getA(), audioCommentFailureClickEvent.getB(), true);
                    dialogInterface2.dismiss();
                }
            }).a(1, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_cancel, "string", "ttlive_text_cancel")), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.CommentWidget.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                }
            }).a().show();
        }
    }

    public void a(MockChatMessageEvent mockChatMessageEvent) {
        com.bytedance.android.livesdk.gift.model.j c;
        if (mockChatMessageEvent.getB() == 0 && (c = mockChatMessageEvent.getC()) != null) {
            User from = User.from(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a());
            Room room = this.j;
            com.bytedance.android.livesdk.message.model.s a = com.bytedance.android.livesdk.chatroom.bl.b.a(room != null ? room.getId() : 0L, c, from);
            HashMap hashMap = new HashMap();
            hashMap.put("live.intent.extra.ENTER_LIVE_SOURCE", this.m);
            a(new u(c.t != null ? c.t : "", e.a.b, hashMap), a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(h hVar) {
        if (hVar.a() != null) {
            this.B.a(hVar.a());
        }
        this.C = hVar.b();
        n();
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        int i = 4;
        switch (a.hashCode()) {
            case -1836833765:
                if (a.equals("cmd_widget_loaded")) {
                    c = 0;
                    break;
                }
                break;
            case -1755796428:
                if (a.equals("cmd_hide_other_toolbar")) {
                    c = 1;
                    break;
                }
                break;
            case -1679741667:
                if (a.equals("cmd_wanna_send_message")) {
                    c = 2;
                    break;
                }
                break;
            case -1548871708:
                if (a.equals("cmd_hide_in_douyin_commerce")) {
                    c = 3;
                    break;
                }
                break;
            case -657921921:
                if (a.equals("cmd_do_send_message")) {
                    c = 4;
                    break;
                }
                break;
            case 872172481:
                if (a.equals("data_link_state")) {
                    c = 5;
                    break;
                }
                break;
            case 1060055221:
                if (a.equals("data_keyboard_status")) {
                    c = 6;
                    break;
                }
                break;
            case 1723690875:
                if (a.equals("data_room_audio_comment_enable")) {
                    c = 7;
                    break;
                }
                break;
            case 1939188655:
                if (a.equals("data_screen_record_is_open")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                a("");
                return;
            case 1:
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.contentView.setVisibility(4);
                } else {
                    this.contentView.setVisibility(0);
                }
                com.bytedance.android.livesdk.u.j b = com.bytedance.android.livesdk.u.j.b();
                StringBuilder sb = new StringBuilder();
                sb.append("CommentWidget contentView status changed, visible:");
                sb.append(this.contentView.getVisibility() == 0);
                sb.append(", reason: CMD_HIDE_OTHER_TOOLBARBUTTON");
                b.b("ttlive_comment", sb.toString());
                return;
            case 2:
                b((bh) ZeusTransformUtils.preCheckCast(dVar.b(), bh.class, "com.byted.broadcast.lite"));
                return;
            case 3:
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.contentView.setVisibility(4);
                } else {
                    this.contentView.setVisibility(0);
                }
                com.bytedance.android.livesdk.u.j b2 = com.bytedance.android.livesdk.u.j.b();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("CommentWidget contentView status changed, visible:");
                sb2.append(this.contentView.getVisibility() == 0);
                sb2.append(", reason: CMD_VISIBILITY_IN_DOUYIN_COMMERCE");
                b2.b("ttlive_comment", sb2.toString());
                return;
            case 4:
                com.bytedance.android.livesdk.interactivity.api.a.a.a aVar = (com.bytedance.android.livesdk.interactivity.api.a.a.a) ZeusTransformUtils.preCheckCast(dVar.b(), com.bytedance.android.livesdk.interactivity.api.a.a.a.class, "com.byted.broadcast.lite");
                if (aVar != null) {
                    if (aVar.b()) {
                        this.u = (dr) ZeusTransformUtils.preCheckCast(aVar.a(), dr.class, "com.byted.broadcast.lite");
                    }
                    a(aVar.c(), false, 0, false, aVar.b(), null, false);
                    return;
                }
                return;
            case 5:
                if (this.j.isLiveTypeAudio()) {
                    if (com.bytedance.android.live.liveinteract.api.l.b(((Integer) ZeusTransformUtils.preCheckCast(dVar.a(0), Integer.class, "com.byted.broadcast.lite")).intValue(), 8)) {
                        b("");
                        return;
                    } else {
                        a("");
                        return;
                    }
                }
                return;
            case 6:
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.contentView.setVisibility(4);
                } else {
                    this.contentView.setVisibility(0);
                    this.n = false;
                }
                com.bytedance.android.livesdk.u.j b3 = com.bytedance.android.livesdk.u.j.b();
                StringBuilder sb3 = new StringBuilder();
                sb3.append("CommentWidget contentView status changed, visible:");
                sb3.append(this.contentView.getVisibility() == 0);
                sb3.append(", reason: DATA_KEYBOARD_STATUS");
                b3.b("ttlive_comment", sb3.toString());
                return;
            case 7:
                if (this.i) {
                    return;
                }
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(true), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    a(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_enable_audience, "string", "ttlive_audio_comment_enable_audience")));
                    return;
                } else {
                    b(this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_audio_comment_disable_audience, "string", "ttlive_audio_comment_disable_audience")));
                    return;
                }
            case '\b':
                if (!((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !this.n) {
                    i = 0;
                }
                this.contentView.setVisibility(i);
                com.bytedance.android.livesdk.u.j b4 = com.bytedance.android.livesdk.u.j.b();
                StringBuilder sb4 = new StringBuilder();
                sb4.append("CommentWidget contentView status changed, visible:");
                sb4.append(this.contentView.getVisibility() == 0);
                sb4.append(", reason: DATA_SCREEN_RECORD_IS_OPEN");
                b4.b("ttlive_comment", sb4.toString());
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        if (num.intValue() == 2) {
            b("");
        } else {
            a("");
        }
    }

    private void z() {
        HashMap hashMap = new HashMap();
        hashMap.put("request_page", this.C);
        bh.a aVar = this.D;
        if (aVar != null) {
            hashMap.put("is_anchor", aVar.a() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            hashMap.put("to_user_id", String.valueOf(this.D.b()));
        }
        com.bytedance.android.livesdk.u.h.a().a("comment_pannel_show", hashMap, new Object[]{new s(), Room.class});
        this.C = null;
        this.D = null;
    }

    public void a(com.bytedance.android.livesdk.interactivity.a.a.a aVar) {
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        Room room = this.j;
        if (room == null || !room.isMediaRoom() || aVar2.e("data_is_portrait") == null || ((Boolean) ZeusTransformUtils.preCheckCast(aVar2.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            bh.a aVar3 = new bh.a(aVar.d, aVar.c == 0, aVar.b, 3);
            bh bhVar = new bh(1, aVar.a);
            bhVar.a(aVar3);
            com.bytedance.android.livesdk.ak.a.a().a(bhVar);
            aVar2.a("cmd_wanna_send_message", bhVar);
        }
    }

    private void f(boolean z) {
        if (z) {
            UIUtils.setViewVisibility(this.G, 0);
            UIUtils.setViewVisibility(this.F, 0);
        } else {
            UIUtils.setViewVisibility(this.G, 8);
            UIUtils.setViewVisibility(this.F, 8);
        }
    }

    private void b(String str) {
        if (this.F == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            au.a(str);
        }
        this.z = false;
        com.bytedance.android.livesdk.interactivity.api.comment.c.b bVar = this.B;
        if (bVar != null) {
            bVar.i = false;
            this.B.j = false;
        }
        f(false);
    }

    public View d() {
        return this.b;
    }
}
