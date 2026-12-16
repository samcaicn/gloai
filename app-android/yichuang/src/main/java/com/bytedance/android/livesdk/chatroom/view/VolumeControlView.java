package com.bytedance.android.livesdk.chatroom.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VolumeControlView extends View {
    int a;
    int b;
    private Paint c;
    private Context d;
    private AudioManager e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private float k;
    private a l;
    private ValueAnimator m;
    private boolean n;
    private HandlerThread o;
    private volatile Handler p;
    private Handler q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void b();
    }

    public VolumeControlView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VolumeControlView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            r4.<init>(r5, r6, r7)
            android.os.Handler r7 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r7.<init>(r0)
            r4.q = r7
            android.content.Context r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            r4.d = r7
            int[] r7 = com.byted.broadcast.lite.R.styleable.ttlive_VolumeControlView
            android.content.res.TypedArray r6 = r5.obtainStyledAttributes(r6, r7)
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_VolumeControlView_backgroundColor
            java.lang.String r0 = "styleable"
            java.lang.String r1 = "ttlive_VolumeControlView_backgroundColor"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r0, r1)
            int r1 = com.byted.broadcast.lite.R.color.ttlive_s13
            java.lang.String r2 = "color"
            java.lang.String r3 = "ttlive_s13"
            int r1 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r1, r2, r3)
            int r1 = androidx.core.content.ContextCompat.getColor(r5, r1)
            int r7 = r6.getColor(r7, r1)
            r4.f = r7
            int r7 = com.byted.broadcast.lite.R.styleable.ttlive_VolumeControlView_foregroundColor
            java.lang.String r1 = "ttlive_VolumeControlView_foregroundColor"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r0, r1)
            int r0 = com.byted.broadcast.lite.R.color.ttlive_s10
            java.lang.String r1 = "ttlive_s10"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r1)
            int r5 = androidx.core.content.ContextCompat.getColor(r5, r0)
            int r5 = r6.getColor(r7, r5)
            r4.g = r5
            r6.recycle()
            r4.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void b() {
        Log.i("loading", "init");
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        this.c.setColor(this.g);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setStrokeWidth(2.0f);
    }

    public void setForegroundColor(int i) {
        this.g = i;
        this.c.setColor(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.o == null) {
            HandlerThread handlerThread = new HandlerThread("Audio-Api-Thread");
            this.o = handlerThread;
            handlerThread.start();
            this.p = new Handler(this.o.getLooper());
        }
        if (this.e == null) {
            this.p.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.1
                @Override // java.lang.Runnable
                public void run() {
                    VolumeControlView.this.d();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        AudioManager audioManager = (AudioManager) ZeusTransformUtils.preCheckCast(this.d.getSystemService("audio"), AudioManager.class, "com.byted.broadcast.lite");
        this.e = audioManager;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        this.h = streamMaxVolume;
        int i = streamMaxVolume / 15;
        this.i = i;
        if (i == 0) {
            this.i = 1;
        }
        a();
    }

    public void a() {
        this.j = this.e.getStreamVolume(3);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a = getMeasuredWidth();
        this.b = getMeasuredHeight();
        this.n = ViewCompat.getLayoutDirection(this) == 1;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.n) {
            int i = this.a;
            int i2 = this.b;
            canvas.drawLine(i, i2 / 2, i - (i * this.k), i2 / 2, this.c);
        } else {
            int i3 = this.b;
            canvas.drawLine(0.0f, i3 / 2, this.a * this.k, i3 / 2, this.c);
        }
    }

    public void a(boolean z) {
        if (z) {
            e();
        }
        c();
        this.p.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.2
            @Override // java.lang.Runnable
            public void run() {
                VolumeControlView.this.a();
                VolumeControlView.this.j -= VolumeControlView.this.i;
                if (VolumeControlView.this.j < 0) {
                    VolumeControlView.this.j = 0;
                }
                VolumeControlView.this.f();
                VolumeControlView.this.g();
            }
        });
    }

    private void e() {
        if (getAlpha() == 1.0f) {
            return;
        }
        getShowVolumeAnim().start();
    }

    public void b(boolean z) {
        if (z) {
            e();
        }
        c();
        this.p.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.3
            @Override // java.lang.Runnable
            public void run() {
                VolumeControlView.this.a();
                VolumeControlView.this.j += VolumeControlView.this.i;
                if (VolumeControlView.this.j > VolumeControlView.this.h) {
                    VolumeControlView volumeControlView = VolumeControlView.this;
                    volumeControlView.j = volumeControlView.h;
                }
                VolumeControlView.this.f();
                VolumeControlView.this.g();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        try {
            this.e.setStreamVolume(3, this.j, 8);
        } catch (SecurityException unused) {
        }
        this.k = this.j / this.h;
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.p != null) {
            this.q.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.4
                @Override // java.lang.Runnable
                public void run() {
                    VolumeControlView.this.h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.5
            @Override // java.lang.Runnable
            public void run() {
                if (VolumeControlView.this.p != null) {
                    VolumeControlView.this.invalidate();
                    VolumeControlView.this.i();
                }
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.m.cancel();
            this.m = null;
        }
        a aVar = this.l;
        if (aVar != null) {
            aVar.b();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.m = ofFloat;
        ofFloat.setDuration(1400L);
        this.m.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (VolumeControlView.this.l != null) {
                    VolumeControlView.this.l.a();
                    VolumeControlView.this.m = null;
                }
            }
        });
        this.m.start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.m.cancel();
            this.m = null;
        }
        this.l = null;
        HandlerThread handlerThread = this.o;
        if (handlerThread != null) {
            handlerThread.quit();
            this.o = null;
            this.p = null;
        }
    }

    public ObjectAnimator getHideVolumeAnim() {
        return ObjectAnimator.ofFloat(this, "alpha", getAlpha(), 0.0f).setDuration(0L);
    }

    public ObjectAnimator getShowVolumeAnim() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "alpha", getAlpha(), 1.0f).setDuration(150L);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.view.VolumeControlView.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                VolumeControlView.this.c();
            }
        });
        return duration;
    }

    public void setOnAudioControlViewHideListener(a aVar) {
        this.l = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }
}
