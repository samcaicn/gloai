package WV;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import java.util.List;
import org.chromium.base.ThreadUtils;
import org.chromium.device.geolocation.LocationProviderAdapter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Tz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0518Tz implements LocationListener, InterfaceC0440Qz {
    public LocationManager a;
    public boolean b;

    @Override // WV.InterfaceC0440Qz
    public final void a() {
        c();
    }

    @Override // WV.InterfaceC0440Qz
    public final void b(boolean z) {
        C0518Tz c0518Tz;
        Criteria criteria;
        c();
        if (this.a == null) {
            this.a = (LocationManager) AbstractC0721ah.a.getSystemService("location");
        }
        LocationManager locationManager = this.a;
        if (locationManager == null) {
            Log.e("cr_LocationProvider", "Could not get location manager.");
            return;
        }
        List<String> providers = locationManager.getProviders(true);
        if (providers != null && providers.size() == 1 && providers.get(0).equals("passive")) {
            Location lastKnownLocation = this.a.getLastKnownLocation("passive");
            if (lastKnownLocation != null) {
                LocationProviderAdapter.b(lastKnownLocation);
                return;
            }
            return;
        }
        this.b = true;
        try {
            criteria = new Criteria();
            Context context = AbstractC0721ah.a;
            if (z && context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                criteria.setAccuracy(1);
            }
            c0518Tz = this;
        } catch (IllegalArgumentException unused) {
            c0518Tz = this;
        } catch (SecurityException unused2) {
            c0518Tz = this;
        }
        try {
            this.a.requestLocationUpdates(0L, 0.0f, criteria, c0518Tz, ThreadUtils.c());
        } catch (IllegalArgumentException unused3) {
            Log.e("cr_LocationProvider", "Caught IllegalArgumentException registering for location updates.");
            c0518Tz.c();
        } catch (SecurityException unused4) {
            Log.e("cr_LocationProvider", "Caught security exception while registering for location updates from the system. The application does not have sufficient geolocation permissions.");
            c0518Tz.c();
            LocationProviderAdapter.a("application does not have sufficient geolocation permissions.");
        }
    }

    public final void c() {
        if (!this.b) {
            return;
        }
        this.b = false;
        this.a.removeUpdates(this);
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (this.b) {
            LocationProviderAdapter.b(location);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
