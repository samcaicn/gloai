package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.g_.f;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinkInRoomAnchorManageDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.livesdk.common.c implements View.OnClickListener, b.a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f5251a = false;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b f5252b;

    /* renamed from: c, reason: collision with root package name */
    private j f5253c;
    private TextView d;
    private TextView e;
    private TextView f;
    private final f g;
    private final com.ss.avframework.livestreamv2.c_.b h;
    private final com.bytedance.android.live.pushstream.b i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r3, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.b r4, com.bytedance.android.livesdk.chatroom.g_.f r5, com.ss.avframework.livestreamv2.c_.b r6, com.bytedance.android.live.pushstream.b r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdk.chatroom.g_.f> r0 = com.bytedance.android.livesdk.chatroom.g_.f.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.livesdk.chatroom.g_.f r5 = (com.bytedance.android.livesdk.chatroom.g_.f) r5
            java.lang.Class<com.ss.avframework.livestreamv2.c_.b> r0 = com.ss.avframework.livestreamv2.c_.b_.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.ss.avframework.livestreamv2.c_.b r6 = (com.ss.avframework.livestreamv2.c_.b) r6
            java.lang.Class<com.bytedance.android.live.pushstream.b> r0 = com.bytedance.android.live.pushstream.b.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.android.live.pushstream.b r7 = (com.bytedance.android.live.pushstream.b) r7
            r0 = 1
            r2.<init>(r3, r0)
            r2.f5252b = r4
            r2.g = r5
            r2.h = r6
            r2.i = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.a.<init>(android.content.Context, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b, com.bytedance.android.livesdk.chatroom.g_.f, com.ss.avframework.livestreamv2.c_.b, com.bytedance.android.live.pushstream.b):void");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_anchor_manage, "layout", "ttlive_dialog_interact_anchor_manage"), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        a();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5252b.attachView(this);
    }

    public void onDetachedFromWindow() {
        this.f5252b.detachView();
        super.onDetachedFromWindow();
    }

    private void a() {
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.silence, "id", "silence")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel_silence, "id", "cancel_silence")), TextView.class, "com.byted.broadcast.lite");
        this.f = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), TextView.class, "com.byted.broadcast.lite");
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f.setOnClickListener(this);
        if (!f5251a) {
            this.d.setVisibility(0);
            this.e.setVisibility(8);
        } else {
            this.d.setVisibility(8);
            UIUtils.setViewVisibility(this.e, 0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.silence, "id", "silence")) {
            c();
        } else if (id == ZeusTransformUtils.mapRes(R.id.cancel_silence, "id", "cancel_silence")) {
            b();
        } else if (id == ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")) {
            dismiss();
        }
    }

    private void b() {
        if (this.f5252b.a(true)) {
            com.ss.avframework.livestreamv2.c_.b bVar = this.h;
            if (bVar != null) {
                bVar.a(true);
            }
            com.bytedance.android.live.pushstream.b bVar2 = this.i;
            if (bVar2 != null) {
                bVar2.a(false);
            }
            this.f5252b.b(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
            this.g.b(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(), false);
        }
    }

    private void c() {
        if (this.h != null && this.f5252b.a()) {
            if (this.f5252b.a(false)) {
                this.h.a(false);
                com.bytedance.android.live.pushstream.b bVar = this.i;
                if (bVar != null) {
                    bVar.a(true);
                }
                this.f5252b.a(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b());
                this.g.b(((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b(), true);
                return;
            }
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_anchor_no_guest_link, "string", "ttlive_live_interact_anchor_no_guest_link"));
    }

    private void d() {
        j jVar = this.f5253c;
        if (jVar == null || !jVar.isShowing()) {
            return;
        }
        this.f5253c.dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void a(String str, Throwable th) {
        d();
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_silence_error, "string", "ttlive_live_interact_list_silence_error"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void a(String str) {
        f5251a = true;
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_silence_tips, "string", "ttlive_live_radio_interact_silence_tips"));
        d();
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void b(String str, Throwable th) {
        d();
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th, ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_list_unsilence_error, "string", "ttlive_live_interact_list_unsilence_error"));
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.g.b.a
    public void b(String str) {
        f5251a = false;
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_unsilence_tips, "string", "ttlive_live_radio_interact_unsilence_tips"));
        d();
        dismiss();
    }
}
