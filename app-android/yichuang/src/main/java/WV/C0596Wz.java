package WV;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import org.chromium.base.ThreadUtils;
import org.chromium.device.geolocation.LocationProviderAdapter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0596Wz implements InterfaceC0440Qz {
    public final Context a;
    public final C0359Nw b;
    public C0570Vz c;

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.Pr, WV.Nw] */
    public C0596Wz(Context context) {
        Log.i("cr_LocationProvider", "Google Play Services");
        this.a = context;
        this.b = new AbstractC0406Pr(context, C0359Nw.l, InterfaceC2284z2.a, C0380Or.c);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.HB, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, WV.Jw] */
    @Override // WV.InterfaceC0440Qz
    public final void a() {
        C0570Vz c0570Vz = this.c;
        if (c0570Vz != null) {
            C0359Nw c0359Nw = this.b;
            c0359Nw.getClass();
            ET c = c0359Nw.c(new C1895sz(c0570Vz, C0570Vz.class.getSimpleName()), 2418);
            ?? obj = new Object();
            ?? obj2 = new Object();
            c.getClass();
            c.b.a(new C1044fh(obj, obj2, new ET()));
            c.g();
            this.c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [WV.EG, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [WV.Vz, java.lang.Object] */
    @Override // WV.InterfaceC0440Qz
    public final void b(boolean z) {
        LocationRequest locationRequest = new LocationRequest();
        if (this.a.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
            z = false;
        }
        if (z) {
            locationRequest.a = 100;
            locationRequest.U(500L);
        } else {
            locationRequest.a = 102;
            locationRequest.U(1000L);
        }
        a();
        ?? obj = new Object();
        this.c = obj;
        try {
            this.b.d(locationRequest, obj, ThreadUtils.c()).b(new Object());
        } catch (IllegalStateException e) {
            Log.e("cr_LocationProvider", "mClient.requestLocationUpdates() ".concat(String.valueOf(e)));
            LocationProviderAdapter.a("Failed to request location updates: " + e.toString());
        } catch (SecurityException e2) {
            Log.e("cr_LocationProvider", "mClient.requestLocationUpdates() missing permissions ".concat(String.valueOf(e2)));
            LocationProviderAdapter.a("Failed to request location updates due to permissions: " + e2.toString());
        }
    }
}
