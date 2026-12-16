package WV;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.ObjectWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zt, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2337zt extends AbstractC0467Sa implements InterfaceC0045Bt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6, types: [WV.Hu] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final InterfaceC0202Hu K(ObjectWrapper objectWrapper, String str, boolean z, long j) {
        ?? abstractC0467Sa;
        Parcel n = n();
        AbstractC0367Oe.c(n, objectWrapper);
        n.writeString(str);
        n.writeInt(z ? 1 : 0);
        n.writeLong(j);
        Parcel t = t(n, 7);
        IBinder readStrongBinder = t.readStrongBinder();
        String str2 = AbstractBinderC0176Gu.DESCRIPTOR;
        if (readStrongBinder == null) {
            abstractC0467Sa = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(AbstractBinderC0176Gu.DESCRIPTOR);
            if (queryLocalInterface instanceof InterfaceC0202Hu) {
                abstractC0467Sa = (InterfaceC0202Hu) queryLocalInterface;
            } else {
                abstractC0467Sa = new AbstractC0467Sa(readStrongBinder, AbstractBinderC0176Gu.DESCRIPTOR);
            }
        }
        t.recycle();
        return abstractC0467Sa;
    }
}
