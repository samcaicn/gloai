package WV;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2242yO extends AbstractRunnableC2240yM {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ ServiceConnectionC2306zO c;

    public C2242yO(ServiceConnectionC2306zO serviceConnectionC2306zO, IBinder iBinder) {
        this.b = iBinder;
        this.c = serviceConnectionC2306zO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [WV.Ht] */
    @Override // WV.AbstractRunnableC2240yM
    public final void b() {
        ?? abstractC0467Sa;
        AO ao = this.c.a;
        ao.i.getClass();
        int i = AbstractBinderC0175Gt.a;
        IBinder iBinder = this.b;
        if (iBinder == null) {
            abstractC0467Sa = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
            if (queryLocalInterface instanceof InterfaceC0201Ht) {
                abstractC0467Sa = (InterfaceC0201Ht) queryLocalInterface;
            } else {
                abstractC0467Sa = new AbstractC0467Sa(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
            }
        }
        ao.n = abstractC0467Sa;
        int i2 = 0;
        GA ga = ao.b;
        ga.b("linkToDeath", new Object[0]);
        try {
            ((AbstractC0467Sa) ao.n).a.linkToDeath(ao.k, 0);
        } catch (RemoteException e) {
            ga.a(e, "linkToDeath failed", new Object[0]);
        }
        ao.g = false;
        ArrayList arrayList = ao.d;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        ao.d.clear();
    }
}
