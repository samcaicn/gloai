package org.chromium.content.app;

import J.N;
import WV.BinderC1952ts;
import WV.C0284Ky;
import WV.InterfaceC0538Ut;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.window.InputTransferToken;
import java.util.List;
import org.chromium.base.UnguessableToken;
import org.chromium.content.common.InputTransferTokenWrapper;
import org.chromium.content.common.SurfaceWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ContentChildProcessServiceDelegate {
    public IBinder a;
    public InterfaceC0538Ut b;
    public int c;
    public long d;
    public SparseArray e;

    public final void a() {
        C0284Ky c0284Ky = C0284Ky.i;
        synchronized (c0284Ky.e) {
            c0284Ky.d();
        }
        N.VO(10, this);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [WV.St, java.lang.Object] */
    public final void b(Bundle bundle, List list, IBinder iBinder) {
        this.a = iBinder;
        InterfaceC0538Ut interfaceC0538Ut = null;
        interfaceC0538Ut = null;
        interfaceC0538Ut = null;
        if (list != null && !list.isEmpty()) {
            IBinder iBinder2 = (IBinder) list.get(0);
            int i = BinderC1952ts.a;
            if (iBinder2 != null) {
                IInterface queryLocalInterface = iBinder2.queryLocalInterface("org.chromium.content.common.IGpuProcessCallback");
                if (queryLocalInterface != null && (queryLocalInterface instanceof InterfaceC0538Ut)) {
                    interfaceC0538Ut = (InterfaceC0538Ut) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.a = iBinder2;
                    interfaceC0538Ut = obj;
                }
            }
        }
        this.b = interfaceC0538Ut;
        this.c = bundle.getInt("com.google.android.apps.chrome.extra.cpu_count");
        this.d = bundle.getLong("com.google.android.apps.chrome.extra.cpu_features");
        C0284Ky.i.d.b.getClass();
    }

    public final void forwardInputTransferToken(int i, InputTransferToken inputTransferToken) {
        InterfaceC0538Ut interfaceC0538Ut = this.b;
        if (interfaceC0538Ut == null) {
            Log.e("cr_ContentCPSDelegate", "No callback interface has been provided.");
            return;
        }
        try {
            interfaceC0538Ut.E(i, new InputTransferTokenWrapper(inputTransferToken));
        } catch (RemoteException e) {
            Log.e("cr_ContentCPSDelegate", "Unable to call forwardInputTransferToken: %s", e);
        }
    }

    public final void forwardSurfaceForSurfaceRequest(UnguessableToken unguessableToken, Surface surface) {
        InterfaceC0538Ut interfaceC0538Ut = this.b;
        try {
            if (interfaceC0538Ut == null) {
                Log.e("cr_ContentCPSDelegate", "No callback interface has been provided.");
            } else {
                interfaceC0538Ut.z(unguessableToken, surface);
            }
        } catch (RemoteException e) {
            Log.e("cr_ContentCPSDelegate", "Unable to call forwardSurfaceForSurfaceRequest: %s", e);
        } finally {
            surface.release();
        }
    }

    public final SurfaceWrapper getViewSurface(int i) {
        InterfaceC0538Ut interfaceC0538Ut = this.b;
        if (interfaceC0538Ut == null) {
            Log.e("cr_ContentCPSDelegate", "No callback interface has been provided.");
            return null;
        }
        try {
            return interfaceC0538Ut.H(i);
        } catch (RemoteException e) {
            Log.e("cr_ContentCPSDelegate", "Unable to call getViewSurface: %s", e);
            return null;
        }
    }

    public final void setFileDescriptorsIdsToKeys(int[] iArr, String[] strArr) {
        this.e = new SparseArray();
        for (int i = 0; i < iArr.length; i++) {
            this.e.put(iArr[i], strArr[i]);
        }
    }
}
