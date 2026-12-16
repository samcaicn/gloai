package WV;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.chromium.android_webview.services.MetricsBridgeService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC2231yD extends Binder implements InterfaceC1250iu {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ MetricsBridgeService a;

    public BinderC2231yD(MetricsBridgeService metricsBridgeService) {
        this.a = metricsBridgeService;
        attachInterface(this, "org.chromium.android_webview.common.services.IMetricsBridgeService");
    }

    @Override // WV.InterfaceC1250iu
    public final List j() {
        FutureTask futureTask = new FutureTask(new Callable() { // from class: WV.wD
            @Override // java.util.concurrent.Callable
            public final Object call() {
                MetricsBridgeService metricsBridgeService = BinderC2231yD.this.a;
                ArrayList arrayList = metricsBridgeService.c;
                metricsBridgeService.c = new ArrayList();
                metricsBridgeService.a();
                metricsBridgeService.a.delete();
                return arrayList;
            }
        });
        MetricsBridgeService.e.execute(futureTask);
        try {
            return (List) futureTask.get();
        } catch (InterruptedException e) {
            Log.e("cr_MetricsBridgeService", "retrieveNonembeddedMetrics future task interrupted", e);
            return new ArrayList();
        } catch (ExecutionException e2) {
            Log.e("cr_MetricsBridgeService", "error executing retrieveNonembeddedMetrics future task", e2);
            return new ArrayList();
        }
    }

    @Override // WV.InterfaceC1250iu
    public final void k(final byte[] bArr) {
        if (Binder.getCallingUid() == Process.myUid()) {
            MetricsBridgeService.e.execute(new Runnable() { // from class: WV.xD
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, WV.q, WV.rr, WV.uD] */
                @Override // java.lang.Runnable
                public final void run() {
                    byte[] bArr2 = bArr;
                    MetricsBridgeService metricsBridgeService = BinderC2231yD.this.a;
                    if (metricsBridgeService.c.size() >= 512) {
                        Log.w("cr_MetricsBridgeService", "retained records has reached the max capacity, dropping record");
                        return;
                    }
                    try {
                        C1975uD c1975uD = C1975uD.n;
                        int length = bArr2.length;
                        C0984em c0984em = C0984em.b;
                        C2109wJ c2109wJ = C2109wJ.c;
                        if (length != 0) {
                            ?? obj = new Object();
                            obj.a = 0;
                            obj.b = -1;
                            obj.c = NW.f;
                            obj.g = "";
                            try {
                                C2109wJ c2109wJ2 = C2109wJ.c;
                                c2109wJ2.getClass();
                                InterfaceC1154hN a = c2109wJ2.a(C1975uD.class);
                                a.j(obj, bArr2, 0, length, new P3());
                                a.i(obj);
                                c1975uD = obj;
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
                        metricsBridgeService.c.add(bArr2);
                        if (metricsBridgeService.b == null) {
                            metricsBridgeService.b = new FileOutputStream(metricsBridgeService.a, true);
                        }
                        FileOutputStream fileOutputStream = metricsBridgeService.b;
                        c1975uD.c(fileOutputStream);
                        fileOutputStream.flush();
                    } catch (InvalidProtocolBufferException e4) {
                        Log.e("cr_MetricsBridgeService", "Malformed metrics log proto", e4);
                    } catch (IOException e5) {
                        Log.e("cr_MetricsBridgeService", "Failed to write to file", e5);
                    }
                }
            });
            return;
        }
        throw new SecurityException("recordMetrics() may only be called by non-embedded WebView processes");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.android_webview.common.services.IMetricsBridgeService");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.android_webview.common.services.IMetricsBridgeService");
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            List j = j();
            parcel2.writeNoException();
            parcel2.writeList(j);
        } else {
            k(parcel.createByteArray());
            parcel2.writeNoException();
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
