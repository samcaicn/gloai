package com.bytedance.android.livesdk.chatroom.ui.pullrefresh;

import android.util.Log;
import android.view.animation.Animation;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SwipeRefreshCustomUI.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b {
    private static final String a = "b";
    private boolean b;
    private boolean c = true;
    private Boolean d;

    public abstract void a(boolean z);

    public void a(boolean z, boolean z2) {
        Log.d(a, "setRefreshing() called with: refreshing = [" + z + "], notify = [" + z2 + "]");
    }

    public void a() {
        Log.d(a, "reset() called");
        c(true);
    }

    public void b() {
        Log.d(a, "playRefreshingAnim() called");
        c(false);
    }

    public void a(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        Log.d(a, "animateOffsetToCorrectPosition() called with: from = [" + i + "], listener = [" + animationListener2 + "]");
        c(false);
    }

    public void b(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        Log.d(a, "animateOffsetToStartPosition() called with: from = [" + i + "], listener = [" + animationListener2 + "]");
        c(false);
    }

    public void a(float f) {
        Log.d(a, "moveSpinner() called with: dragPercent = [" + f + "]");
        c(false);
    }

    public void b(boolean z) {
        if (this.b == z) {
            return;
        }
        if (!this.c) {
            this.d = Boolean.valueOf(z);
        } else {
            this.b = z;
            a(z);
        }
    }

    public void c(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
        if (z) {
            c();
        }
    }

    private void c() {
        Boolean bool = this.d;
        if (bool != null) {
            b(bool.booleanValue());
            this.d = null;
        }
    }

    public Animation.AnimationListener a(Animation.AnimationListener animationListener) {
        return new Animation.AnimationListener(this, (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.livesdk.chatroom.ui.pullrefresh.b.1
            final /* synthetic */ Animation.AnimationListener a;
            final /* synthetic */ b b;

            {
                Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(r4, Animation.AnimationListener.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = animationListener2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Animation.AnimationListener animationListener2 = this.a;
                if (animationListener2 != null) {
                    animationListener2.onAnimationStart(animation);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Animation.AnimationListener animationListener2 = this.a;
                if (animationListener2 != null) {
                    animationListener2.onAnimationEnd(animation);
                }
                this.b.c(true);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Animation.AnimationListener animationListener2 = this.a;
                if (animationListener2 != null) {
                    animationListener2.onAnimationRepeat(animation);
                }
            }
        };
    }
}
