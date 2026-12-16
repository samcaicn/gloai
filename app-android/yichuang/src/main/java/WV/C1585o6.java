package WV;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.IInterface;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.chromium.android_webview.AwBrowserProcess;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.o6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1585o6 extends AbstractServiceConnectionC1922tO {
    public boolean c;

    @Override // WV.AbstractServiceConnectionC1922tO
    public final void a(final IBinder iBinder) {
        if (this.c) {
            return;
        }
        this.c = true;
        PostTask.c(0, new Runnable() { // from class: WV.n6
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, WV.hu] */
            /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, WV.q, WV.rr, WV.uD] */
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1250iu interfaceC1250iu;
                int i;
                C1585o6 c1585o6 = C1585o6.this;
                c1585o6.getClass();
                int i2 = AwBrowserProcess.a;
                try {
                    try {
                        int i3 = BinderC2231yD.b;
                        IBinder iBinder2 = iBinder;
                        if (iBinder2 == null) {
                            interfaceC1250iu = null;
                        } else {
                            IInterface queryLocalInterface = iBinder2.queryLocalInterface("org.chromium.android_webview.common.services.IMetricsBridgeService");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC1250iu)) {
                                interfaceC1250iu = (InterfaceC1250iu) queryLocalInterface;
                            } else {
                                ?? obj = new Object();
                                obj.a = iBinder2;
                                interfaceC1250iu = obj;
                            }
                        }
                        List<byte[]> j = interfaceC1250iu.j();
                        AbstractC1663pK.d(j.size(), "Android.WebView.NonEmbeddedMetrics.NumHistograms");
                        long currentTimeMillis = System.currentTimeMillis();
                        for (byte[] bArr : j) {
                            C1975uD c1975uD = C1975uD.n;
                            int length = bArr.length;
                            C0984em c0984em = C0984em.b;
                            C2109wJ c2109wJ = C2109wJ.c;
                            if (length != 0) {
                                ?? obj2 = new Object();
                                obj2.a = 0;
                                obj2.b = -1;
                                obj2.c = NW.f;
                                obj2.g = "";
                                try {
                                    C2109wJ c2109wJ2 = C2109wJ.c;
                                    c2109wJ2.getClass();
                                    InterfaceC1154hN a = c2109wJ2.a(C1975uD.class);
                                    a.j(obj2, bArr, 0, length, new P3());
                                    a.i(obj2);
                                    c1975uD = obj2;
                                } catch (InvalidProtocolBufferException e) {
                                    if (e.a) {
                                        throw new IOException(e.getMessage(), e);
                                    }
                                    throw e;
                                } catch (UninitializedMessageException e2) {
                                    throw e2.a();
                                } catch (IOException e3) {
                                    if (e3.getCause() instanceof InvalidProtocolBufferException) {
                                        throw ((InvalidProtocolBufferException) e3.getCause());
                                    }
                                    throw new IOException(e3.getMessage(), e3);
                                } catch (IndexOutOfBoundsException unused) {
                                    throw InvalidProtocolBufferException.h();
                                }
                            }
                            AbstractC1823rr.e(c1975uD);
                            D8.a(c1975uD);
                            if ((c1975uD.e & 1) != 0) {
                                C1847sD c1847sD = c1975uD.l;
                                if (c1847sD == null) {
                                    c1847sD = C1847sD.f;
                                }
                                long minutes = TimeUnit.MILLISECONDS.toMinutes(currentTimeMillis - c1847sD.e);
                                if (minutes > 2147483647L) {
                                    i = Integer.MAX_VALUE;
                                } else if (minutes < -2147483648L) {
                                    i = Integer.MIN_VALUE;
                                } else {
                                    i = (int) minutes;
                                }
                                AbstractC1663pK.f(i, "Android.WebView.NonEmbeddedMetrics.HistogramRecordAge", AwBrowserProcess.a * 4, 50);
                            }
                        }
                        AbstractC1663pK.h(0, 3, "Android.WebView.NonEmbeddedMetrics.TransmissionResult");
                    } catch (Exception unused2) {
                        AbstractC1663pK.h(2, 3, "Android.WebView.NonEmbeddedMetrics.TransmissionResult");
                    }
                } catch (InvalidProtocolBufferException unused3) {
                    AbstractC1663pK.h(1, 3, "Android.WebView.NonEmbeddedMetrics.TransmissionResult");
                }
                AbstractC0721ah.a.unbindService(c1585o6);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
