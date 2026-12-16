package com.luxin.yichuang.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.k2fsa.sherpa.onnx.OnlineModelConfig;
import com.k2fsa.sherpa.onnx.OnlineRecognizer;
import com.k2fsa.sherpa.onnx.OnlineRecognizerConfig;
import com.k2fsa.sherpa.onnx.OnlineStream;
import com.k2fsa.sherpa.onnx.OnlineTransducerModelConfig;
import com.luxin.yichuang.view.VerticalScrollTextView;
import f.w.a.m.i;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VerticalScrollTextView extends TextView implements View.OnTouchListener {
    public volatile String A;
    public volatile long B;
    public int C;
    public int D;
    public int E;
    public long F;
    public long G;
    public volatile int H;
    public volatile long I;
    public Handler J;
    public Runnable K;
    public final ConcurrentLinkedQueue<d> L;
    public volatile d M;
    public volatile boolean N;
    public h O;
    public Handler P;
    public Runnable Q;
    public Runnable R;
    public int a;
    public List<String> b;
    public Paint c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f198f;
    public int g;
    public float h;
    public float i;
    public e j;
    public String k;
    public HighlightMode l;
    public int m;
    public long n;
    public ScrollMode o;
    public boolean p;
    public boolean q;
    public boolean r;
    public float s;
    public float t;
    public volatile boolean u;
    public Thread v;
    public OnlineRecognizer w;
    public volatile double x;
    public boolean y;
    public float z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum HighlightMode {
        EXPANDING,
        SCROLLING
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum ScrollMode {
        UNIFORM_SPEED,
        VOICE_ADAPTIVE
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalScrollTextView.this.h0();
            VerticalScrollTextView.this.J.postDelayed(this, 1000L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalScrollTextView.this.invalidate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalScrollTextView verticalScrollTextView = VerticalScrollTextView.this;
            verticalScrollTextView.p = false;
            if (verticalScrollTextView.O != null) {
                VerticalScrollTextView.this.O.onClick();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class d {
        public long a;
        public int b;
        public String c;

        public d(long j, int i, String str) {
            this.a = j;
            this.b = i;
            this.c = str;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends Thread {
        public final Object a = new Object();
        public boolean b = false;

        public e() {
        }

        public boolean a() {
            return this.b;
        }

        public void b() {
            synchronized (this.a) {
                try {
                    this.a.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        public void c() {
            this.b = true;
        }

        public void d() {
            this.b = false;
            synchronized (this.a) {
                this.a.notifyAll();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z;
            while (true) {
                if (this.b) {
                    b();
                } else {
                    VerticalScrollTextView verticalScrollTextView = VerticalScrollTextView.this;
                    verticalScrollTextView.P.post(verticalScrollTextView.Q);
                    try {
                        Thread.sleep(VerticalScrollTextView.this.H);
                        if (VerticalScrollTextView.this.l == HighlightMode.EXPANDING) {
                            if (VerticalScrollTextView.this.o == ScrollMode.UNIFORM_SPEED) {
                                VerticalScrollTextView.this.e0();
                            } else if (VerticalScrollTextView.this.z()) {
                                VerticalScrollTextView.this.e0();
                            }
                            z = false;
                        } else {
                            z = VerticalScrollTextView.this.o == ScrollMode.UNIFORM_SPEED ? true : VerticalScrollTextView.this.z();
                        }
                        if (z) {
                            VerticalScrollTextView.this.a--;
                            VerticalScrollTextView.this.e0();
                        }
                        float f2 = VerticalScrollTextView.this.h;
                        int size = VerticalScrollTextView.this.b.size() - 3;
                        VerticalScrollTextView verticalScrollTextView2 = VerticalScrollTextView.this;
                        if (f2 + (size * verticalScrollTextView2.x(verticalScrollTextView2.getPaint().getTextSize())) + VerticalScrollTextView.this.a < 0.0f) {
                            VerticalScrollTextView.this.a = 0;
                            this.b = true;
                            VerticalScrollTextView verticalScrollTextView3 = VerticalScrollTextView.this;
                            verticalScrollTextView3.P.post(verticalScrollTextView3.R);
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class f {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public static class a {
            public final int a;
            public final float b;

            public a(int i, float f2, String str) {
                this.a = i;
                this.b = f2;
            }

            public boolean a(float f2) {
                return this.b >= f2;
            }
        }

        public static int a(String str, String str2) {
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, str.length() + 1, str2.length() + 1);
            for (int i = 0; i <= str.length(); i++) {
                iArr[i][0] = i;
            }
            for (int i2 = 0; i2 <= str2.length(); i2++) {
                iArr[0][i2] = i2;
            }
            for (int i3 = 1; i3 <= str.length(); i3++) {
                for (int i4 = 1; i4 <= str2.length(); i4++) {
                    int i5 = i3 - 1;
                    int i6 = i4 - 1;
                    if (str.charAt(i5) == str2.charAt(i6)) {
                        iArr[i3][i4] = iArr[i5][i6];
                    } else {
                        iArr[i3][i4] = Math.min(Math.min(iArr[i5][i4] + 1, iArr[i3][i6] + 1), iArr[i5][i6] + 1);
                    }
                }
            }
            return iArr[str.length()][str2.length()];
        }

        public static float b(String str, String str2) {
            if (str.equals(str2)) {
                return 1.0f;
            }
            if (str.length() == 0 || str2.length() == 0) {
                return 0.0f;
            }
            return 1.0f - (a(str, str2) / Math.max(str.length(), str2.length()));
        }

        public static String c(String str) {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (Character.isLetter(charAt) || f(charAt)) {
                    sb.append(Character.toLowerCase(charAt));
                }
            }
            return sb.toString();
        }

        public static a d(String str, String str2, int i, int i2) {
            a aVar = new a(-1, 0.0f, "");
            int length = str.length();
            while (i <= i2 - length) {
                String substring = str2.substring(i, Math.min(i + length, str2.length()));
                float b = b(str, c(substring));
                if (b > aVar.b) {
                    aVar = new a(i, b, substring);
                }
                i++;
            }
            return aVar;
        }

        public static a e(String str, String str2, g gVar) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String c = c(str);
                if (c.length() < 2) {
                    return new a(-1, 0.0f, "");
                }
                a d = d(c, str2, gVar.c, gVar.b);
                if (d.b >= 0.6f) {
                    return d;
                }
                a d2 = d(c, str2, gVar.a, gVar.c);
                return d2.b > d.b ? d2 : d;
            }
            return new a(-1, 0.0f, "");
        }

        public static boolean f(char c) {
            return (c >= 19968 && c <= 40959) || (c >= 13312 && c <= 19903) || (c >= 63744 && c <= 64255);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class g {
        public int a;
        public int b;
        public int c;

        public g(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface h {
        void onClick();
    }

    public VerticalScrollTextView(Context context) {
        super(context);
        this.a = 0;
        this.b = new ArrayList();
        this.h = 0.0f;
        this.k = "";
        this.l = HighlightMode.EXPANDING;
        this.m = 0;
        this.n = 0L;
        this.o = ScrollMode.VOICE_ADAPTIVE;
        this.p = false;
        this.q = false;
        this.r = false;
        this.u = false;
        this.x = 0.0d;
        this.y = true;
        this.z = 0.6f;
        this.A = "";
        this.B = 0L;
        this.C = -1;
        this.D = 0;
        this.E = 0;
        this.F = 0L;
        this.G = 0L;
        this.H = 50;
        this.I = 0L;
        this.J = new Handler();
        this.K = new a();
        this.L = new ConcurrentLinkedQueue<>();
        this.M = null;
        this.N = false;
        this.P = new Handler();
        this.Q = new b();
        this.R = new c();
        A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void F() {
        try {
            final long currentTimeMillis = System.currentTimeMillis() - 3000;
            if (Build.VERSION.SDK_INT >= 24) {
                this.L.removeIf(new Predicate() { // from class: f.r.a.q.m
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return VerticalScrollTextView.G(currentTimeMillis, (VerticalScrollTextView.d) obj);
                    }
                });
                f.w.a.m.a.a("aaxx:清理数据后_partialDataQueue.size():" + this.L.size());
            }
        } catch (Exception e2) {
            f.w.a.m.a.c("清理过期数据出错: " + e2.getMessage());
        }
    }

    public static /* synthetic */ boolean G(long j, d dVar) {
        return dVar.a < j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void O(int i, final int i2) {
        int i3 = i - this.a;
        if (Math.abs(i3) < 10) {
            this.a = i;
            if (i2 >= 0) {
                this.P.post(new Runnable() { // from class: f.r.a.q.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        VerticalScrollTextView.this.I(i2);
                    }
                });
            }
            this.P.post(this.Q);
            return;
        }
        int min = Math.min(20, Math.abs(i3) / 5);
        int i4 = i3 / min;
        for (int i5 = 0; i5 < min && this.p; i5++) {
            int i6 = this.a + i4;
            this.a = i6;
            if (i6 > 0) {
                this.a = 0;
            }
            if (this.a + this.h + ((this.b.size() - 3) * x(getPaint().getTextSize())) < 0.0f) {
                this.a = 0 - ((int) (this.h + ((this.b.size() - 3) * x(getPaint().getTextSize()))));
            }
            this.P.post(this.Q);
            try {
                Thread.sleep(20L);
            } catch (InterruptedException unused) {
            }
        }
        if (i2 >= 0) {
            this.P.post(new Runnable() { // from class: f.r.a.q.q
                @Override // java.lang.Runnable
                public final void run() {
                    VerticalScrollTextView.this.K(i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void Q() {
        AudioRecord audioRecord = null;
        try {
            try {
                B();
                AudioRecord audioRecord2 = new AudioRecord(1, 16000, 16, 2, AudioRecord.getMinBufferSize(16000, 16, 2) * 2);
                try {
                    audioRecord2.startRecording();
                    OnlineStream createStream = this.w.createStream("");
                    double d2 = 16000;
                    int i = (int) (0.1d * d2);
                    short[] sArr = new short[i];
                    while (this.u) {
                        int read = audioRecord2.read(sArr, 0, i);
                        if (read > 0) {
                            float[] fArr = new float[read];
                            for (int i2 = 0; i2 < read; i2++) {
                                fArr[i2] = sArr[i2] / 32768.0f;
                            }
                            createStream.acceptWaveform(fArr, 16000);
                            while (this.w.isReady(createStream)) {
                                this.w.decode(createStream);
                            }
                            boolean isEndpoint = this.w.isEndpoint(createStream);
                            String text = this.w.getResult(createStream).getText();
                            Log.d("SpeechRecognition", "Partial result: " + text);
                            if (!TextUtils.isEmpty(text)) {
                                g0(text);
                            }
                            if (isEndpoint) {
                                createStream.acceptWaveform(new float[(int) (0.8d * d2)], 16000);
                                while (this.w.isReady(createStream)) {
                                    this.w.decode(createStream);
                                }
                                String text2 = this.w.getResult(createStream).getText();
                                if (!TextUtils.isEmpty(text2)) {
                                    U(text2);
                                }
                                this.w.reset(createStream);
                                Log.d("SpeechRecognition", "Final result: " + text2);
                            }
                        }
                    }
                    if (audioRecord2.getRecordingState() == 3) {
                        audioRecord2.stop();
                    }
                    audioRecord2.release();
                } catch (Exception unused) {
                    audioRecord = audioRecord2;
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
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private int getCurrentCharacterPosition() {
        if (this.b.isEmpty()) {
            return 0;
        }
        int max = Math.max(0, Math.min((int) ((this.i - (this.h + this.a)) / x(getPaint().getTextSize())), this.b.size() - 1));
        int i = 0;
        for (int i2 = 0; i2 < max && i2 < this.b.size(); i2++) {
            i += this.b.get(i2).length();
        }
        return i;
    }

    private String getCurrentHighlightLineText() {
        int i = this.C;
        if (i < 0 || i >= this.b.size()) {
            return null;
        }
        return this.b.get(this.C);
    }

    private g getVisibleTextRange() {
        if (this.b.isEmpty()) {
            return new g(0, 0, 0);
        }
        float f2 = this.h + this.a;
        float x = x(getPaint().getTextSize());
        int max = Math.max(0, (int) ((-f2) / x));
        int min = Math.min(this.b.size() - 1, (int) ((getHeight() - f2) / x));
        int i = 0;
        for (int i2 = 0; i2 < max && i2 < this.b.size(); i2++) {
            i += this.b.get(i2).length();
        }
        int i3 = i;
        while (max <= min && max < this.b.size()) {
            i3 += this.b.get(max).length();
            max++;
        }
        return new g(i, i3, getCurrentCharacterPosition());
    }

    public final void A() {
        setFocusable(true);
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        this.c.setTypeface(Typeface.SANS_SERIF);
        setOnTouchListener(this);
    }

    public final void B() {
        Log.d("Current Directory", System.getProperty("user.dir"));
        C("sherpa-onnx-streaming-zipformer-small-bilingual-zh-en-2023-02-16", "sherpa-onnx-streaming-zipformer-small-bilingual-zh-en-2023-02-16");
        OnlineTransducerModelConfig onlineTransducerModelConfig = new OnlineTransducerModelConfig();
        onlineTransducerModelConfig.setEncoder("sherpa-onnx-streaming-zipformer-small-bilingual-zh-en-2023-02-16/encoder-epoch-99-avg-1.int8.onnx");
        onlineTransducerModelConfig.setDecoder("sherpa-onnx-streaming-zipformer-small-bilingual-zh-en-2023-02-16/decoder-epoch-99-avg-1.onnx");
        onlineTransducerModelConfig.setJoiner("sherpa-onnx-streaming-zipformer-small-bilingual-zh-en-2023-02-16/joiner-epoch-99-avg-1.int8.onnx");
        OnlineModelConfig onlineModelConfig = new OnlineModelConfig();
        onlineModelConfig.setTransducer(onlineTransducerModelConfig);
        onlineModelConfig.setTokens("sherpa-onnx-streaming-zipformer-small-bilingual-zh-en-2023-02-16/tokens.txt");
        onlineModelConfig.setModelType("zipformer");
        onlineModelConfig.setDebug(true);
        OnlineRecognizerConfig onlineRecognizerConfig = new OnlineRecognizerConfig();
        onlineRecognizerConfig.setModelConfig(onlineModelConfig);
        this.w = new OnlineRecognizer(getContext().getAssets(), onlineRecognizerConfig);
    }

    public final void C(String str, String str2) {
        AssetManager assets = getContext().getAssets();
        File file = new File(getContext().getFilesDir(), str2);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            String[] list = assets.list(str);
            if (list != null) {
                for (String str3 : list) {
                    String str4 = str.isEmpty() ? str3 : str + "/" + str3;
                    File file2 = new File(file, str3);
                    String[] list2 = assets.list(str4);
                    Objects.requireNonNull(list2);
                    if (list2.length > 0) {
                        file2.mkdirs();
                        C(str4, str2 + "/" + str3);
                    } else {
                        InputStream open = assets.open(str4);
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = open.read(bArr);
                            if (read == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, read);
                            }
                        }
                        open.close();
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                }
            }
        } catch (IOException e2) {
            Log.e("ModelCopy", "Failed to copy assets", e2);
        }
    }

    public final boolean D(int i) {
        if (this.b.isEmpty()) {
            return false;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= this.b.size()) {
                i2 = -1;
                break;
            }
            i3 += this.b.get(i2).length();
            if (i3 >= i) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            return false;
        }
        return (this.h + ((float) this.a)) + (((float) i2) * ((float) x(getPaint().getTextSize()))) > this.i;
    }

    public final List<String> S(String str) {
        StaticLayout staticLayout;
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            TextPaint paint = getPaint();
            int width = getWidth();
            int i = width == 0 ? 840 : width;
            if (Build.VERSION.SDK_INT >= 23) {
                staticLayout = StaticLayout.Builder.obtain(str, 0, str.length(), paint, i).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
            } else {
                staticLayout = new StaticLayout(str, paint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            for (int i2 = 0; i2 < staticLayout.getLineCount(); i2++) {
                arrayList.add(str.substring(staticLayout.getLineStart(i2), staticLayout.getLineEnd(i2)));
            }
        }
        return arrayList;
    }

    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public final void M(String str) {
        f.a e2 = f.e(str, this.k, getVisibleTextRange());
        if (e2.a != -1) {
            f.w.a.m.a.a("Content matching - Recognized: '" + str + "', Match position: " + e2.a + ", Similarity: " + e2.b);
            if (e2.a(this.z)) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.B > 2000) {
                    this.B = currentTimeMillis;
                    if (D(e2.a)) {
                        this.l = HighlightMode.SCROLLING;
                        o(e2.a);
                    } else if (this.l == HighlightMode.EXPANDING) {
                        n(e2.a);
                    } else {
                        o(e2.a);
                    }
                }
            }
        }
    }

    public final void U(final String str) {
        if (!this.y || TextUtils.isEmpty(this.k)) {
            return;
        }
        try {
            if (TextUtils.isEmpty(str) || str.length() > 10 || str.equals(this.A)) {
                return;
            }
            this.A = str;
            new Thread(new Runnable() { // from class: f.r.a.q.l
                @Override // java.lang.Runnable
                public final void run() {
                    VerticalScrollTextView.this.M(str);
                }
            }).start();
        } catch (Exception e2) {
            f.w.a.m.a.c("Voice recognition result parsing error: " + e2.getMessage());
        }
    }

    public final void V() {
        if (this.C >= 0) {
            int i = 0;
            for (int i2 = 0; i2 < this.C && i2 < this.b.size(); i2++) {
                i += this.b.get(i2).length();
            }
            this.D = i;
            this.E = i;
        } else {
            this.D = 0;
            this.E = 0;
        }
        this.F = System.currentTimeMillis();
    }

    public final List<String> W(String str, int i) {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            for (String str2 : str.split("\n", -1)) {
                if (str2.isEmpty()) {
                    arrayList.add("");
                } else if (str2.length() <= i) {
                    arrayList.add(str2);
                } else {
                    arrayList.addAll(p(str2, i));
                }
            }
        }
        return arrayList;
    }

    public final void X(final int i, final int i2) {
        new Thread(new Runnable() { // from class: f.r.a.q.p
            @Override // java.lang.Runnable
            public final void run() {
                VerticalScrollTextView.this.O(i, i2);
            }
        }).start();
    }

    public final void Y() {
        if (this.u) {
            return;
        }
        this.u = true;
        Thread thread = new Thread(new Runnable() { // from class: f.r.a.q.k
            @Override // java.lang.Runnable
            public final void run() {
                VerticalScrollTextView.this.Q();
            }
        });
        this.v = thread;
        thread.start();
    }

    public void Z() {
        boolean z = true;
        this.p = true;
        if (this.a != 0 && (this.l != HighlightMode.EXPANDING || this.m != 0)) {
            z = false;
        }
        if (z) {
            this.l = HighlightMode.EXPANDING;
            this.m = 0;
            this.C = 0;
            this.n = System.currentTimeMillis();
            V();
        }
        if (this.o == ScrollMode.UNIFORM_SPEED) {
            this.H = Integer.parseInt(i.i("taiben_scroll_speed", "150")) / 3;
        } else if (!this.u) {
            Y();
            a0();
        }
        e eVar = this.j;
        if (eVar == null) {
            e eVar2 = new e();
            this.j = eVar2;
            eVar2.start();
        } else if (eVar.a()) {
            this.j.d();
        }
    }

    public final void a0() {
        this.J.post(this.K);
    }

    public void b0() {
        this.p = false;
        e eVar = this.j;
        if (eVar != null) {
            eVar.c();
        }
    }

    public final void c0() {
        this.J.removeCallbacks(this.K);
    }

    public List<String> d0(String str, int i) {
        try {
            return S(str);
        } catch (Exception unused) {
            return W(str, i);
        }
    }

    public final void e0() {
        String currentHighlightLineText;
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.F;
        long j2 = this.G;
        if (j < j2 || j2 <= 0 || (currentHighlightLineText = getCurrentHighlightLineText()) == null || currentHighlightLineText.isEmpty() || this.E - this.D >= currentHighlightLineText.length()) {
            return;
        }
        this.E++;
        this.F = currentTimeMillis;
    }

    public final void f0() {
        String currentHighlightLineText;
        if (this.l != HighlightMode.EXPANDING) {
            return;
        }
        if (this.o == ScrollMode.UNIFORM_SPEED) {
            if (!this.p) {
                return;
            }
        } else if (!this.p || !z()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long max = Math.max(200L, Math.min((long) (this.H * x(getPaint().getTextSize()) * 0.9d), 5000L));
        if (!(this.C != this.m || (currentHighlightLineText = getCurrentHighlightLineText()) == null || currentHighlightLineText.isEmpty() || this.E - this.D >= currentHighlightLineText.length()) || currentTimeMillis - this.n < max || this.m >= this.b.size() - 1) {
            return;
        }
        int i = this.m + 1;
        this.m = i;
        this.n = currentTimeMillis;
        this.C = i;
        V();
        q();
        t();
    }

    public final void g0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String trim = str.trim();
            long currentTimeMillis = System.currentTimeMillis();
            if (trim.length() == 0) {
                return;
            }
            int length = trim.length();
            d dVar = new d(currentTimeMillis, length, trim);
            f.w.a.m.a.b("aaxz", "p:" + trim);
            if (this.M == null || !TextUtils.equals(this.M.c, trim)) {
                this.L.offer(dVar);
                this.M = dVar;
                if (this.L.size() > 50) {
                    this.L.poll();
                }
                f.w.a.m.a.a("aaxx:添加语音数据, 队列大小:" + this.L.size() + ", 内容长度:" + length);
                this.I = currentTimeMillis;
            }
        } catch (Exception e2) {
            f.w.a.m.a.c("处理语音partial数据出错: " + e2.getMessage());
        }
    }

    public boolean getScroll() {
        return this.p;
    }

    public final void h0() {
        if (this.N) {
            f.w.a.m.a.a("aaxx:语速计算进行中，跳过本次计算");
            return;
        }
        this.N = true;
        try {
            f.w.a.m.a.a("aaxx:updateSpeechRateIfNeeded:");
            int size = this.L.size();
            f.w.a.m.a.a("aaxx:partialDataQueue.size():" + size);
            if (size < 2) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.L);
            if (arrayList.size() < 2) {
                return;
            }
            Collections.sort(arrayList, new Comparator() { // from class: f.r.a.q.n
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int compare;
                    compare = Long.compare(((VerticalScrollTextView.d) obj).a, ((VerticalScrollTextView.d) obj2).a);
                    return compare;
                }
            });
            d dVar = (d) arrayList.get(0);
            d dVar2 = (d) arrayList.get(arrayList.size() - 1);
            long j = dVar2.a - dVar.a;
            int i = dVar2.b;
            int i2 = i - dVar.b;
            if (i2 > 1) {
                i = i2;
            }
            f.w.a.m.a.a("aaxx:last.text:" + dVar2.c + ", first.text:" + dVar.c);
            if (i >= 1) {
                double d2 = (i * 1000.0d) / j;
                f.w.a.m.a.a("aaxx:dchars:" + i + ", dt:" + j);
                if (d2 > 14.0d) {
                    d2 = 14.0d;
                }
                if (d2 < 0.1d) {
                    d2 = 0.1d;
                }
                if (this.x <= 0.0d) {
                    this.x = d2;
                } else {
                    this.x = (0.3d * d2) + (this.x * 0.7d);
                }
                f.w.a.m.a.a("aaxx:原始cps:" + d2 + ", 平滑后emaCharsPerSecond:" + this.x);
                r(this.x);
                u();
            }
        } finally {
            this.N = false;
        }
    }

    @Override // android.view.View
    public void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        this.i = getHeight() / 2.0f;
        if (TextUtils.isEmpty(this.k)) {
            return;
        }
        if (this.e == y(this.k, getPaint(), View.MeasureSpec.getSize(this.d)) && this.f198f == x(getPaint().getTextSize())) {
            return;
        }
        int abs = Math.abs((this.e - y(this.k, getPaint(), View.MeasureSpec.getSize(this.d))) * this.g) / y(this.k, getPaint(), View.MeasureSpec.getSize(this.d));
        int x = (x(getPaint().getTextSize()) * abs) + ((this.f198f - x(getPaint().getTextSize())) * abs);
        if (this.e > y(this.k, getPaint(), View.MeasureSpec.getSize(this.d))) {
            this.a -= x;
        } else {
            this.a += x;
        }
        this.e = y(this.k, getPaint(), View.MeasureSpec.getSize(this.d));
        this.f198f = x(getPaint().getTextSize());
        this.b = d0(this.k, this.e);
    }

    public final int m(int i, float f2) {
        return Color.argb(Math.round(Color.alpha(i) * f2), Color.red(i), Color.green(i), Color.blue(i));
    }

    public final void n(int i) {
        if (this.b.isEmpty()) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= this.b.size()) {
                i2 = -1;
                break;
            }
            i3 += this.b.get(i2).length();
            if (i3 >= i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        this.m = i2;
        this.C = i2;
        int i4 = 0;
        for (int i5 = 0; i5 < i2 && i5 < this.b.size(); i5++) {
            i4 += this.b.get(i5).length();
        }
        this.D = i4;
        this.E = i;
        invalidate();
        f.w.a.m.a.a("Expanding mode positioning - Line: " + i2 + ", CharStart: " + this.D + ", CharCurrent: " + this.E);
    }

    public final void o(int i) {
        if (this.b.isEmpty()) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i2 >= this.b.size()) {
                i2 = i4;
                break;
            }
            i3 += this.b.get(i2).length();
            if (i3 > i) {
                break;
            }
            i4 = i2 + 1;
            i2 = i4;
        }
        this.C = i2;
        int i5 = 0;
        for (int i6 = 0; i6 < i2 && i6 < this.b.size(); i6++) {
            i5 += this.b.get(i6).length();
        }
        this.D = i5;
        this.E = i;
        float x = x(getPaint().getTextSize());
        X((int) ((this.i - this.h) - ((i2 * x) + x)), i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.o == ScrollMode.VOICE_ADAPTIVE) {
            Y();
            a0();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.o == ScrollMode.VOICE_ADAPTIVE) {
            this.u = false;
            c0();
            Thread thread = this.v;
            if (thread == null || !thread.isAlive()) {
                return;
            }
            try {
                this.v.join(1000L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        super.onDraw(canvas);
        TextPaint paint = getPaint();
        paint.setTextAlign(Paint.Align.LEFT);
        Paint paint2 = this.c;
        paint2.setTextAlign(Paint.Align.LEFT);
        paint2.setTextSize(paint.getTextSize());
        paint2.setColor(Color.parseColor(i.i("taiben_words_color", "#FFF73D71")));
        float x = x(paint.getTextSize());
        if (this.l == HighlightMode.EXPANDING) {
            int i4 = this.m;
            f0();
            int i5 = this.C;
            int i6 = this.m;
            if (i5 != i6) {
                this.C = i6;
                V();
                q();
            }
            i2 = i4;
            i = 0;
        } else {
            float f2 = this.i;
            float f3 = x / 2.0f;
            float f4 = f2 - f3;
            float f5 = f2 + f3;
            int i7 = -1;
            int i8 = (int) (this.h + this.a);
            int i9 = 0;
            while (true) {
                if (i9 >= this.b.size()) {
                    break;
                }
                float f6 = i8;
                float f7 = (f6 + (f6 + x)) / 2.0f;
                if (f7 >= f4 && f7 <= f5) {
                    i7 = i9;
                    break;
                } else {
                    i8 += (int) x;
                    i9++;
                }
            }
            if (i7 != this.C) {
                this.C = i7;
                V();
                q();
            }
            i = this.C;
            i2 = i;
        }
        float f8 = this.h + this.a;
        int i10 = 0;
        while (i10 < this.b.size()) {
            String str = this.b.get(i10);
            float f9 = f8 + x;
            if (f8 <= (-x) || f8 >= getHeight() + x) {
                i3 = i10;
            } else {
                i3 = i10;
                w(canvas, str, i10, 0.0f, f9, paint, paint2, f8, f9, i, i2);
            }
            i10 = i3 + 1;
            f8 = f9;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        f.w.a.m.a.c("onMeasure:");
        this.d = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (r6 != 3) goto L34;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            int r6 = r7.getAction()
            r0 = 1
            if (r6 == 0) goto La4
            if (r6 == r0) goto L8d
            r1 = 2
            r2 = 3
            if (r6 == r1) goto L11
            if (r6 == r2) goto L8d
            goto Lbb
        L11:
            float r6 = r7.getRawX()
            float r1 = r5.s
            float r6 = r6 - r1
            r1 = 1084227584(0x40a00000, float:5.0)
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 > 0) goto L29
            float r6 = r7.getRawY()
            float r3 = r5.t
            float r6 = r6 - r3
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 <= 0) goto Lbb
        L29:
            r6 = 0
            r5.q = r6
            int r1 = r5.a
            float r3 = r7.getRawY()
            float r4 = r5.t
            float r3 = r3 - r4
            int r3 = (int) r3
            int r1 = r1 + r3
            r5.a = r1
            if (r1 <= 0) goto L3d
            r5.a = r6
        L3d:
            int r1 = r5.a
            float r1 = (float) r1
            float r3 = r5.h
            float r1 = r1 + r3
            java.util.List<java.lang.String> r3 = r5.b
            int r3 = r3.size()
            int r3 = r3 - r2
            android.text.TextPaint r4 = r5.getPaint()
            float r4 = r4.getTextSize()
            int r4 = r5.x(r4)
            int r3 = r3 * r4
            float r3 = (float) r3
            float r1 = r1 + r3
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L7c
            float r1 = r5.h
            java.util.List<java.lang.String> r3 = r5.b
            int r3 = r3.size()
            int r3 = r3 - r2
            android.text.TextPaint r2 = r5.getPaint()
            float r2 = r2.getTextSize()
            int r2 = r5.x(r2)
            int r3 = r3 * r2
            float r2 = (float) r3
            float r1 = r1 + r2
            int r1 = (int) r1
            int r6 = r6 - r1
            r5.a = r6
        L7c:
            r5.s()
            android.os.Handler r6 = r5.P
            java.lang.Runnable r1 = r5.Q
            r6.post(r1)
            float r6 = r7.getRawY()
            r5.t = r6
            goto Lbb
        L8d:
            boolean r6 = r5.q
            if (r6 == 0) goto L98
            com.luxin.yichuang.view.VerticalScrollTextView$h r6 = r5.O
            if (r6 == 0) goto L98
            r6.onClick()
        L98:
            boolean r6 = r5.r
            if (r6 == 0) goto Lbb
            boolean r6 = r5.q
            if (r6 != 0) goto Lbb
            r5.Z()
            goto Lbb
        La4:
            r5.q = r0
            boolean r6 = r5.p
            r5.r = r6
            if (r6 == 0) goto Laf
            r5.b0()
        Laf:
            float r6 = r7.getRawX()
            r5.s = r6
            float r6 = r7.getRawY()
            r5.t = r6
        Lbb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luxin.yichuang.view.VerticalScrollTextView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public final List<String> p(String str, int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (str.contains(" ")) {
            String[] split = str.split(" ", -1);
            StringBuilder sb = new StringBuilder();
            for (String str2 : split) {
                if (sb.length() + (sb.length() > 0 ? 1 : 0) + str2.length() <= i) {
                    if (sb.length() > 0) {
                        sb.append(" ");
                    }
                    sb.append(str2);
                } else {
                    if (sb.length() > 0) {
                        arrayList.add(sb.toString());
                    }
                    if (str2.length() > i) {
                        int i3 = 0;
                        while (i3 < str2.length()) {
                            int min = Math.min(i3 + i, str2.length());
                            arrayList.add(str2.substring(i3, min));
                            i3 = min;
                        }
                        sb = new StringBuilder();
                    } else {
                        sb = new StringBuilder(str2);
                    }
                }
            }
            if (sb.length() > 0) {
                arrayList.add(sb.toString());
            }
        } else {
            while (i2 < str.length()) {
                int min2 = Math.min(i2 + i, str.length());
                arrayList.add(str.substring(i2, min2));
                i2 = min2;
            }
        }
        return arrayList;
    }

    public final void q() {
        String str;
        long x;
        double length;
        double d2;
        int i = this.C;
        if (i < 0 || i >= this.b.size() || (str = this.b.get(this.C)) == null || str.isEmpty()) {
            return;
        }
        if (this.l == HighlightMode.EXPANDING) {
            if (this.o == ScrollMode.UNIFORM_SPEED) {
                length = this.H * x(getPaint().getTextSize());
                d2 = 0.9d;
            } else if (this.x > 0.0d) {
                length = str.length() / this.x;
                d2 = 1000.0d;
            } else {
                x = 2000;
            }
            x = (long) (length * d2);
        } else {
            x = x(getPaint().getTextSize()) * this.H;
        }
        long max = x / Math.max(1, str.length() - (this.E - this.D));
        this.G = max;
        long max2 = Math.max(50L, max);
        this.G = max2;
        this.G = Math.min(1500L, max2);
    }

    public final void r(double d2) {
        try {
            float max = Math.max(getPaint().measureText("M"), getPaint().measureText("一"));
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            float fontSpacing = (fontMetrics.bottom - fontMetrics.top) + getPaint().getFontSpacing();
            int width = getWidth();
            if (width <= 0) {
                f.w.a.m.a.a("aaxx:视图宽度为0，使用默认计算");
                width = 1080;
            }
            int max2 = (int) Math.max(1.0f, width / max);
            double d3 = max2 / d2;
            double d4 = (1000.0d * d3) / fontSpacing;
            int round = (int) Math.round(d4);
            f.w.a.m.a.a("aaxx:语速计算详情: charsPerSecond=" + d2 + ", avgCharWidth=" + max + ", charsPerLine=" + max2 + ", secondsPerLine=" + d3 + ", lineHeight=" + fontSpacing + ", millisecondsPerPixel=" + d4 + ", computedDelay=" + round);
            if (round < 10) {
                f.w.a.m.a.a("aaxx:延迟过小，设置为最小值: 10");
                round = 10;
            }
            if (round > 150) {
                f.w.a.m.a.a("aaxx:延迟过大，设置为最大值: 150");
                round = 150;
            }
            this.H = round;
            f.w.a.m.a.a("aaxx:最终设置延迟: " + this.H + "ms");
        } catch (Exception e2) {
            f.w.a.m.a.c("计算滚动速度出错: " + e2.getMessage());
            this.H = 50;
        }
    }

    public final void s() {
        if (this.a == 0 && this.l == HighlightMode.SCROLLING) {
            this.l = HighlightMode.EXPANDING;
            this.m = 0;
            this.C = 0;
            this.n = System.currentTimeMillis();
            V();
        }
    }

    public void setHighLightColor() {
        this.c.setColor(Color.parseColor(i.i("taiben_words_color", "#FFFFFFFF")));
        this.P.post(this.Q);
    }

    public void setOnClickListener(h hVar) {
        this.O = hVar;
    }

    public void setText(String str) {
        this.k = str;
        if (this.e == 0) {
            this.e = y(str, getPaint(), View.MeasureSpec.getSize(this.d));
        }
        this.b = d0(this.k, this.e);
        this.l = HighlightMode.EXPANDING;
        this.m = 0;
        this.C = -1;
        this.n = System.currentTimeMillis();
        this.P.post(this.Q);
    }

    /* renamed from: setVoiceMatchPosition, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void K(int i) {
        String currentHighlightLineText;
        if (this.C >= 0 && (currentHighlightLineText = getCurrentHighlightLineText()) != null && !currentHighlightLineText.isEmpty()) {
            this.E = this.D + Math.max(0, Math.min(i - this.D, currentHighlightLineText.length()));
            q();
        }
        this.P.post(this.Q);
    }

    public final void t() {
        if (this.l != HighlightMode.EXPANDING) {
            return;
        }
        if (this.h + this.a + ((this.m + 1) * x(getPaint().getTextSize())) >= this.i) {
            this.l = HighlightMode.SCROLLING;
        }
    }

    public final void u() {
        new Thread(new Runnable() { // from class: f.r.a.q.o
            @Override // java.lang.Runnable
            public final void run() {
                VerticalScrollTextView.this.F();
            }
        }).start();
    }

    public final void v(Canvas canvas, String str, float f2, float f3, Paint paint, Paint paint2) {
        int max = Math.max(0, Math.min(this.E - this.D, str.length()));
        for (int i = 0; i < str.length(); i++) {
            String valueOf = String.valueOf(str.charAt(i));
            float measureText = paint.measureText(valueOf);
            if (i < max) {
                canvas.drawText(valueOf, f2, f3, paint2);
            } else {
                canvas.drawText(valueOf, f2, f3, paint);
            }
            f2 += measureText;
        }
    }

    public final void w(Canvas canvas, String str, int i, float f2, float f3, Paint paint, Paint paint2, float f4, float f5, int i2, int i3) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (i < i2) {
            HighlightMode highlightMode = this.l;
            if (highlightMode != HighlightMode.SCROLLING && (highlightMode != HighlightMode.EXPANDING || this.m <= 0)) {
                canvas.drawText(str, f2, f3, paint);
            } else {
                paint2.setColor(m(Color.parseColor(i.i("taiben_words_color", "#FFF73D71")), 0.4f));
                canvas.drawText(str, f2, f3, paint2);
            }
        } else if (i >= i2 && i <= i3) {
            if (this.l == HighlightMode.EXPANDING) {
                int i4 = this.m;
                if (i == i4 && i == this.C) {
                    v(canvas, str, f2, f3, paint, paint2);
                } else if (i < i4) {
                    paint2.setColor(m(Color.parseColor(i.i("taiben_words_color", "#FFF73D71")), 0.4f));
                    canvas.drawText(str, f2, f3, paint2);
                } else if (i == i4) {
                    canvas.drawText(str, f2, f3, paint);
                }
            } else if (i == this.C) {
                v(canvas, str, f2, f3, paint, paint2);
            } else {
                canvas.drawText(str, f2, f3, paint2);
            }
        } else {
            canvas.drawText(str, f2, f3, paint);
        }
        paint2.setColor(Color.parseColor(i.i("taiben_words_color", "#FFF73D71")));
    }

    public int x(float f2) {
        Paint paint = new Paint();
        paint.setTextSize(f2);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
    }

    public final int y(String str, TextPaint textPaint, int i) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int width = getWidth();
        if (width == 0) {
            if (i <= 0) {
                i = 840;
            }
            width = i;
        }
        return Math.max(1, (int) (width / Math.max(textPaint.measureText("M"), textPaint.measureText("一"))));
    }

    public final boolean z() {
        return System.currentTimeMillis() - this.I <= 500;
    }

    public VerticalScrollTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        this.b = new ArrayList();
        this.h = 0.0f;
        this.k = "";
        this.l = HighlightMode.EXPANDING;
        this.m = 0;
        this.n = 0L;
        this.o = ScrollMode.VOICE_ADAPTIVE;
        this.p = false;
        this.q = false;
        this.r = false;
        this.u = false;
        this.x = 0.0d;
        this.y = true;
        this.z = 0.6f;
        this.A = "";
        this.B = 0L;
        this.C = -1;
        this.D = 0;
        this.E = 0;
        this.F = 0L;
        this.G = 0L;
        this.H = 50;
        this.I = 0L;
        this.J = new Handler();
        this.K = new a();
        this.L = new ConcurrentLinkedQueue<>();
        this.M = null;
        this.N = false;
        this.P = new Handler();
        this.Q = new b();
        this.R = new c();
        A();
    }

    public VerticalScrollTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.b = new ArrayList();
        this.h = 0.0f;
        this.k = "";
        this.l = HighlightMode.EXPANDING;
        this.m = 0;
        this.n = 0L;
        this.o = ScrollMode.VOICE_ADAPTIVE;
        this.p = false;
        this.q = false;
        this.r = false;
        this.u = false;
        this.x = 0.0d;
        this.y = true;
        this.z = 0.6f;
        this.A = "";
        this.B = 0L;
        this.C = -1;
        this.D = 0;
        this.E = 0;
        this.F = 0L;
        this.G = 0L;
        this.H = 50;
        this.I = 0L;
        this.J = new Handler();
        this.K = new a();
        this.L = new ConcurrentLinkedQueue<>();
        this.M = null;
        this.N = false;
        this.P = new Handler();
        this.Q = new b();
        this.R = new c();
        A();
    }
}
