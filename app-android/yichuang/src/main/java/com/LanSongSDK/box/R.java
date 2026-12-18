package com.LanSongSDK.box;

import android.content.Context;
import com.LanSongSDK.box.decoder.LSONativeGifDecoder;
import glide.a_.c_.e2;
import glide.a_.c_.f1;
import glide.a_.c_.g1;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class R implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public String f8931a;

    /* renamed from: b, reason: collision with root package name */
    public String f8932b;

    /* renamed from: c, reason: collision with root package name */
    public int f8933c;

    /* renamed from: d, reason: collision with root package name */
    public int f8934d;

    /* renamed from: e, reason: collision with root package name */
    public int f8935e;

    /* renamed from: f, reason: collision with root package name */
    public int f8936f;

    /* renamed from: h, reason: collision with root package name */
    private long f8938h;

    /* renamed from: k, reason: collision with root package name */
    private g1 f8941k;

    /* renamed from: g, reason: collision with root package name */
    public long f8937g = 30;

    /* renamed from: i, reason: collision with root package name */
    private final Object f8939i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private AtomicBoolean f8940j = new AtomicBoolean(false);

    public R(String str) {
        this.f8931a = str;
    }

    public final void a() {
        if (!this.f8940j.get()) {
            LSONativeGifDecoder.cancelFrame(this.f8938h);
            synchronized (this.f8939i) {
                try {
                    this.f8939i.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
        e2.a().b(new f1(this));
    }

    public final void a(g1 g1Var) {
        this.f8941k = g1Var;
        this.f8940j.set(false);
        new Thread(this).start();
    }

    public final boolean a(Context context, long j2) {
        int i2;
        this.f8938h = j2;
        this.f8933c = LSONativeGifDecoder.getWidth(j2);
        this.f8934d = LSONativeGifDecoder.getHeight(this.f8938h);
        this.f8935e = LSONativeGifDecoder.getDuration(this.f8938h);
        int numberOfFrames = LSONativeGifDecoder.getNumberOfFrames(this.f8938h);
        this.f8936f = numberOfFrames;
        if (this.f8933c <= 0 || this.f8934d <= 0 || (i2 = this.f8935e) <= 100 || numberOfFrames <= 0) {
            return false;
        }
        this.f8937g = (i2 * 1000) / numberOfFrames;
        StringBuilder sb = new StringBuilder();
        String str = this.f8931a;
        if (str == null) {
            str = "";
        } else {
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf >= 0) {
                str = str.substring(lastIndexOf + 1);
            }
        }
        sb.append(str);
        sb.append(System.currentTimeMillis());
        String sb2 = sb.toString();
        this.f8932b = (context.getFilesDir().getAbsolutePath() + "/ZenGifComp/") + sb2;
        File file = new File(this.f8932b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LSONativeGifDecoder.initTexImageDescriptor(this.f8938h);
        int i2 = this.f8936f;
        if (i2 < 3) {
            LSONativeGifDecoder.decodeFrame1(this.f8938h, i2, this.f8932b);
            this.f8940j.set(true);
        } else {
            LSONativeGifDecoder.decodeFrame1(this.f8938h, 3, this.f8932b);
        }
        g1 g1Var = this.f8941k;
        if (g1Var != null) {
            g1Var.a(this.f8938h);
        }
        if (!this.f8940j.get()) {
            LSONativeGifDecoder.decodeFrame2(this.f8938h, this.f8932b);
            this.f8940j.set(true);
        }
        synchronized (this.f8939i) {
            this.f8939i.notify();
        }
    }
}
