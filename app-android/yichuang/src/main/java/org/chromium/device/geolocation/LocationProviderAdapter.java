package org.chromium.device.geolocation;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1171he;
import WV.C0596Wz;
import WV.InterfaceC0440Qz;
import WV.RunnableC0466Rz;
import WV.RunnableC0492Sz;
import android.location.Location;
import android.util.Log;
import java.util.concurrent.FutureTask;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LocationProviderAdapter {
    public InterfaceC0440Qz a;

    public static void a(String str) {
        Log.e("cr_LocationProvider", "newErrorAvailable " + str);
        N.VO(12, str);
    }

    public static void b(Location location) {
        boolean hasAltitude = location.hasAltitude();
        double altitude = location.getAltitude();
        boolean hasAccuracy = location.hasAccuracy();
        N.VDDDDDDDZZZZ(0, location.getLatitude(), location.getLongitude(), location.getTime() / 1000.0d, altitude, location.getAccuracy(), location.getBearing(), location.getSpeed(), hasAltitude, hasAccuracy, location.hasBearing(), location.hasSpeed());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.chromium.device.geolocation.LocationProviderAdapter] */
    /* JADX WARN: Type inference failed for: r1v3, types: [WV.Qz, java.lang.Object] */
    public static LocationProviderAdapter create() {
        ?? obj = new Object();
        InterfaceC0440Qz interfaceC0440Qz = LocationProviderFactory.a;
        if (interfaceC0440Qz == null) {
            if (LocationProviderFactory.b && AbstractC1171he.a(AbstractC0721ah.a)) {
                LocationProviderFactory.a = new C0596Wz(AbstractC0721ah.a);
            } else {
                LocationProviderFactory.a = new Object();
            }
            interfaceC0440Qz = LocationProviderFactory.a;
        }
        obj.a = interfaceC0440Qz;
        return obj;
    }

    public final void start(boolean z) {
        PostTask.d(7, new FutureTask(new RunnableC0466Rz(this, z), null));
    }

    public final void stop() {
        PostTask.d(7, new FutureTask(new RunnableC0492Sz(this), null));
    }
}
