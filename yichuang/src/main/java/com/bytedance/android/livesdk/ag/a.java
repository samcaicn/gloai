package com.bytedance.android.livesdk.ag;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EnsureKickOutDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends Dialog implements View.OnClickListener, com.bytedance.android.livesdk.kickout.b {
    private TextView a;
    private TextView b;
    private com.bytedance.android.livesdk.kickout.a c;
    private long d;
    private String e;
    private String f;
    private String g;
    private Context h;

    @Override // com.bytedance.android.livesdk.kickout.b
    public void a() {
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void a(com.bytedance.android.livesdk.kickout.b_.a aVar, Exception exc) {
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void b() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r5, long r6, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            int r0 = com.byted.broadcast.lite.R.style.ttlive_kick_dialog
            java.lang.String r2 = "style"
            java.lang.String r3 = "ttlive_kick_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0)
            android.content.Context r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            r4.h = r5
            r4.d = r6
            r4.e = r8
            r4.f = r9
            r4.g = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ag.a.<init>(android.content.Context, long, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_kick_out, "layout", "ttlive_dialog_kick_out"), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
            window.setLayout(-2, -2);
        }
        c();
    }

    private void c() {
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_cancle, "id", "tv_cancle")), TextView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_kick_out, "id", "tv_kick_out")), TextView.class, "com.byted.broadcast.lite");
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        com.bytedance.android.livesdk.kickout.a aVar = new com.bytedance.android.livesdk.kickout.a();
        this.c = aVar;
        aVar.a(this);
    }

    private boolean d() {
        return !TextUtils.isEmpty(this.e) && this.e.equals(TTLiveSDKContext.getHostService().g().b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.tv_kick_out, "id", "tv_kick_out")) {
            e();
            if (isShowing()) {
                dismiss();
            }
            d.b(d(), this.f, "yes");
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.tv_cancle, "id", "tv_cancle")) {
            d.b(d(), this.f, "no");
            if (isShowing()) {
                dismiss();
            }
            com.bytedance.android.livesdk.ak.a.a().a(new b(1));
        }
    }

    private void e() {
        if (!NetworkUtils.isNetworkAvailable(this.h)) {
            com.bytedance.android.live.uikit.c.a.a(this.h, ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
        } else {
            this.c.a(true, this.d, this.f, this.g);
        }
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void b(boolean z) {
        if (isShowing()) {
            dismiss();
            com.bytedance.android.livesdk.ak.a.a().a(new b(0));
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.kickout.a_.b(true, this.f));
    }

    @Override // com.bytedance.android.livesdk.kickout.b
    public void a(boolean z, Exception exc) {
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), exc);
        if (isShowing()) {
            dismiss();
            com.bytedance.android.livesdk.ak.a.a().a(new b(0));
        }
    }
}
