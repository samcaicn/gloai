package WV;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Yu, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractBinderC0643Yu extends AbstractBinderC0597Xa implements InterfaceC0669Zu {
    public AbstractBinderC0643Yu() {
        super("com.google.android.gms.common.api.internal.IStatusCallback");
    }

    @Override // WV.AbstractBinderC0597Xa
    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            Status status = (Status) AbstractC0367Oe.a(parcel, Status.CREATOR);
            AbstractBinderC0597Xa.K(parcel);
            f(status);
            return true;
        }
        return false;
    }
}
