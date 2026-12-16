package WV;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionInfo;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1656pD implements AG {
    public final C1055fs a;
    public final int b;
    public final R2 c;
    public final long d;
    public final long e;

    public C1656pD(C1055fs c1055fs, int i, R2 r2, long j, long j2) {
        this.a = c1055fs;
        this.b = i;
        this.c = r2;
        this.d = j;
        this.e = j2;
    }

    public static ConnectionTelemetryConfiguration b(C0797bs c0797bs, com.google.android.gms.common.internal.a aVar, int i) {
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration;
        ConnectionInfo connectionInfo = aVar.v;
        if (connectionInfo == null) {
            connectionTelemetryConfiguration = null;
        } else {
            connectionTelemetryConfiguration = connectionInfo.d;
        }
        if (connectionTelemetryConfiguration != null) {
            boolean z = false;
            if (connectionTelemetryConfiguration.b) {
                int[] iArr = connectionTelemetryConfiguration.d;
                if (iArr == null) {
                    int[] iArr2 = connectionTelemetryConfiguration.f;
                    if (iArr2 != null) {
                        int length = iArr2.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                break;
                            }
                            if (iArr2[i2] == i) {
                                z = true;
                                break;
                            }
                            i2++;
                        }
                        z = !z;
                    }
                    z = true;
                    break;
                }
                for (int i3 : iArr) {
                    if (i3 == i) {
                        z = true;
                        break;
                    }
                }
            }
            if (z && c0797bs.l < connectionTelemetryConfiguration.e) {
                return connectionTelemetryConfiguration;
            }
        }
        return null;
    }

    @Override // WV.AG
    public final void a(ET et) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        int i6;
        if (this.a.b()) {
            RootTelemetryConfiguration rootTelemetryConfiguration = EL.a().a;
            if (rootTelemetryConfiguration == null || rootTelemetryConfiguration.b) {
                C0797bs c0797bs = (C0797bs) this.a.j.get(this.c);
                if (c0797bs != null) {
                    A2 a2 = c0797bs.b;
                    if (a2 instanceof com.google.android.gms.common.internal.a) {
                        com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) a2;
                        boolean z2 = true;
                        int i7 = 0;
                        if (this.d > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i8 = aVar.p;
                        if (rootTelemetryConfiguration != null) {
                            z &= rootTelemetryConfiguration.c;
                            int i9 = rootTelemetryConfiguration.d;
                            int i10 = rootTelemetryConfiguration.e;
                            i = rootTelemetryConfiguration.a;
                            if (aVar.v != null && !aVar.r()) {
                                ConnectionTelemetryConfiguration b = b(c0797bs, aVar, this.b);
                                if (b != null) {
                                    if (!b.c || this.d <= 0) {
                                        z2 = false;
                                    }
                                    i10 = b.e;
                                    z = z2;
                                } else {
                                    return;
                                }
                            }
                            i3 = i9;
                            i2 = i10;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        C1055fs c1055fs = this.a;
                        if (et.j()) {
                            i4 = 0;
                        } else {
                            if (et.d) {
                                i4 = 100;
                            } else {
                                Exception h = et.h();
                                if (h instanceof ApiException) {
                                    Status status = ((ApiException) h).a;
                                    int i11 = status.a;
                                    ConnectionResult connectionResult = status.d;
                                    if (connectionResult == null) {
                                        i7 = -1;
                                    } else {
                                        i7 = connectionResult.b;
                                    }
                                    i4 = i11;
                                } else {
                                    i4 = 101;
                                }
                            }
                            i7 = -1;
                        }
                        if (z) {
                            long j3 = this.d;
                            long currentTimeMillis = System.currentTimeMillis();
                            i5 = i2;
                            i6 = (int) (SystemClock.elapsedRealtime() - this.e);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            i5 = i2;
                            j = 0;
                            j2 = 0;
                            i6 = -1;
                        }
                        HandlerC0710aW handlerC0710aW = c1055fs.m;
                        handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(18, new C1720qD(new MethodInvocation(this.b, i4, i7, j, j2, null, null, i8, i6), i, i3, i5)));
                    }
                }
            }
        }
    }
}
