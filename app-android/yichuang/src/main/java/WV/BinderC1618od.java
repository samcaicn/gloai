package WV;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.od, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BinderC1618od extends Binder implements InterfaceC0254Ju {
    public final /* synthetic */ C1809rd a;

    public BinderC1618od(C1809rd c1809rd) {
        this.a = c1809rd;
        attachInterface(this, "org.chromium.base.process_launcher.IParentProcess");
    }

    @Override // WV.InterfaceC0254Ju
    public final void c() {
        C1809rd c1809rd;
        synchronized (this.a.a) {
            c1809rd = this.a;
            c1809rd.L = true;
        }
        c1809rd.b.post(new RunnableC1554nd(this));
    }

    @Override // WV.InterfaceC0254Ju
    public final void g(final int i, final int i2, final long j, final Bundle bundle) {
        this.a.b.post(new Runnable() { // from class: WV.md
            /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r6 = this;
                    WV.od r0 = WV.BinderC1618od.this
                    int r1 = r2
                    int r2 = r3
                    long r3 = r4
                    android.os.Bundle r6 = r6
                    WV.rd r0 = r0.a
                    int r5 = r0.o
                    if (r5 == 0) goto L24
                    java.lang.StringBuilder r6 = new java.lang.StringBuilder
                    java.lang.String r0 = "Pid was sent more than once: pid="
                    r6.<init>(r0)
                    r6.append(r5)
                    java.lang.String r6 = r6.toString()
                    java.lang.String r0 = "cr_ChildProcessConn"
                    android.util.Log.e(r0, r6)
                    return
                L24:
                    r0.o = r1
                    r0.p = r2
                    WV.zd r1 = r0.j
                    if (r1 == 0) goto La6
                    WV.Ad r1 = r1.a
                    WV.Ed r1 = r1.b
                    r1.getClass()
                    boolean r1 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.k
                    WV.Ky r1 = WV.C0284Ky.i
                    int r1 = android.os.Build.VERSION.SDK_INT
                    r2 = 30
                    if (r1 > r2) goto L3e
                    goto La6
                L3e:
                    int r1 = r0.p
                    if (r1 == 0) goto L94
                    if (r6 != 0) goto L45
                    goto La6
                L45:
                    int r2 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.r
                    if (r2 == 0) goto L4a
                    goto La6
                L4a:
                    org.chromium.content.browser.ChildProcessLauncherHelperImpl.r = r1
                    org.chromium.content.browser.ChildProcessLauncherHelperImpl.s = r6
                    WV.Ky r6 = WV.C0284Ky.i
                    WV.Jy r6 = r6.d
                    WV.Ky r6 = r6.b
                    r6.getClass()
                    int r6 = r0.o
                    java.util.HashMap r1 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.o
                    java.util.Set r1 = r1.entrySet()
                    java.util.Iterator r1 = r1.iterator()
                L63:
                    boolean r2 = r1.hasNext()
                    if (r2 == 0) goto La6
                    java.lang.Object r2 = r1.next()
                    java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                    java.lang.Object r5 = r2.getKey()
                    java.lang.Integer r5 = (java.lang.Integer) r5
                    int r5 = r5.intValue()
                    if (r6 == r5) goto L63
                    java.lang.Object r2 = r2.getValue()
                    org.chromium.content.browser.ChildProcessLauncherHelperImpl r2 = (org.chromium.content.browser.ChildProcessLauncherHelperImpl) r2
                    WV.Ad r2 = r2.f
                    WV.rd r2 = r2.h
                    int r5 = r2.p
                    if (r5 != 0) goto L63
                    android.os.Bundle r5 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.s
                    WV.ft r2 = r2.k
                    if (r2 != 0) goto L90
                    goto L63
                L90:
                    r2.i(r5)     // Catch: android.os.RemoteException -> L63
                    goto L63
                L94:
                    int r6 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.r
                    if (r6 == 0) goto La6
                    android.os.Bundle r6 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.s
                    if (r6 == 0) goto La6
                    android.os.Bundle r6 = org.chromium.content.browser.ChildProcessLauncherHelperImpl.s
                    WV.ft r1 = r0.k
                    if (r1 != 0) goto La3
                    goto La6
                La3:
                    r1.i(r6)     // Catch: android.os.RemoteException -> La6
                La6:
                    r6 = 0
                    r0.j = r6
                    int r1 = WV.C1809rd.M
                    int r2 = r0.p
                    if (r1 == r2) goto Lb8
                    if (r2 == 0) goto Lb8
                    WV.C1809rd.M = r2
                    java.lang.String r1 = "Android.ChildProcessStartTimeV2.Zygote"
                    WV.AbstractC1663pK.b(r3, r1)
                Lb8:
                    WV.zd r1 = r0.i
                    if (r1 == 0) goto Lbf
                    r1.d()
                Lbf:
                    r0.i = r6
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: WV.RunnableC1490md.run():void");
            }
        });
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        Object obj;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("org.chromium.base.process_launcher.IParentProcess");
        }
        if (i == 1598968902) {
            parcel2.writeString("org.chromium.base.process_launcher.IParentProcess");
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                c();
                parcel2.writeNoException();
            } else {
                p(parcel.readString());
                parcel2.writeNoException();
            }
        } else {
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            long readLong = parcel.readLong();
            if (parcel.readInt() != 0) {
                obj = Bundle.CREATOR.createFromParcel(parcel);
            } else {
                obj = null;
            }
            g(readInt, readInt2, readLong, (Bundle) obj);
        }
        return true;
    }

    @Override // WV.InterfaceC0254Ju
    public final void p(String str) {
        C1809rd c1809rd;
        synchronized (this.a.a) {
            c1809rd = this.a;
            c1809rd.K = str;
        }
        c1809rd.b.post(new RunnableC1554nd(this));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
