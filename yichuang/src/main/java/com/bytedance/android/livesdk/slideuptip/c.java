package com.bytedance.android.livesdk.slideuptip;

import android.animation.Animator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.chatroom.widget.l;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StrengthSlideGuideView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends l {
    float i;
    float j;
    LiveVerticalViewPager k;
    float l;
    private int m;
    private Animator.AnimatorListener n;
    private l.a o;

    public c(Context context, LiveVerticalViewPager liveVerticalViewPager) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = null;
        this.l = 0.0f;
        this.m = -1;
        this.k = liveVerticalViewPager;
    }

    public void d() {
        a(-3);
    }

    public void a(int i) {
        UIUtils.updateLayout(this.a, -1, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 210.0f));
        UIUtils.updateLayoutMargin(this.a, i, -3, -3, -3);
        if (this.c != null) {
            this.c.setTextSize(24.0f);
        }
        if (this.b == null || !ZeusTransformUtils.instanceOf(this.b.getLayoutParams(), RelativeLayout.LayoutParams.class)) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(this.b.getLayoutParams(), RelativeLayout.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        layoutParams.addRule(13);
        this.b.setLayoutParams(layoutParams);
    }

    public void a(String str, String str2) {
        if (this.a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(this.d)) {
            return;
        }
        this.d = str;
        this.a.setAnimation(str);
        this.a.setImageAssetsFolder(str2);
        this.a.loop(this.m == -1);
        if (this.n != null) {
            this.a.addAnimatorListener(this.n);
        }
        this.a.playAnimation();
    }

    public void setViewPager(LiveVerticalViewPager liveVerticalViewPager) {
        this.k = liveVerticalViewPager;
    }

    public void setRepeatCount(int i) {
        this.m = i;
    }

    public void setAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.n = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void setClickListener(l.a aVar) {
        l.a aVar2 = (l.a) ZeusTransformUtils.wrapperContextForParams(aVar, l.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (b.j() == null || !b.j().enableClickDismiss) {
            return;
        }
        this.o = aVar2;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            float y = motionEvent.getY();
            this.i = y;
            this.j = y;
            this.k.g();
        } else if (action == 1) {
            if (this.k.i()) {
                try {
                    this.k.h();
                } catch (Exception e) {
                    com.bytedance.android.live.core.b_.a.e("endFakeDrag", e.getMessage());
                }
            }
            l.a aVar = this.o;
            if (aVar != null) {
                aVar.onClick();
            }
            this.i = 0.0f;
            this.l = 0.0f;
        } else if (action != 2) {
            if (action == 3 && this.k.i()) {
                try {
                    this.k.h();
                } catch (Exception e2) {
                    com.bytedance.android.live.core.b_.a.e("endFakeDrag", e2.getMessage());
                }
            }
        } else {
            float y2 = motionEvent.getY() - this.j;
            this.j = motionEvent.getY();
            if (y2 < 0.0f || this.l < 0.0f) {
                if (!this.k.i()) {
                    this.k.g();
                }
                try {
                    this.k.b(y2);
                } catch (Exception e3) {
                    com.bytedance.android.live.core.b_.a.e("fakeDragBy", e3.getMessage());
                }
                this.l += y2;
            }
        }
        return true;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.android.livesdk.b_.a().b();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.android.livesdk.b_.a().c();
    }
}
