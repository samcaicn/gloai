package WV;

import android.location.Location;
import com.google.android.gms.location.LocationResult;
import java.util.List;
import org.chromium.device.geolocation.LocationProviderAdapter;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Lz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0310Lz implements InterfaceC1959tz {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0310Lz(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // WV.InterfaceC1959tz
    public final void a(C0570Vz c0570Vz) {
        Location location;
        C1895sz c1895sz;
        switch (this.a) {
            case 0:
                c0570Vz.getClass();
                LocationResult locationResult = (LocationResult) this.b;
                if (locationResult != null) {
                    List list = locationResult.a;
                    int size = list.size();
                    if (size == 0) {
                        location = null;
                    } else {
                        location = (Location) list.get(size - 1);
                    }
                    if (location != null) {
                        LocationProviderAdapter.b(location);
                        return;
                    }
                    return;
                }
                return;
            default:
                C0333Mw c0333Mw = ((BinderC0362Nz) this.b).a;
                synchronized (c0333Mw) {
                    c0333Mw.b = false;
                    c1895sz = c0333Mw.a.c;
                }
                if (c1895sz != null) {
                    c0333Mw.c.c(c1895sz, 2441);
                    return;
                }
                return;
        }
    }
}
