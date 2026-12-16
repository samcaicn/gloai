package com.bytedance.android.livesdk.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RadioRhythmView extends FrameLayout {
    final float a;
    final float b;
    final float c;
    final float d;
    final float e;
    final int f;
    private AnimatorSet g;

    public RadioRhythmView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RadioRhythmView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r4 = 1065353216(0x3f800000, float:1.0)
            r2.a = r4
            r4 = 1069295862(0x3fbc28f6, float:1.47)
            r2.b = r4
            r4 = 1075838976(0x40200000, float:2.5)
            r2.c = r4
            r4 = 1053609165(0x3ecccccd, float:0.4)
            r2.d = r4
            r4 = 1058441003(0x3f16872b, float:0.588)
            r2.e = r4
            r4 = 800(0x320, float:1.121E-42)
            r2.f = r4
            int r4 = com.byted.broadcast.lite.R.layout.ttlive_view_radio_rhythm
            java.lang.String r5 = "layout"
            java.lang.String r0 = "ttlive_view_radio_rhythm"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r5, r0)
            inflate(r3, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.RadioRhythmView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.item_1, "id", "item_1"));
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.item_2, "id", "item_2"));
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.item_3, "id", "item_3"));
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.item_4, "id", "item_4"));
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.item_5, "id", "item_5"));
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(findViewById, "scaleY", 1.0f, 2.5f, 1.0f);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(findViewById2, "scaleY", 1.0f, 1.47f, 1.0f, 0.588f, 1.0f);
        ofFloat2.setRepeatCount(-1);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(findViewById3, "scaleY", 1.0f, 0.4f, 1.0f);
        ofFloat3.setRepeatCount(-1);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(findViewById4, "scaleY", 1.0f, 1.47f, 1.0f, 0.588f, 1.0f);
        ofFloat4.setRepeatCount(-1);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(findViewById5, "scaleY", 1.0f, 2.5f, 1.0f);
        ofFloat5.setRepeatCount(-1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.g = animatorSet;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5);
        this.g.setInterpolator(linearInterpolator);
        this.g.setDuration(800L);
        this.g.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g.end();
    }
}
