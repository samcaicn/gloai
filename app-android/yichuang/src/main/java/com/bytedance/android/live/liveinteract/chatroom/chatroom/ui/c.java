package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarAudioInteractBehavior;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: LinkInRoomGuestManageDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends com.bytedance.android.livesdk.common.c implements View.OnClickListener, b.a {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5257a;

    /* renamed from: b, reason: collision with root package name */
    private Room f5258b;

    /* renamed from: c, reason: collision with root package name */
    private Context f5259c;
    private com.bytedance.android.live.liveinteract.plantform.model.d d;
    private boolean e;
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b f;
    private j g;
    private com.ss.avframework.livestreamv2.c_.b h;
    private ToolbarAudioInteractBehavior i;
    private TextView j;
    private TextView k;
    private TextView l;
    private TextView m;
    private TextView n;
    private TextView o;
    private TextView p;
    private String q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, com.bytedance.android.live.liveinteract.plantform.model.d r5, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b r6, boolean r7, com.ss.avframework.livestreamv2.c_.b r8, com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarAudioInteractBehavior r9) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.ss.avframework.livestreamv2.c_.b> r0 = com.ss.avframework.livestreamv2.c_.b_.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            com.ss.avframework.livestreamv2.c_.b r8 = (com.ss.avframework.livestreamv2.c_.b) r8
            r0 = 1
            r2.<init>(r3, r0)
            java.lang.String r0 = ""
            r2.q = r0
            r2.f5257a = r4
            r2.e = r7
            r2.h = r8
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.f5259c = r3
            com.bytedance.ies.sdk.widgets.a r3 = r2.f5257a
            java.lang.String r4 = "data_room"
            java.lang.Object r3 = r3.e(r4)
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r4 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r3
            r2.f5258b = r3
            r2.d = r5
            r2.f = r6
            r2.i = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.c.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, com.bytedance.android.live.liveinteract.plantform.model.d, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b, boolean, com.ss.avframework.livestreamv2.c_.b, com.bytedance.android.live.liveinteract.chatroom.chatroom.e):void");
    }

    public c c(String str) {
        this.q = str;
        return this;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_guest_manage, "layout", "ttlive_dialog_interact_guest_manage"), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        a();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.attachView(this);
    }

    public void onDetachedFromWindow() {
        this.f.detachView();
        super.onDetachedFromWindow();
    }

    private void a() {
        if (this.d == null) {
            return;
        }
        this.j = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.silence, "id", "silence")), TextView.class, "com.byted.broadcast.lite");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel_silence, "id", "cancel_silence")), TextView.class, "com.byted.broadcast.lite");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.disconnect, "id", "disconnect")), TextView.class, "com.byted.broadcast.lite");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.send_gift, "id", "send_gift")), TextView.class, "com.byted.broadcast.lite");
        this.n = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.show_profile, "id", "show_profile")), TextView.class, "com.byted.broadcast.lite");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), TextView.class, "com.byted.broadcast.lite");
        this.p = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.hint, "id", "hint")), TextView.class, "com.byted.broadcast.lite");
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
        if (this.d.d == 0) {
            this.j.setVisibility(0);
            this.k.setVisibility(8);
        } else if (this.d.d == 1) {
            this.j.setVisibility(8);
            UIUtils.setViewVisibility(this.k, 0);
        } else if (this.d.d == 2) {
            this.j.setVisibility(8);
            this.k.setVisibility(0);
        }
        b();
    }

    private void b() {
        if (this.d == null) {
            return;
        }
        UIUtils.setViewVisibility(this.m, 8);
        if (!this.e && !((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h() && TextUtils.equals(this.d.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a().getId())) {
            UIUtils.setViewVisibility(this.n, 8);
            UIUtils.setViewVisibility(this.p, 8);
            return;
        }
        UIUtils.setViewVisibility(this.p, 0);
        if (TextUtils.equals(this.d.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().a().getId())) {
            UIUtils.setText(this.p, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_hint_self, "string", "ttlive_live_interact_hint_self")));
        } else {
            UIUtils.setText(this.p, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_hint, "string", "ttlive_live_interact_hint"), com.bytedance.android.live.liveinteract.plantform.model.d.b(this.d.a().getNickName())));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.silence, "id", "silence")) {
            d();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.cancel_silence, "id", "cancel_silence")) {
            c();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.disconnect, "id", "disconnect")) {
            f();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.send_gift, "id", "send_gift")) {
            h();
        } else if (id == ZeusTransformUtils.mapRes(R.id.show_profile, "id", "show_profile")) {
            e();
        } else if (id == ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")) {
            dismiss();
        }
    }

    private void c() {
        if (this.e) {
            a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_unsilence, "string", "ttlive_live_radio_interact_unsilence"));
            this.f.b(this.d.a().getId());
            return;
        }
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h() && !TextUtils.equals(this.d.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_unsilence, "string", "ttlive_live_radio_interact_unsilence"));
            this.f.b(this.d.a().getId());
            return;
        }
        if (TextUtils.equals(this.d.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(this.q, false, (List) null);
            if (this.h == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_silence_warn, "string", "ttlive_live_interact_guest_silence_warn"));
                return;
            } else {
                if (this.f.a(true)) {
                    a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_unsilence, "string", "ttlive_live_radio_interact_unsilence"));
                    this.h.a(true);
                    this.f.b(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
                    return;
                }
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_cant_unsilence_hint, "string", "ttlive_interact_audience_cant_unsilence_hint"));
                return;
            }
        }
        a(k.d);
    }

    private void d() {
        if (this.e) {
            a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_silence, "string", "ttlive_live_radio_interact_silence"));
            this.f.a(this.d.a().getId());
            return;
        }
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h() && !TextUtils.equals(this.d.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_silence, "string", "ttlive_live_radio_interact_silence"));
            this.f.a(this.d.a().getId());
            return;
        }
        if (TextUtils.equals(this.d.a().getId(), ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(this.q, 0, (List) null);
            if (this.h == null) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_silence_warn, "string", "ttlive_live_interact_guest_silence_warn"));
                return;
            }
            a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_silence, "string", "ttlive_live_radio_interact_silence"));
            if (this.f.a(false)) {
                com.ss.avframework.livestreamv2.c_.b bVar = this.h;
                if (bVar != null) {
                    bVar.a(false);
                }
                this.f.a(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
                return;
            }
            return;
        }
        a(k.c);
    }

    private void e() {
        dismiss();
        com.bytedance.android.livesdk.ak.a.a().a(new UserProfileEvent(this.d.a()).setClickUserPosition("pk_linked_audience").setReportSource("audience_audio").setReportType("data_card_linked_audience").setShowSendGift(true));
    }

    private void f() {
        String a2;
        DialogInterface.OnClickListener onClickListener;
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_confirm_kick_out, "string", "ttlive_live_interact_confirm_kick_out"));
        String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        if (this.e) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_anchor_disconnect_confirm_with_info, "string", "ttlive_live_radio_interact_anchor_disconnect_confirm_with_info"), com.bytedance.android.live.liveinteract.plantform.model.d.b(this.d.a().getNickName()));
            onClickListener = new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.-$$Lambda$c$GYsft4HyV6qry2G7ucUJBOoaJIk
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    c.this.c(dialogInterface, i);
                }
            };
        } else if (!TextUtils.equals(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(), this.d.a().getId()) && ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_anchor_disconnect_confirm_with_info, "string", "ttlive_live_radio_interact_anchor_disconnect_confirm_with_info"), com.bytedance.android.live.liveinteract.plantform.model.d.b(this.d.a().getNickName()));
            onClickListener = new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.-$$Lambda$c$qjn97HOZV_KbTHQFd7EXkXckWqM
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    c.this.b(dialogInterface, i);
                }
            };
        } else if (TextUtils.equals(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(), this.d.a().getId())) {
            a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_audience_disconnect_confirm, "string", "ttlive_live_radio_interact_audience_disconnect_confirm"));
            onClickListener = new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.-$$Lambda$c$h7wTOuHFpT-g5ubXwsycSA8NZ_A
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    c.this.a(dialogInterface, i);
                }
            };
        } else {
            a(k.e);
            return;
        }
        new glide.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).d(a2).a(a3, onClickListener).b(a4, new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.c.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }).f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        this.f.a(this.d.a().getId(), this.d.a().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            this.f.a(this.d.a().getId(), this.d.a().getId());
        } else {
            a(k.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.b(this.q, false, (List) null);
        dialogInterface2.dismiss();
        if (this.f5257a != null) {
            v vVar = new v(5);
            if ("seat".equals(this.q)) {
                vVar.b = Integer.valueOf(com.bytedance.android.live.liveinteract.plantform.c.a.i);
            } else if ("bottom".equals(this.q)) {
                vVar.b = Integer.valueOf(com.bytedance.android.live.liveinteract.plantform.c.a.j);
            }
            this.f5257a.a("cmd_interact_state_change", vVar);
        }
        dismiss();
    }

    private void a(int i) {
        if (this.g == null) {
            this.g = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2).c(i).a(false).a();
        }
        if (this.g.isShowing()) {
            return;
        }
        this.g.show();
    }

    private void g() {
        j jVar = this.g;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        this.g.dismiss();
    }

    private void a(k kVar) {
        if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().g()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
        }
        g.a(kVar);
    }

    private void h() {
        dismiss();
        if (this.f5257a == null || e.a(IGiftCoreService.class) == null) {
            return;
        }
        ((IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(this.d.a());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void a(String str, Throwable th) {
        g();
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_silence_error, "string", "ttlive_live_interact_list_silence_error"));
        g.c(str, th);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void a(String str) {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_guest_silence_self, "string", "ttlive_live_interact_guest_silence_self"));
        ToolbarAudioInteractBehavior toolbarAudioInteractBehavior = this.i;
        if (toolbarAudioInteractBehavior != null) {
            toolbarAudioInteractBehavior.a(false);
        }
        g();
        dismiss();
        g.c(str);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void b(String str, Throwable th) {
        g();
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_unsilence_error, "string", "ttlive_live_interact_list_unsilence_error"));
        g.d(str, th);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void b(String str) {
        ToolbarAudioInteractBehavior toolbarAudioInteractBehavior = this.i;
        if (toolbarAudioInteractBehavior != null) {
            toolbarAudioInteractBehavior.a(true);
        }
        g();
        dismiss();
        g.d(str);
    }
}
