package com.bytedance.android.livesdk.chatroom.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GameQuizTipDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends Dialog implements WeakHandler.IHandler {
    private boolean a;
    private Spannable b;
    private Handler c;
    private boolean d;
    private int[] e;
    private View f;
    private TextView g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(android.content.Context r4, boolean r5, android.text.Spannable r6, int[] r7) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Class<android.text.Spannable> r0 = android.text.Spannable.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.text.Spannable r6 = (android.text.Spannable) r6
            int r0 = com.byted.broadcast.lite.R.style.ttlive_common_full_screen_dialog
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlive_common_full_screen_dialog"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            r3.a = r5
            r3.b = r6
            r3.e = r7
            com.bytedance.android.livesdkapi.depend.handler.WeakHandler r4 = new com.bytedance.android.livesdkapi.depend.handler.WeakHandler
            r4.<init>(r3)
            r3.c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.d.<init>(android.content.Context, boolean, android.text.Spannable, int[]):void");
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_game_quiz_tip, "layout", "ttlive_dialog_game_quiz_tip"));
        if (getWindow() != null) {
            getWindow().setFlags(1024, 1024);
            getWindow().setLayout(-1, -1);
            getWindow().setGravity(80);
        }
        findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$d$HaeXa4xnxAQp-EJH7xY5vWwXVZk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.this.a(view);
            }
        });
        this.f = findViewById(ZeusTransformUtils.mapRes(R.id.arrow, "id", "arrow"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tip, "id", "tip")), TextView.class, "com.byted.broadcast.lite");
        this.g = textView;
        textView.setText(this.b);
        this.g.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.widget.-$$Lambda$d$SEUfGF3ClRWuucqUmpoXuknuhK4
            @Override // java.lang.Runnable
            public final void run() {
                d.this.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        if (this.d) {
            b();
            this.g.setVisibility(0);
            this.f.setVisibility(0);
        }
    }

    private void b() {
        int i;
        int i2;
        if (this.e[0] <= 0) {
            i2 = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 62.0f);
            i = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 108.0f);
        } else {
            int screenWidth = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            int width = this.g.getWidth();
            int width2 = this.f.getWidth();
            int dip2Px = screenWidth - (this.e[0] + (((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 36.0f)) / 2));
            int i3 = dip2Px - (width / 2);
            i = dip2Px - (width2 / 2);
            i2 = i3 >= 0 ? i3 : 0;
        }
        ViewGroup.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.g.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        ((ConstraintLayout.LayoutParams) layoutParams).rightMargin = i2;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginEnd(i2);
        }
        this.g.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.f.getLayoutParams(), ConstraintLayout.LayoutParams.class, "com.byted.broadcast.lite");
        ((ConstraintLayout.LayoutParams) layoutParams2).rightMargin = i;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.setMarginEnd(i);
        }
        this.f.setLayoutParams(layoutParams2);
    }

    public void handleMsg(Message message) {
        if (message.what == 0 && this.d) {
            dismiss();
        }
    }

    public void a() {
        if (this.a) {
            return;
        }
        this.c.removeMessages(0);
        this.c.sendEmptyMessageDelayed(0, 3000L);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d = true;
        if (this.a) {
            return;
        }
        this.c.sendEmptyMessageDelayed(0, 3000L);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.d = false;
        this.c.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
    }
}
