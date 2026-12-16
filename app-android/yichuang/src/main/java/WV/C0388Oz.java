package WV;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.ConnectionInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Oz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0388Oz extends com.google.android.gms.common.internal.a {
    public final C2243yP A;
    public final C2243yP B;
    public final C2243yP z;

    public C0388Oz(Context context, Looper looper, C0264Ke c0264Ke, InterfaceC0536Ur interfaceC0536Ur, InterfaceC0562Vr interfaceC0562Vr) {
        super(context, looper, 23, c0264Ke, interfaceC0536Ur, interfaceC0562Vr);
        this.z = new C2243yP(0);
        this.A = new C2243yP(0);
        this.B = new C2243yP(0);
    }

    @Override // WV.A2
    public final int b() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface e(IBinder iBinder) {
        int i = AbstractBinderC0434Qt.a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof InterfaceC0460Rt) {
            return (InterfaceC0460Rt) queryLocalInterface;
        }
        return new AbstractC0467Sa(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] h() {
        return AbstractC0557Vm.b;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Feature[] l() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.internal.a
    public final String n() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String o() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final void s() {
        System.currentTimeMillis();
        synchronized (this.z) {
            this.z.clear();
        }
        synchronized (this.A) {
            this.A.clear();
        }
        synchronized (this.B) {
            this.B.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean u() {
        return true;
    }

    public final boolean v() {
        Feature[] featureArr;
        Feature feature = AbstractC0557Vm.a;
        ConnectionInfo connectionInfo = this.v;
        Feature feature2 = null;
        if (connectionInfo == null) {
            featureArr = null;
        } else {
            featureArr = connectionInfo.b;
        }
        if (featureArr != null) {
            int length = featureArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Feature feature3 = featureArr[i];
                if ("location_updates_with_callback".equals(feature3.a)) {
                    feature2 = feature3;
                    break;
                }
                i++;
            }
            if (feature2 != null && feature2.S() >= feature.S()) {
                return true;
            }
        }
        return false;
    }
}
