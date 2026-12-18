package com.luxin.yichuang.view.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.ControllerService;
import com.meicam.sdk.NvsMakeupEffectInfo;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YkqZoomMoveGestureView extends LinearLayout {
    public final Handler a;
    public Runnable b;
    public int c;
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public final Vector<String> f224f;
    public Timer g;
    public float h;
    public float i;
    public final DecimalFormat j;
    public boolean k;
    public String l;
    public c m;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (YkqZoomMoveGestureView.this.c == 1) {
                    if (YkqZoomMoveGestureView.this.f224f.size() > 0) {
                        Vector vector = new Vector();
                        StringBuilder sb = new StringBuilder();
                        Iterator it = new Vector(YkqZoomMoveGestureView.this.f224f).iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            sb.append(str);
                            vector.add(str);
                        }
                        YkqZoomMoveGestureView.this.f224f.removeAll(vector);
                        if (YkqZoomMoveGestureView.this.k) {
                            YkqZoomMoveGestureView.this.l("Z11" + YkqZoomMoveGestureView.this.l + "&" + ((Object) sb));
                            if (YkqZoomMoveGestureView.this.m != null) {
                                YkqZoomMoveGestureView.this.m.a();
                                return;
                            }
                            return;
                        }
                        YkqZoomMoveGestureView.this.l("Z09" + ((Object) sb));
                        return;
                    }
                    return;
                }
                if (YkqZoomMoveGestureView.this.c == 4) {
                    if (YkqZoomMoveGestureView.this.k) {
                        YkqZoomMoveGestureView.this.l("Z12" + YkqZoomMoveGestureView.this.l + "&" + YkqZoomMoveGestureView.this.h);
                        if (YkqZoomMoveGestureView.this.m != null) {
                            YkqZoomMoveGestureView.this.m.a();
                            return;
                        }
                        return;
                    }
                    YkqZoomMoveGestureView.this.l("Z10" + YkqZoomMoveGestureView.this.h);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public b(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Vibrator vibrator = (Vibrator) YkqZoomMoveGestureView.this.getContext().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
                YkqZoomMoveGestureView.this.performHapticFeedback(0, 2);
            }
            if (YkqZoomMoveGestureView.this.c == 0) {
                YkqZoomMoveGestureView.this.c = 1;
            }
            YkqZoomMoveGestureView.this.d = this.a;
            YkqZoomMoveGestureView.this.e = this.b;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
        void a();
    }

    public YkqZoomMoveGestureView(@NonNull Context context) {
        this(context, null);
    }

    public final float k(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    public final void l(String str) {
        ControllerService s = MyApp.q().s();
        if (s != null) {
            s.F(str);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i = action & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i2 = this.c;
                    if (i2 == 1) {
                        float f2 = rawX - this.d;
                        float y = f2 / glide.w_.a.m.c.y();
                        float x = (rawY - this.e) / glide.w_.a.m.c.x();
                        if (y != 0.0f || x != 0.0f) {
                            this.f224f.add(this.j.format(y) + "_" + this.j.format(x) + "&");
                        }
                        this.d = rawX;
                        this.e = rawY;
                    } else if (i2 == 4 && motionEvent.getPointerCount() == 2 && this.i > 0.0f) {
                        float k = k(motionEvent) / this.i;
                        this.h = k;
                        this.h = Math.max(0.5f, Math.min(k, 30.0f));
                    }
                } else if (i != 3) {
                    if (i == 5 && motionEvent.getPointerCount() == 2) {
                        if (this.k) {
                            l("Z12" + this.l + "&0");
                        } else {
                            l("Z100");
                        }
                        this.c = 4;
                        this.i = k(motionEvent);
                        Runnable runnable = this.b;
                        if (runnable != null) {
                            this.a.removeCallbacks(runnable);
                            this.b = null;
                        }
                    }
                }
            }
            if (motionEvent.getPointerCount() == 2) {
                this.i = -1.0f;
            }
            this.c = 0;
            Runnable runnable2 = this.b;
            if (runnable2 != null) {
                this.a.removeCallbacks(runnable2);
                this.b = null;
            }
            Timer timer = this.g;
            if (timer != null) {
                timer.cancel();
                this.g = null;
            }
            if (!this.k) {
                l("E34");
            }
        } else {
            try {
                this.f224f.clear();
                Timer timer2 = this.g;
                if (timer2 != null) {
                    timer2.cancel();
                    this.g = null;
                }
                Timer timer3 = new Timer();
                this.g = timer3;
                timer3.schedule(new a(), 0L, 50L);
            } catch (Exception e) {
                e.printStackTrace();
            }
            Runnable runnable3 = this.b;
            if (runnable3 != null) {
                this.a.removeCallbacks(runnable3);
                this.b = null;
            }
            b bVar = new b(rawX, rawY);
            this.b = bVar;
            this.a.removeCallbacks(bVar);
            this.a.postDelayed(this.b, 1000L);
        }
        return true;
    }

    public void setOnZoomOrMoveListener(c cVar) {
        this.m = cVar;
    }

    public void setSetRx(boolean z) {
        this.k = z;
    }

    public void setTier(String str) {
        this.l = str;
    }

    public YkqZoomMoveGestureView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YkqZoomMoveGestureView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Handler(Looper.myLooper());
        this.f224f = new Vector<>();
        this.h = 1.0f;
        this.i = -1.0f;
        this.j = new DecimalFormat("#.####");
    }
}
