package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.uikit.rtl.AutoRTLTextView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SlideGuideView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class l extends RelativeLayout {
    protected LottieAnimationView a;
    protected View b;
    protected AutoRTLTextView c;
    protected String d;
    final int e;
    final int f;
    final int g;
    final int h;
    private View i;
    private a j;
    private Boolean k;
    private Animation l;
    private Animation m;
    private Animation n;
    private Animation o;

    /* compiled from: SlideGuideView.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void onClick();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public l(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.k = r0
            r0 = 294(0x126, float:4.12E-43)
            r2.e = r0
            r0 = 80
            r2.f = r0
            r0 = 160(0xa0, float:2.24E-43)
            r2.g = r0
            r0 = 320(0x140, float:4.48E-43)
            r2.h = r0
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.l.<init>(android.content.Context):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_layout_pop_up_slide_guide, "layout", "ttlive_layout_pop_up_slide_guide"), this);
        this.i = findViewById(ZeusTransformUtils.mapRes(R.id.container_background, "id", "container_background"));
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.container_root, "id", "container_root"));
        this.a = (LottieAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.slide_guide_view, "id", "slide_guide_view")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.c = (AutoRTLTextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_desc, "id", "tv_desc")), AutoRTLTextView.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.live.uikit.c.b.a(context2)) {
            this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_slide_right_and_left_to_switch_filter, "string", "ttlive_slide_right_and_left_to_switch_filter"));
        } else {
            this.c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_slide_right_to_switch_full_screen, "string", "ttlive_slide_right_to_switch_full_screen"));
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b.getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams.addRule(13);
        this.b.setLayoutParams(layoutParams);
        if (this.j == null) {
            this.i.setClickable(false);
        } else {
            this.i.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.l.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    l.this.j.onClick();
                }
            });
        }
    }

    public void setClickListener(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.i.setClickable(true);
        this.j = aVar2;
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.l.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                l.this.j.onClick();
            }
        });
    }

    public void setAnimResource(String str) {
        if (this.a == null || TextUtils.isEmpty(str) || str.equals(this.d)) {
            return;
        }
        this.d = str;
        this.a.setAnimation(str);
        this.a.loop(true);
        this.a.playAnimation();
    }

    public void a(String str, String str2) {
        if (this.a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(this.d)) {
            return;
        }
        this.d = str;
        this.a.setAnimation(str);
        this.a.setImageAssetsFolder(str2);
        this.a.loop(true);
        this.a.playAnimation();
    }

    public void setDestText(String str) {
        AutoRTLTextView autoRTLTextView = this.c;
        if (autoRTLTextView != null) {
            autoRTLTextView.setText(str);
        }
    }

    public void setDestTextSize(int i) {
        AutoRTLTextView autoRTLTextView = this.c;
        if (autoRTLTextView != null) {
            autoRTLTextView.setTextSize(1, i);
        }
    }

    public void a() {
        if (this.l == null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            this.l = alphaAnimation;
            alphaAnimation.setDuration(160L);
        }
        if (this.m == null) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
            this.m = alphaAnimation2;
            alphaAnimation2.setDuration(320L);
            this.m.setStartOffset(160L);
        }
        this.i.clearAnimation();
        this.b.clearAnimation();
        this.i.startAnimation(this.l);
        this.b.startAnimation(this.m);
    }

    public void b() {
        if (this.n == null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.n = alphaAnimation;
            alphaAnimation.setDuration(160L);
            this.n.setStartOffset(160L);
            this.n.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.l.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    l.this.i.setVisibility(8);
                    l.this.b.setVisibility(8);
                }
            });
        }
        if (this.o == null) {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            this.o = alphaAnimation2;
            alphaAnimation2.setDuration(320L);
        }
        this.i.clearAnimation();
        this.b.clearAnimation();
        this.i.startAnimation(this.n);
        this.b.startAnimation(this.o);
    }

    public void c() {
        if (this.l != null || this.n != null) {
            this.i.clearAnimation();
        }
        if (this.m == null && this.o == null) {
            return;
        }
        this.b.clearAnimation();
    }
}
