package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveRecordSaveDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ac extends Dialog {
    private DoubleColorBallAnimationView a;
    private ImageView b;
    private TextView c;
    private String d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ac(android.app.Activity r4) {
        /*
            r3 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.app.Activity r4 = (android.app.Activity) r4
            int r0 = com.byted.broadcast.lite.R.style.ttlive_RedEnvelopeDialogStyle
            java.lang.String r1 = "style"
            java.lang.String r2 = "ttlive_RedEnvelopeDialogStyle"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r1, r2)
            r3.<init>(r4, r0)
            r3.setOwnerActivity(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.ac.<init>(android.app.Activity):void");
    }

    public void a(String str) {
        this.d = str;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.mapRes(R.layout.ttlive_live_record_share_save_dialog, "layout", "ttlive_live_record_share_save_dialog"));
        DoubleColorBallAnimationView doubleColorBallAnimationView = (DoubleColorBallAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.double_loading_view, "id", "double_loading_view")), DoubleColorBallAnimationView.class, "com.byted.broadcast.lite");
        this.a = doubleColorBallAnimationView;
        doubleColorBallAnimationView.setVisibility(0);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.text, "id", "text")), TextView.class, "com.byted.broadcast.lite");
        this.c = textView;
        String str = this.d;
        if (str != null) {
            textView.setText(str);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null || ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
            return;
        }
        super.show();
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        a();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        if (((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null || ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getOwnerActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.a;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
    }

    private void a() {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.startAnimation(AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_loading_dialog_animation, "anim", "ttlive_loading_dialog_animation")));
        }
    }
}
