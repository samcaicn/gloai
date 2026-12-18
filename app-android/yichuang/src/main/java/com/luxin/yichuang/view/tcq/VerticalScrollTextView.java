package com.luxin.yichuang.view.tcq;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.media.AudioRecord;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.k2fsa.sherpa.onnx.EndpointConfig;
import com.k2fsa.sherpa.onnx.EndpointRule;
import com.k2fsa.sherpa.onnx.OnlineModelConfig;
import com.k2fsa.sherpa.onnx.OnlineRecognizer;
import com.k2fsa.sherpa.onnx.OnlineRecognizerConfig;
import com.k2fsa.sherpa.onnx.OnlineStream;
import com.k2fsa.sherpa.onnx.OnlineTransducerModelConfig;
import com.luxin.yichuang.app.MyApp;
import com.luxin.yichuang.service.MicRecordForegroundService;
import com.luxin.yichuang.view.tcq.VerticalScrollTextView;
import glide.r_.a.q.y.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VerticalScrollTextView extends TextView implements View.OnTouchListener {
    public GestureDetector A;
    public OnlineStream B;
    public ScrollMode C;
    public k D;
    public int E;
    public boolean F;
    public long G;
    public int H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public volatile boolean O;
    public Thread P;
    public OnlineRecognizer Q;
    public float R;
    public h S;
    public MicRecordForegroundService T;
    public ServiceConnection U;
    public float a;
    public List<g> b;
    public Paint c;
    public int d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f248f;
    public float g;
    public f h;
    public String i;
    public float j;
    public long k;
    public float l;
    public boolean m;
    public int n;
    public int o;
    public float p;
    public int q;
    public boolean r;
    public volatile boolean s;
    public final Object t;
    public boolean u;
    public float v;
    public float w;
    public StaticLayout x;
    public int y;
    public int z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum ScrollMode {
        CONSTANT_SPEED,
        SPEECH_RECOGNITION,
        PREVIEW
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            VerticalScrollTextView.this.K();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends Thread {
        public b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            VerticalScrollTextView.this.K();
            if (VerticalScrollTextView.this.B == null) {
                VerticalScrollTextView verticalScrollTextView = VerticalScrollTextView.this;
                verticalScrollTextView.B = verticalScrollTextView.Q.createStream("");
            }
            if (VerticalScrollTextView.this.T != null) {
                VerticalScrollTextView.this.T.g(VerticalScrollTextView.this.Q, VerticalScrollTextView.this.B);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            VerticalScrollTextView.this.N = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            VerticalScrollTextView.this.N = false;
            VerticalScrollTextView verticalScrollTextView = VerticalScrollTextView.this;
            verticalScrollTextView.a = verticalScrollTextView.M;
            VerticalScrollTextView.this.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            VerticalScrollTextView.this.N = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends GestureDetector.SimpleOnGestureListener {
        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (VerticalScrollTextView.this.S == null) {
                return true;
            }
            VerticalScrollTextView.this.S.c();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements ServiceConnection {
        public e() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MicRecordForegroundService.a aVar = (MicRecordForegroundService.a) iBinder;
            if (aVar != null) {
                VerticalScrollTextView.this.T = aVar.a();
                VerticalScrollTextView.this.f0();
                VerticalScrollTextView.this.T.i(VerticalScrollTextView.this);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f extends Thread {
        public final Object a = new Object();
        public boolean b = false;

        public f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public /* synthetic */ void g() {
            VerticalScrollTextView.this.invalidate();
        }

        public final float a() {
            if (VerticalScrollTextView.this.j <= 0.0f) {
                return 1.0f;
            }
            return Math.max(0.5f, Math.min(b("M"), b("一")) / VerticalScrollTextView.this.j);
        }

        public final int b(String str) {
            int width;
            if (TextUtils.isEmpty(str) || VerticalScrollTextView.this.getPaint() == null) {
                return (int) VerticalScrollTextView.this.p;
            }
            float measureText = VerticalScrollTextView.this.getPaint().measureText(str);
            if (measureText > 0.0f && (width = (VerticalScrollTextView.this.getWidth() - VerticalScrollTextView.this.getPaddingLeft()) - VerticalScrollTextView.this.getPaddingRight()) > 0) {
                return Math.max(1, Math.min((int) (width / measureText), 200));
            }
            return (int) VerticalScrollTextView.this.p;
        }

        public final float c() {
            String str;
            if (VerticalScrollTextView.this.b == null || VerticalScrollTextView.this.b.isEmpty()) {
                return VerticalScrollTextView.this.p / VerticalScrollTextView.this.j;
            }
            int d = d();
            if (d < 0 || d >= VerticalScrollTextView.this.b.size() || (str = ((g) VerticalScrollTextView.this.b.get(d)).a) == null) {
                return VerticalScrollTextView.this.p / VerticalScrollTextView.this.j;
            }
            int length = str.length();
            return length == 0 ? a() / 5.0f : length <= 10 ? Math.max(0.5f, (length / VerticalScrollTextView.this.j) / 1.5f) : Math.max(0.8f, Math.min(length / VerticalScrollTextView.this.j, 8.0f));
        }

        public final int d() {
            if (VerticalScrollTextView.this.q <= 0) {
                return 0;
            }
            return Math.min(((int) Math.max(0.0f, ((-VerticalScrollTextView.this.a) - VerticalScrollTextView.this.e) / VerticalScrollTextView.this.getActualLineHeight())) + 1, VerticalScrollTextView.this.b != null ? VerticalScrollTextView.this.b.size() - 1 : 0);
        }

        public boolean e() {
            return this.b;
        }

        public void h() {
            synchronized (this.a) {
                try {
                    this.a.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        public void i() {
            this.b = true;
        }

        public void j() {
            this.b = false;
            synchronized (this.a) {
                this.a.notifyAll();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                while (this.b) {
                    h();
                }
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    long j = currentTimeMillis - VerticalScrollTextView.this.k;
                    VerticalScrollTextView.this.k = currentTimeMillis;
                    if (j <= 0) {
                        j = 16;
                    }
                    if (VerticalScrollTextView.this.C == ScrollMode.SPEECH_RECOGNITION) {
                        if (VerticalScrollTextView.this.j > 0.0f && VerticalScrollTextView.this.getWidth() > 0) {
                            float f2 = VerticalScrollTextView.this.p / VerticalScrollTextView.this.j;
                            if (f2 <= 0.0f) {
                                f2 = 1.0f;
                            }
                            if (VerticalScrollTextView.this.q <= 0) {
                                VerticalScrollTextView verticalScrollTextView = VerticalScrollTextView.this;
                                verticalScrollTextView.q = (int) verticalScrollTextView.getPaint().getTextSize();
                            }
                            float f3 = (VerticalScrollTextView.this.q / f2) * 0.33f * (((float) j) / 1000.0f);
                            long s = VerticalScrollTextView.this.D != null ? VerticalScrollTextView.this.D.s() : 0L;
                            long j2 = currentTimeMillis - s;
                            if ((s == 0 || j2 > 3000) && f3 > 0.0f) {
                                VerticalScrollTextView.this.a -= f3;
                            }
                        }
                    } else if (VerticalScrollTextView.this.j > 0.0f && VerticalScrollTextView.this.getWidth() > 0) {
                        if (VerticalScrollTextView.this.q <= 0) {
                            VerticalScrollTextView verticalScrollTextView2 = VerticalScrollTextView.this;
                            verticalScrollTextView2.q = (int) verticalScrollTextView2.getPaint().getTextSize();
                        }
                        float actualLineHeight = (VerticalScrollTextView.this.getActualLineHeight() / c()) * (((float) j) / 1000.0f);
                        if (actualLineHeight > 0.0f) {
                            VerticalScrollTextView.this.l += actualLineHeight;
                            VerticalScrollTextView.this.o0();
                        }
                    }
                    if (VerticalScrollTextView.this.b != null && VerticalScrollTextView.this.b.size() > 2) {
                        float size = (VerticalScrollTextView.this.b.size() - 2) * VerticalScrollTextView.this.getActualLineHeight();
                        if ((-VerticalScrollTextView.this.a) > size) {
                            VerticalScrollTextView.this.a = -size;
                            i();
                            VerticalScrollTextView verticalScrollTextView3 = VerticalScrollTextView.this;
                            verticalScrollTextView3.r = false;
                            if (verticalScrollTextView3.S != null) {
                                VerticalScrollTextView.this.S.d();
                            }
                        }
                    }
                    VerticalScrollTextView.this.post(new Runnable() { // from class: glide.r_.a.q.y.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            VerticalScrollTextView.f.this.g();
                        }
                    });
                    Thread.sleep(16L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class g {
        public String a;

        public g(String str, int i, int i2, int i3) {
            this.a = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h {
        void a(String str, int i, boolean z);

        void b();

        void c();

        void d();

        void onClick();
    }

    public VerticalScrollTextView(Context context) {
        super(context);
        this.a = 0.0f;
        this.e = 0.0f;
        this.f248f = 1.3f;
        this.g = 38.0f;
        this.i = "";
        this.j = 7.0f;
        this.l = 0.0f;
        this.m = true;
        this.n = 0;
        this.o = 0;
        this.r = false;
        this.s = false;
        this.t = new Object();
        this.u = false;
        this.y = -7829368;
        this.z = -16777216;
        this.C = ScrollMode.CONSTANT_SPEED;
        this.E = 3;
        this.F = true;
        this.G = 0L;
        this.H = 2;
        this.I = true;
        this.J = 0;
        this.K = -1;
        this.M = 0.0f;
        this.O = false;
        this.R = 0.0f;
        J();
    }

    public VerticalScrollTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0.0f;
        this.e = 0.0f;
        this.f248f = 1.3f;
        this.g = 38.0f;
        this.i = "";
        this.j = 7.0f;
        this.l = 0.0f;
        this.m = true;
        this.n = 0;
        this.o = 0;
        this.r = false;
        this.s = false;
        this.t = new Object();
        this.u = false;
        this.y = -7829368;
        this.z = -16777216;
        this.C = ScrollMode.CONSTANT_SPEED;
        this.E = 3;
        this.F = true;
        this.G = 0L;
        this.H = 2;
        this.I = true;
        this.J = 0;
        this.K = -1;
        this.M = 0.0f;
        this.O = false;
        this.R = 0.0f;
        J();
    }

    public VerticalScrollTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0.0f;
        this.e = 0.0f;
        this.f248f = 1.3f;
        this.g = 38.0f;
        this.i = "";
        this.j = 7.0f;
        this.l = 0.0f;
        this.m = true;
        this.n = 0;
        this.o = 0;
        this.r = false;
        this.s = false;
        this.t = new Object();
        this.u = false;
        this.y = -7829368;
        this.z = -16777216;
        this.C = ScrollMode.CONSTANT_SPEED;
        this.E = 3;
        this.F = true;
        this.G = 0L;
        this.H = 2;
        this.I = true;
        this.J = 0;
        this.K = -1;
        this.M = 0.0f;
        this.O = false;
        this.R = 0.0f;
        J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void O(ValueAnimator valueAnimator) {
        try {
            this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            invalidate();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void S(k.c cVar) {
        try {
            p0(cVar.b, cVar.c);
            invalidate();
            G();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void U() {
        try {
            invalidate();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void W() {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void Y() {
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void a0() {
        AudioRecord audioRecord = null;
        try {
            try {
                try {
                    glide.w_.a.m.a.b("aatt", "initializeSherpa");
                    K();
                    OnlineRecognizer onlineRecognizer = this.Q;
                    if (onlineRecognizer == null) {
                        return;
                    }
                    if (this.B == null) {
                        this.B = onlineRecognizer.createStream("");
                    }
                    int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                    if (ContextCompat.checkSelfPermission(getContext(), "android.permission.RECORD_AUDIO") != 0) {
                        return;
                    }
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, minBufferSize * 2);
                    try {
                        audioRecord2.startRecording();
                        double d2 = 16000;
                        int i = (int) (0.1d * d2);
                        short[] sArr = new short[i];
                        glide.w_.a.m.a.b("aatt", "启动线程：——isRecording" + this.O);
                        while (this.O) {
                            if (!this.s) {
                                synchronized (this.t) {
                                    try {
                                        this.t.wait();
                                    } catch (InterruptedException unused) {
                                    }
                                }
                            }
                            int read = audioRecord2.read(sArr, 0, i);
                            if (read > 0) {
                                float[] fArr = new float[read];
                                for (int i2 = 0; i2 < read; i2++) {
                                    fArr[i2] = sArr[i2] / 32768.0f;
                                }
                                this.B.acceptWaveform(fArr, 16000);
                                while (this.Q.isReady(this.B)) {
                                    this.Q.decode(this.B);
                                }
                                boolean isEndpoint = this.Q.isEndpoint(this.B);
                                String text = this.Q.getResult(this.B).getText();
                                if (!TextUtils.isEmpty(text) && this.C == ScrollMode.SPEECH_RECOGNITION) {
                                    b0(text, false);
                                }
                                if (isEndpoint) {
                                    this.B.acceptWaveform(new float[(int) (0.8d * d2)], 16000);
                                    while (this.Q.isReady(this.B)) {
                                        this.Q.decode(this.B);
                                    }
                                    String text2 = this.Q.getResult(this.B).getText();
                                    if (!TextUtils.isEmpty(text2) && this.C == ScrollMode.SPEECH_RECOGNITION) {
                                        b0(text2, true);
                                    }
                                    this.Q.reset(this.B);
                                }
                            }
                        }
                        if (audioRecord2.getRecordingState() == 3) {
                            audioRecord2.stop();
                        }
                        audioRecord2.release();
                    } catch (Exception e2) {
                        e = e2;
                        audioRecord = audioRecord2;
                        e.printStackTrace();
                        if (audioRecord != null) {
                            if (audioRecord.getRecordingState() == 3) {
                                audioRecord.stop();
                            }
                            audioRecord.release();
                        }
                    } catch (Throwable th) {
                        th = th;
                        audioRecord = audioRecord2;
                        if (audioRecord != null) {
                            try {
                                if (audioRecord.getRecordingState() == 3) {
                                    audioRecord.stop();
                                }
                                audioRecord.release();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception unused3) {
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getActualLineHeight() {
        float f2 = this.q * this.f248f;
        return f2 <= 0.0f ? ((int) getPaint().getTextSize()) * 1.3f : f2;
    }

    private float getTextBaselineOffset() {
        return this.q * 0.8f;
    }

    public final void A(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        float f2 = i2 / i;
        this.a *= f2;
        if (this.C == ScrollMode.CONSTANT_SPEED) {
            float f3 = this.l;
            this.l = f2 * f3;
            g0("FontSize", "Adjusted totalScrolledDistance: " + f3 + " → " + this.l);
        }
        ScrollMode scrollMode = ScrollMode.PREVIEW;
        k kVar = this.D;
        if (kVar != null) {
            kVar.G(this.n, this.o);
        }
        d0();
    }

    public final void B(float f2, float f3) {
        if (this.q <= 0) {
            return;
        }
        float f4 = f3 / f2;
        this.a *= f4;
        if (this.C == ScrollMode.CONSTANT_SPEED) {
            this.l *= f4;
        }
        ScrollMode scrollMode = ScrollMode.PREVIEW;
        k kVar = this.D;
        if (kVar != null) {
            kVar.G(this.n, this.o);
        }
        d0();
    }

    public final void C() {
        List<g> list = this.b;
        if (list == null || list.isEmpty()) {
            return;
        }
        float actualLineHeight = getActualLineHeight();
        if (this.m) {
            this.l = this.n * actualLineHeight;
        } else {
            this.l = (actualLineHeight * 3.0f) + (-this.a);
        }
    }

    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public final void M(final float f2) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            post(new Runnable() { // from class: glide.r_.a.q.y.e
                @Override // java.lang.Runnable
                public final void run() {
                    VerticalScrollTextView.this.M(f2);
                }
            });
            return;
        }
        try {
            if (Math.abs(f2 - this.M) < 5.0f) {
                return;
            }
            this.M = f2;
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.L.cancel();
            }
            float abs = Math.abs(this.M - this.a);
            if (getActualLineHeight() <= 0.0f) {
                this.a = this.M;
                invalidate();
                return;
            }
            long min = Math.min(Math.max((abs / r1) * 300.0f, 150L), 800L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, this.M);
            this.L = ofFloat;
            ofFloat.setDuration(min);
            this.L.setInterpolator(new DecelerateInterpolator(1.5f));
            this.L.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: glide.r_.a.q.y.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    VerticalScrollTextView.this.O(valueAnimator2);
                }
            });
            this.L.addListener(new c());
            this.L.start();
        } catch (Exception unused) {
            this.a = f2;
            this.M = f2;
            invalidate();
        }
    }

    public final void E() {
        if (getWidth() > 0) {
            TextPaint paint = getPaint();
            float max = Math.max(paint.measureText("一"), paint.measureText("M"));
            if (max <= 0.0f) {
                max = 0.6f * paint.getTextSize();
            }
            float width = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / max;
            this.p = width;
            if (width <= 0.0f) {
                this.p = 20.0f;
            }
            this.q = I(getPaint().getTextSize());
        }
    }

    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void Q() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            post(new Runnable() { // from class: glide.r_.a.q.y.j
                @Override // java.lang.Runnable
                public final void run() {
                    VerticalScrollTextView.this.Q();
                }
            });
            return;
        }
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.L.cancel();
    }

    public final void G() {
        h hVar;
        List<g> list = this.b;
        if (list == null || list.isEmpty()) {
            return;
        }
        g gVar = this.b.get(r0.size() - 1);
        if (gVar == null || gVar.a == null || this.n != this.b.size() - 1 || this.o < gVar.a.length() || (hVar = this.S) == null) {
            return;
        }
        hVar.d();
    }

    public final void H(Canvas canvas, Paint paint, g gVar, int i, float f2) {
        String str = gVar.a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int max = Math.max(0, Math.min(this.o, str.length()));
        if (max > 0) {
            String substring = str.substring(0, max);
            paint.setColor(this.y);
            canvas.drawText(substring, 0.0f, f2, paint);
        }
        if (max < str.length()) {
            String substring2 = str.substring(max);
            float measureText = max > 0 ? paint.measureText(str.substring(0, max)) : 0.0f;
            paint.setColor(this.z);
            canvas.drawText(substring2, measureText, f2, paint);
        }
    }

    public int I(float f2) {
        int i = this.d;
        if (i > 0) {
            return i;
        }
        Paint paint = new Paint();
        paint.setTextSize(f2);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
    }

    public final void J() {
        setFocusable(true);
        Paint paint = new Paint();
        this.c = paint;
        paint.setTextSize(this.g * getResources().getDisplayMetrics().scaledDensity);
        this.c.setAntiAlias(true);
        this.c.setTypeface(Typeface.DEFAULT);
        if (getPaint() != null) {
            getPaint().setTextSize(this.g * getResources().getDisplayMetrics().scaledDensity);
            int textSize = (int) getPaint().getTextSize();
            this.q = textSize;
            this.d = textSize;
        }
        setOnTouchListener(this);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.D = new k();
        this.A = new GestureDetector(getContext(), new d());
    }

    public final void K() {
        if (this.Q != null) {
            return;
        }
        String str = getContext().getFilesDir().getAbsolutePath() + File.separator + "sherpa-onnx-streaming-zipformer-bilingual-zh-en-2023-02-20";
        File file = new File(str);
        if (!file.exists() || file.length() <= 0) {
            return;
        }
        OnlineTransducerModelConfig onlineTransducerModelConfig = new OnlineTransducerModelConfig();
        onlineTransducerModelConfig.setEncoder(str + "/encoder-epoch-99-avg-1.int8.onnx");
        onlineTransducerModelConfig.setDecoder(str + "/decoder-epoch-99-avg-1.onnx");
        onlineTransducerModelConfig.setJoiner(str + "/joiner-epoch-99-avg-1.onnx");
        OnlineModelConfig onlineModelConfig = new OnlineModelConfig();
        onlineModelConfig.setTransducer(onlineTransducerModelConfig);
        onlineModelConfig.setTokens(str + "/tokens.txt");
        onlineModelConfig.setModelType("zipformer");
        onlineModelConfig.setDebug(true);
        EndpointConfig endpointConfig = new EndpointConfig();
        EndpointRule endpointRule = new EndpointRule(true, 1.2f, 0.0f);
        EndpointRule endpointRule2 = new EndpointRule(true, 0.7f, 0.0f);
        EndpointRule endpointRule3 = new EndpointRule(true, 0.0f, 12.0f);
        endpointConfig.setRule1(endpointRule);
        endpointConfig.setRule2(endpointRule2);
        endpointConfig.setRule3(endpointRule3);
        OnlineRecognizerConfig onlineRecognizerConfig = new OnlineRecognizerConfig();
        onlineRecognizerConfig.setEndpointConfig(endpointConfig);
        onlineRecognizerConfig.setModelConfig(onlineModelConfig);
        this.Q = new OnlineRecognizer(null, onlineRecognizerConfig);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc A[Catch: Exception -> 0x00f7, TryCatch #0 {Exception -> 0x00f7, blocks: (B:2:0x0000, B:4:0x0008, B:9:0x0010, B:12:0x0019, B:14:0x001d, B:16:0x003c, B:18:0x0040, B:22:0x0048, B:24:0x0050, B:27:0x0057, B:30:0x005f, B:32:0x0067, B:33:0x006f, B:35:0x0074, B:37:0x0078, B:39:0x007c, B:41:0x0080, B:44:0x00a9, B:46:0x00bc, B:48:0x00d5, B:50:0x00dc, B:51:0x00de, B:53:0x00e4, B:55:0x00ed, B:57:0x00cb, B:59:0x0088, B:63:0x0095, B:67:0x009b, B:69:0x009f, B:74:0x00af, B:77:0x006d), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5 A[Catch: Exception -> 0x00f7, TryCatch #0 {Exception -> 0x00f7, blocks: (B:2:0x0000, B:4:0x0008, B:9:0x0010, B:12:0x0019, B:14:0x001d, B:16:0x003c, B:18:0x0040, B:22:0x0048, B:24:0x0050, B:27:0x0057, B:30:0x005f, B:32:0x0067, B:33:0x006f, B:35:0x0074, B:37:0x0078, B:39:0x007c, B:41:0x0080, B:44:0x00a9, B:46:0x00bc, B:48:0x00d5, B:50:0x00dc, B:51:0x00de, B:53:0x00e4, B:55:0x00ed, B:57:0x00cb, B:59:0x0088, B:63:0x0095, B:67:0x009b, B:69:0x009f, B:74:0x00af, B:77:0x006d), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e4 A[Catch: Exception -> 0x00f7, TryCatch #0 {Exception -> 0x00f7, blocks: (B:2:0x0000, B:4:0x0008, B:9:0x0010, B:12:0x0019, B:14:0x001d, B:16:0x003c, B:18:0x0040, B:22:0x0048, B:24:0x0050, B:27:0x0057, B:30:0x005f, B:32:0x0067, B:33:0x006f, B:35:0x0074, B:37:0x0078, B:39:0x007c, B:41:0x0080, B:44:0x00a9, B:46:0x00bc, B:48:0x00d5, B:50:0x00dc, B:51:0x00de, B:53:0x00e4, B:55:0x00ed, B:57:0x00cb, B:59:0x0088, B:63:0x0095, B:67:0x009b, B:69:0x009f, B:74:0x00af, B:77:0x006d), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ed A[Catch: Exception -> 0x00f7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f7, blocks: (B:2:0x0000, B:4:0x0008, B:9:0x0010, B:12:0x0019, B:14:0x001d, B:16:0x003c, B:18:0x0040, B:22:0x0048, B:24:0x0050, B:27:0x0057, B:30:0x005f, B:32:0x0067, B:33:0x006f, B:35:0x0074, B:37:0x0078, B:39:0x007c, B:41:0x0080, B:44:0x00a9, B:46:0x00bc, B:48:0x00d5, B:50:0x00dc, B:51:0x00de, B:53:0x00e4, B:55:0x00ed, B:57:0x00cb, B:59:0x0088, B:63:0x0095, B:67:0x009b, B:69:0x009f, B:74:0x00af, B:77:0x006d), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cb A[Catch: Exception -> 0x00f7, TryCatch #0 {Exception -> 0x00f7, blocks: (B:2:0x0000, B:4:0x0008, B:9:0x0010, B:12:0x0019, B:14:0x001d, B:16:0x003c, B:18:0x0040, B:22:0x0048, B:24:0x0050, B:27:0x0057, B:30:0x005f, B:32:0x0067, B:33:0x006f, B:35:0x0074, B:37:0x0078, B:39:0x007c, B:41:0x0080, B:44:0x00a9, B:46:0x00bc, B:48:0x00d5, B:50:0x00dc, B:51:0x00de, B:53:0x00e4, B:55:0x00ed, B:57:0x00cb, B:59:0x0088, B:63:0x0095, B:67:0x009b, B:69:0x009f, B:74:0x00af, B:77:0x006d), top: B:1:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b0(java.lang.String r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.tcq.VerticalScrollTextView.b0(java.lang.String, boolean):void");
    }

    public void c0() {
        this.k = System.currentTimeMillis();
        if (this.C == ScrollMode.SPEECH_RECOGNITION) {
            setStartVoice(true);
            return;
        }
        this.r = true;
        f fVar = this.h;
        if (fVar == null || !fVar.e()) {
            return;
        }
        this.h.j();
    }

    public void d0() {
        if (this.C != ScrollMode.CONSTANT_SPEED) {
            return;
        }
        float actualLineHeight = getActualLineHeight();
        if (actualLineHeight <= 0.0f) {
            return;
        }
        if (this.m) {
            this.l = this.n * actualLineHeight;
        } else {
            this.l = (actualLineHeight * 3.0f) + (-this.a);
        }
    }

    public void e0() {
        this.r = false;
        f fVar = this.h;
        if (fVar != null) {
            fVar.i();
        }
        this.l = 0.0f;
        this.m = true;
        this.n = 0;
        this.o = 0;
        this.a = 0.0f;
        this.M = 0.0f;
        P();
        this.k = 0L;
        k kVar = this.D;
        if (kVar != null) {
            kVar.F();
            this.D.G(0, 0);
        }
        if (this.s) {
            this.s = false;
        }
        post(new Runnable() { // from class: glide.r_.a.q.y.c
            @Override // java.lang.Runnable
            public final void run() {
                VerticalScrollTextView.this.W();
            }
        });
    }

    public void f0() {
        new b().start();
    }

    public final void g0(String str, String str2) {
        Log.d(str, str2);
    }

    public float getCurrentSpeechSpeed() {
        k kVar = this.D;
        return kVar != null ? kVar.q() : this.j;
    }

    public float getLineSpacing() {
        return this.f248f;
    }

    public float getOffset() {
        return this.a;
    }

    public boolean getScroll() {
        return this.r;
    }

    public ScrollMode getScrollMode() {
        return this.C;
    }

    public boolean getScrolledToTop() {
        return this.a == 0.0f;
    }

    public int getSpeechMatchLookAheadLines() {
        return this.E;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        return this.i;
    }

    @Override // android.widget.TextView
    public float getTextSize() {
        return this.g;
    }

    public float getTopMargin() {
        return this.e;
    }

    public final void h0() {
        glide.w_.a.m.a.b("aatt", "startAudioRecording");
        if (this.O) {
            return;
        }
        this.O = true;
        Thread thread = new Thread(new Runnable() { // from class: glide.r_.a.q.y.d
            @Override // java.lang.Runnable
            public final void run() {
                VerticalScrollTextView.this.a0();
            }
        });
        this.P = thread;
        thread.start();
    }

    public void i0() {
        j0(false);
    }

    public void j0(boolean z) {
        this.r = true;
        this.k = System.currentTimeMillis();
        ScrollMode scrollMode = this.C;
        if (scrollMode != ScrollMode.PREVIEW && !z) {
            if (scrollMode == ScrollMode.CONSTANT_SPEED) {
                this.l = 0.0f;
                this.m = true;
            }
            this.n = 0;
            this.o = 0;
            this.a = 0.0f;
        } else if (z && scrollMode == ScrollMode.CONSTANT_SPEED) {
            C();
        }
        f fVar = this.h;
        if (fVar == null) {
            f fVar2 = new f();
            this.h = fVar2;
            fVar2.start();
        } else if (fVar.e()) {
            this.h.j();
        }
    }

    public void k0(boolean z) {
        if (this.C == ScrollMode.SPEECH_RECOGNITION) {
            this.n = 0;
            this.o = 0;
            this.a = 0.0f;
            k kVar = this.D;
            if (kVar != null) {
                kVar.F();
                this.D.G(0, 0);
            }
            if (!z) {
                h0();
                return;
            }
            MyApp q = MyApp.q();
            Intent intent = new Intent(q, (Class<?>) MicRecordForegroundService.class);
            if (this.U == null) {
                this.U = new e();
            }
            q.bindService(intent, this.U, 1);
        }
    }

    public void l0() {
        if (this.C == ScrollMode.SPEECH_RECOGNITION) {
            setStartVoice(false);
            return;
        }
        this.r = false;
        f fVar = this.h;
        if (fVar != null) {
            fVar.i();
        }
    }

    public void m0() {
        this.O = false;
        MicRecordForegroundService micRecordForegroundService = this.T;
        if (micRecordForegroundService == null || this.U == null) {
            return;
        }
        micRecordForegroundService.h(false);
        MyApp.q().unbindService(this.U);
        this.T = null;
        this.U = null;
    }

    public final void n0() {
        int height;
        int min;
        List<g> list = this.b;
        if (list == null || list.isEmpty() || this.q <= 0 || (height = getHeight()) <= 0) {
            return;
        }
        float actualLineHeight = getActualLineHeight();
        int max = (int) Math.max(0.0f, ((-this.a) - this.e) / actualLineHeight);
        float f2 = height;
        boolean z = Math.min((int) Math.max(0.0f, (((-this.a) - this.e) + f2) / actualLineHeight), this.b.size() - 1) >= this.b.size() - 1 && (this.e + (((float) this.b.size()) * actualLineHeight)) + this.a <= f2;
        if (!z) {
            min = max < 3 ? Math.min(max + 1, this.b.size() - 1) : max + 3;
        } else if (max < 3) {
            min = Math.min(max + 1, this.b.size() - 1);
        } else {
            min = max + 3;
            if (min >= this.b.size()) {
                min = this.b.size() - 1;
            }
        }
        int max2 = Math.max(0, Math.min(min, this.b.size() - 1));
        int i = this.n;
        if (max2 != i) {
            this.n = max2;
            if (max2 < i) {
                this.o = 0;
            } else if (z && max2 == this.b.size() - 1) {
                String str = this.b.get(max2).a;
                this.o = str != null ? str.length() : 0;
            } else {
                this.o = 0;
            }
            k kVar = this.D;
            if (kVar != null) {
                kVar.G(this.n, this.o);
            }
        }
        if (this.C == ScrollMode.SPEECH_RECOGNITION) {
            this.G = System.currentTimeMillis();
        }
    }

    public final void o0() {
        List<g> list = this.b;
        if (list == null || list.isEmpty() || this.C == ScrollMode.SPEECH_RECOGNITION) {
            return;
        }
        float actualLineHeight = getActualLineHeight();
        if (!this.m) {
            float f2 = -(this.l - (3.0f * actualLineHeight));
            this.a = f2;
            this.n = Math.max(2, Math.min(((int) Math.max(0.0f, ((-f2) - this.e) / actualLineHeight)) + 2, this.b.size() - 1));
            this.o = 0;
            return;
        }
        if (this.b.size() < 3) {
            this.n = Math.min((int) (this.l / actualLineHeight), this.b.size() - 1);
            this.o = 0;
            return;
        }
        float f3 = this.l;
        int i = (int) (f3 / actualLineHeight);
        if (i <= 2) {
            this.n = i;
            this.o = 0;
        } else if (i == 3) {
            this.m = false;
            this.n = 3;
            this.a = -(f3 - (actualLineHeight * 3.0f));
        } else {
            this.m = false;
            this.n = i;
            this.a = -(f3 - (actualLineHeight * 3.0f));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        new a().start();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m0();
        OnlineStream onlineStream = this.B;
        if (onlineStream != null) {
            onlineStream.release();
            this.B = null;
        }
        OnlineRecognizer onlineRecognizer = this.Q;
        if (onlineRecognizer != null) {
            onlineRecognizer.release();
            this.Q = null;
        }
        f fVar = this.h;
        if (fVar != null) {
            fVar.i();
        }
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.L.cancel();
        this.L = null;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        List<g> list = this.b;
        if (list == null || list.isEmpty() || this.x == null) {
            return;
        }
        TextPaint paint = getPaint();
        paint.setTextAlign(Paint.Align.LEFT);
        Paint paint2 = this.c;
        paint2.setTextAlign(Paint.Align.LEFT);
        paint2.setTextSize(paint.getTextSize());
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop() + this.a);
        float actualLineHeight = getActualLineHeight();
        int max = Math.max(0, Math.min((int) Math.floor(((-this.a) - this.e) / actualLineHeight), this.b.size() - 1));
        int ceil = ((int) Math.ceil(((getHeight() - getPaddingTop()) - getPaddingBottom()) / actualLineHeight)) + 1;
        for (int i2 = 0; i2 < ceil; i2++) {
            int i3 = max + i2;
            if (i3 >= this.b.size()) {
                break;
            }
            g gVar = this.b.get(i3);
            float textBaselineOffset = this.e + (i3 * actualLineHeight) + getTextBaselineOffset();
            ScrollMode scrollMode = this.C;
            if (scrollMode == ScrollMode.PREVIEW) {
                paint2.setColor(this.z);
                canvas.drawText(gVar.a, 0.0f, textBaselineOffset, paint2);
            } else if (scrollMode != ScrollMode.CONSTANT_SPEED) {
                long j = this.G;
                if (j > 0 && i3 == this.n) {
                    H(canvas, paint2, gVar, i3, textBaselineOffset);
                } else if (j <= 0 || i3 >= (i = this.n)) {
                    paint2.setColor(this.z);
                    canvas.drawText(gVar.a, 0.0f, textBaselineOffset, paint2);
                } else if (i3 >= Math.max(0, i - 3)) {
                    paint2.setColor(this.y);
                    canvas.drawText(gVar.a, 0.0f, textBaselineOffset, paint2);
                } else {
                    paint2.setColor(this.z);
                    canvas.drawText(gVar.a, 0.0f, textBaselineOffset, paint2);
                }
            } else if (this.l <= 0.0f || i3 > this.n) {
                paint2.setColor(this.z);
                canvas.drawText(gVar.a, 0.0f, textBaselineOffset, paint2);
            } else {
                paint2.setColor(this.y);
                canvas.drawText(gVar.a, 0.0f, textBaselineOffset, paint2);
            }
        }
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        r0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r5 != 3) goto L49;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r5, android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.tcq.VerticalScrollTextView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void p0(int i, int i2) {
        float size;
        try {
            List<g> list = this.b;
            if (list != null && !list.isEmpty() && i >= 0 && i < this.b.size()) {
                float actualLineHeight = getActualLineHeight();
                float f2 = 0.0f;
                if (actualLineHeight <= 0.0f) {
                    return;
                }
                if (i > 2) {
                    float min = Math.min(0.0f, (-(i - 2)) * actualLineHeight);
                    if (this.b.size() > 3) {
                        if (this.e == 0.0f) {
                            size = ((this.b.size() - 4) * actualLineHeight) + getTextBaselineOffset();
                        } else {
                            size = ((this.b.size() - 3) * actualLineHeight) - (this.e * 0.5f);
                        }
                        f2 = Math.max(-size, min);
                    } else {
                        f2 = min;
                    }
                }
                L(f2);
            }
        } catch (Exception unused) {
        }
    }

    public final void q0() {
        if (this.D == null || this.b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<g> it = this.b.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a);
        }
        this.D.J(arrayList);
        this.D.H(this.E);
    }

    public final void r0() {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.clear();
        if (TextUtils.isEmpty(this.i) || getWidth() <= 0) {
            this.x = null;
            return;
        }
        TextPaint textPaint = new TextPaint(getPaint());
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        if (Build.VERSION.SDK_INT >= 23) {
            String str = this.i;
            this.x = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, width).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
        } else {
            this.x = new StaticLayout(this.i, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        for (int i = 0; i < this.x.getLineCount(); i++) {
            int lineStart = this.x.getLineStart(i);
            int lineEnd = this.x.getLineEnd(i);
            this.b.add(new g(this.i.substring(lineStart, lineEnd).replace("\n", ""), lineStart, lineEnd, i));
        }
        if (this.b.size() > 0 && this.d <= 0) {
            this.d = this.x.getHeight() / this.x.getLineCount();
        }
        E();
        q0();
    }

    public void setBackwardJumpFilteringEnabled(boolean z) {
        this.I = z;
    }

    public void setCharsPerSecond(float f2) {
        this.j = f2;
        glide.w_.a.m.a.b("aatt", "charsPerSecond:" + f2);
    }

    public void setCurrentRotation(float f2) {
        this.R = f2;
    }

    public void setHighLightColor(int i) {
        this.z = i;
        this.c.setColor(i);
        this.y = z(this.z, 0.4f);
        post(new Runnable() { // from class: glide.r_.a.q.y.g
            @Override // java.lang.Runnable
            public final void run() {
                VerticalScrollTextView.this.Y();
            }
        });
    }

    public void setJumpFilteringEnabled(boolean z) {
        this.F = z;
    }

    public void setLineSpacing(float f2) {
        float f3 = this.f248f;
        float max = Math.max(1.0f, f2);
        this.f248f = max;
        if (Math.abs(f3 - max) > 0.01f) {
            B(f3, this.f248f);
        }
        invalidate();
    }

    public void setOffset(float f2) {
        this.a = f2;
        invalidate();
    }

    public void setOnClickListener(h hVar) {
        this.S = hVar;
        if (hVar != null) {
            this.D.I(hVar);
        }
    }

    public void setReadColor(int i) {
        this.y = i;
    }

    public void setScrollMode(ScrollMode scrollMode) {
        this.C = scrollMode;
        if (scrollMode != ScrollMode.SPEECH_RECOGNITION) {
            this.O = false;
        }
    }

    public void setSpeechMatchLookAheadLines(int i) {
        int max = Math.max(1, i);
        this.E = max;
        k kVar = this.D;
        if (kVar != null) {
            kVar.H(max);
        }
    }

    public void setStablePositionThreshold(int i) {
        this.H = Math.max(1, i);
    }

    public void setStartVoice(boolean z) {
        MicRecordForegroundService micRecordForegroundService = this.T;
        if (micRecordForegroundService != null) {
            micRecordForegroundService.h(z);
        }
        synchronized (this.t) {
            this.s = z;
            if (this.s) {
                this.t.notifyAll();
            }
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.i = charSequence != null ? charSequence.toString() : "";
        if (getPaint() != null) {
            getPaint().setTextSize(this.g * getResources().getDisplayMetrics().scaledDensity);
            int textSize = (int) getPaint().getTextSize();
            this.q = textSize;
            this.d = textSize;
        }
        r0();
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f2) {
        float f3 = this.g;
        this.g = f2;
        if (getPaint() != null) {
            getPaint().setTextSize(getResources().getDisplayMetrics().scaledDensity * f2);
        }
        int i = this.q;
        int textSize = (int) getPaint().getTextSize();
        this.q = textSize;
        this.d = textSize;
        if (Math.abs(f3 - f2) > 0.1f && i > 0) {
            A(i, this.q);
        }
        if (!TextUtils.isEmpty(this.i)) {
            int i2 = this.n;
            int i3 = this.o;
            r0();
            if (this.C != ScrollMode.PREVIEW) {
                int max = Math.max(0, Math.min(i2, this.b.size() - 1));
                this.n = max;
                this.o = i3;
                k kVar = this.D;
                if (kVar != null) {
                    kVar.G(max, i3);
                }
            }
        }
        invalidate();
    }

    public void setTopMargin(float f2) {
        this.e = Math.max(0.0f, f2);
        invalidate();
    }

    public void setUnreadColor(int i) {
        this.z = i;
    }

    public final int z(int i, float f2) {
        return Color.argb(Math.round(Color.alpha(i) * f2), Color.red(i), Color.green(i), Color.blue(i));
    }
}
