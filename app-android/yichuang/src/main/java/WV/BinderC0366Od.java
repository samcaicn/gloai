package WV;

import android.content.pm.ApplicationInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.List;
import org.chromium.base.ThreadUtils;
import org.chromium.base.process_launcher.FileDescriptorInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Od, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC0366Od extends Binder implements InterfaceC1056ft {
    public static final /* synthetic */ int b = 0;
    public final /* synthetic */ C0392Pd a;

    public BinderC0366Od(C0392Pd c0392Pd) {
        this.a = c0392Pd;
        attachInterface(this, "org.chromium.base.process_launcher.IChildProcessService");
    }

    @Override // WV.InterfaceC1056ft
    public final boolean B(String str) {
        synchronized (this.a.d) {
            try {
                int callingPid = Binder.getCallingPid();
                C0392Pd c0392Pd = this.a;
                int i = c0392Pd.g;
                if (i == 0 && c0392Pd.h == null) {
                    c0392Pd.g = callingPid;
                    c0392Pd.h = str;
                } else {
                    if (i != callingPid) {
                        Log.e("cr_ChildProcessService", "Service is already bound by pid " + i + ", cannot bind for pid " + callingPid);
                        return false;
                    }
                    if (!TextUtils.equals(c0392Pd.h, str)) {
                        Log.w("cr_ChildProcessService", "Service is already bound by " + this.a.h + ", cannot bind for " + str);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // WV.InterfaceC1056ft
    public final ApplicationInfo F() {
        return this.a.c.getApplicationInfo();
    }

    @Override // WV.InterfaceC1056ft
    public final void i(Bundle bundle) {
        this.a.a.getClass();
        C0284Ky.i.d.b.getClass();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, WV.Iu] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Object obj;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.base.process_launcher.IChildProcessService");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.base.process_launcher.IChildProcessService");
            return true;
        }
        InterfaceC0254Ju interfaceC0254Ju = null;
        Object obj2 = null;
        Parcelable.Creator creator = Bundle.CREATOR;
        switch (i) {
            case 1:
                boolean B = B(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(B ? 1 : 0);
                return true;
            case 2:
                ApplicationInfo F = F();
                parcel2.writeNoException();
                if (F != null) {
                    parcel2.writeInt(1);
                    F.writeToParcel(parcel2, 1);
                    return true;
                }
                parcel2.writeInt(0);
                return true;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                if (parcel.readInt() != 0) {
                    obj = creator.createFromParcel(parcel);
                } else {
                    obj = null;
                }
                Bundle bundle = (Bundle) obj;
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("org.chromium.base.process_launcher.IParentProcess");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0254Ju)) {
                        interfaceC0254Ju = (InterfaceC0254Ju) queryLocalInterface;
                    } else {
                        ?? obj3 = new Object();
                        obj3.a = readStrongBinder;
                        interfaceC0254Ju = obj3;
                    }
                }
                u(bundle, interfaceC0254Ju, parcel.createBinderArrayList(), parcel.readStrongBinder());
                return true;
            case 4:
                y();
                return true;
            case 5:
                x(parcel.readInt());
                return true;
            case 6:
                J.N.V(20);
                return true;
            case 7:
                q();
                return true;
            case 8:
                if (parcel.readInt() != 0) {
                    obj2 = creator.createFromParcel(parcel);
                }
                i((Bundle) obj2);
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // WV.InterfaceC1056ft
    public final void q() {
        synchronized (this.a.e) {
            try {
                if (!this.a.l) {
                    Log.e("cr_ChildProcessService", "Cannot dump process stack before native is loaded");
                } else {
                    J.N.V(18);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // WV.InterfaceC1056ft
    public final void u(Bundle bundle, InterfaceC0254Ju interfaceC0254Ju, List list, IBinder iBinder) {
        synchronized (this.a.d) {
            try {
                C0392Pd c0392Pd = this.a;
                if (c0392Pd.f && c0392Pd.g == 0) {
                    Log.e("cr_ChildProcessService", "Service has not been bound with bindToCaller()");
                    interfaceC0254Ju.g(-1, 0, 0L, null);
                    return;
                }
                int myPid = Process.myPid();
                synchronized (C0284Ky.i.e) {
                }
                interfaceC0254Ju.g(myPid, 0, -1L, null);
                C0392Pd c0392Pd2 = this.a;
                c0392Pd2.n = interfaceC0254Ju;
                bundle.setClassLoader(c0392Pd2.c.getClassLoader());
                synchronized (c0392Pd2.i) {
                    try {
                        if (c0392Pd2.j == null) {
                            c0392Pd2.j = bundle.getStringArray("org.chromium.base.process_launcher.extra.command_line");
                            c0392Pd2.i.notifyAll();
                        }
                        Parcelable[] parcelableArray = bundle.getParcelableArray("org.chromium.base.process_launcher.extra.extraFiles");
                        if (parcelableArray != null) {
                            FileDescriptorInfo[] fileDescriptorInfoArr = new FileDescriptorInfo[parcelableArray.length];
                            c0392Pd2.k = fileDescriptorInfoArr;
                            System.arraycopy(parcelableArray, 0, fileDescriptorInfoArr, 0, parcelableArray.length);
                        }
                        c0392Pd2.a.b(bundle, list, iBinder);
                        c0392Pd2.i.notifyAll();
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    @Override // WV.InterfaceC1056ft
    public final void x(final int i) {
        ThreadUtils.d(new Runnable() { // from class: WV.Nd
            @Override // java.lang.Runnable
            public final void run() {
                C2294zC c2294zC = C2294zC.g;
                int i2 = c2294zC.a;
                int i3 = i;
                if (i3 >= i2) {
                    c2294zC.b(i3);
                }
            }
        });
    }

    @Override // WV.InterfaceC1056ft
    public final void y() {
        Process.killProcess(Process.myPid());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
