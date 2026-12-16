package org.chromium.android_webview.services;

import WV.AbstractC1823rr;
import WV.AbstractC1911tD;
import WV.BinderC2231yD;
import WV.C1376kr;
import WV.C1975uD;
import WV.InterfaceC1025fO;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.chromium.android_webview.services.MetricsBridgeService;
import org.chromium.base.PathUtils;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MetricsBridgeService extends Service {
    public static final InterfaceC1025fO e = PostTask.a(1);
    public final File a;
    public FileOutputStream b;
    public ArrayList c;
    public final BinderC2231yD d;

    public MetricsBridgeService() {
        File file = new File(PathUtils.b(0), "webview_metrics_bridge_logs");
        this.c = new ArrayList();
        this.d = new BinderC2231yD(this);
        this.a = file;
    }

    public final void a() {
        try {
            FileOutputStream fileOutputStream = this.b;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (IOException e2) {
            Log.e("cr_MetricsBridgeService", "Couldn't close file output stream", e2);
        } finally {
            this.b = null;
        }
    }

    public final void b(int i) {
        C1376kr c1376kr = new C1376kr(C1975uD.n);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD = (C1975uD) c1376kr.b;
        c1975uD.getClass();
        c1975uD.f = AbstractC1911tD.a(3);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD2 = (C1975uD) c1376kr.b;
        c1975uD2.getClass();
        c1975uD2.g = "Android.WebView.NonEmbeddedMetrics.ParsingLogResult";
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr = c1376kr.b;
        ((C1975uD) abstractC1823rr).h = i;
        if (!abstractC1823rr.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr2 = c1376kr.b;
        ((C1975uD) abstractC1823rr2).i = 1;
        if (!abstractC1823rr2.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr3 = c1376kr.b;
        ((C1975uD) abstractC1823rr3).j = 3;
        if (!abstractC1823rr3.k()) {
            c1376kr.f();
        }
        ((C1975uD) c1376kr.b).k = 4;
        this.c.add(((C1975uD) c1376kr.c()).b());
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.d;
    }

    @Override // android.app.Service
    public final void onCreate() {
        e.execute(new Runnable() { // from class: WV.vD
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, WV.q, WV.rr, WV.uD] */
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1823rr abstractC1823rr;
                MetricsBridgeService metricsBridgeService = MetricsBridgeService.this;
                File file = metricsBridgeService.a;
                if (file.exists()) {
                    try {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            while (true) {
                                try {
                                    C1975uD c1975uD = C1975uD.n;
                                    C0984em c0984em = C0984em.b;
                                    C2109wJ c2109wJ = C2109wJ.c;
                                    C0984em c0984em2 = C0984em.c;
                                    try {
                                        try {
                                            int read = fileInputStream.read();
                                            if (read == -1) {
                                                abstractC1823rr = null;
                                            } else {
                                                AbstractC0471Se g = AbstractC0471Se.g(new C1641p(AbstractC0471Se.u(read, fileInputStream), fileInputStream));
                                                ?? obj = new Object();
                                                obj.a = 0;
                                                obj.b = -1;
                                                obj.c = NW.f;
                                                obj.g = "";
                                                try {
                                                    try {
                                                        try {
                                                            C2109wJ c2109wJ2 = C2109wJ.c;
                                                            c2109wJ2.getClass();
                                                            InterfaceC1154hN a = c2109wJ2.a(C1975uD.class);
                                                            C0497Te c0497Te = g.c;
                                                            if (c0497Te == null) {
                                                                c0497Te = new C0497Te(g);
                                                            }
                                                            a.g(obj, c0497Te, c0984em2);
                                                            a.i(obj);
                                                            g.a(0);
                                                            abstractC1823rr = obj;
                                                        } catch (IOException e2) {
                                                            if (e2.getCause() instanceof InvalidProtocolBufferException) {
                                                                throw ((InvalidProtocolBufferException) e2.getCause());
                                                            }
                                                            throw new IOException(e2.getMessage(), e2);
                                                        }
                                                    } catch (RuntimeException e3) {
                                                        if (e3.getCause() instanceof InvalidProtocolBufferException) {
                                                            throw ((InvalidProtocolBufferException) e3.getCause());
                                                        }
                                                        throw e3;
                                                    }
                                                } catch (InvalidProtocolBufferException e4) {
                                                    if (e4.a) {
                                                        throw new IOException(e4.getMessage(), e4);
                                                    }
                                                    throw e4;
                                                } catch (UninitializedMessageException e5) {
                                                    throw e5.a();
                                                }
                                            }
                                            AbstractC1823rr.e(abstractC1823rr);
                                            if (abstractC1823rr != null) {
                                                metricsBridgeService.c.add(abstractC1823rr.b());
                                            } else {
                                                metricsBridgeService.b(0);
                                                fileInputStream.close();
                                                return;
                                            }
                                        } catch (IOException e6) {
                                            throw new IOException(e6.getMessage(), e6);
                                        }
                                    } catch (InvalidProtocolBufferException e7) {
                                        if (e7.a) {
                                            throw new IOException(e7.getMessage(), e7);
                                        }
                                        throw e7;
                                    }
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable unused) {
                                    }
                                    throw th;
                                }
                            }
                        } catch (InvalidProtocolBufferException | IllegalStateException e8) {
                            Log.e("cr_MetricsBridgeService", "Malformed metrics log proto", e8);
                            metricsBridgeService.b(1);
                            metricsBridgeService.a();
                            file.delete();
                        }
                    } catch (IOException e9) {
                        metricsBridgeService.b(2);
                        Log.e("cr_MetricsBridgeService", "Failed reading proto log file", e9);
                    }
                }
            }
        });
    }

    @Override // android.app.Service
    public final void onDestroy() {
        a();
    }
}
