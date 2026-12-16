package WV;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.vision.face.internal.client.FaceSettingsParcel;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0168Gm implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, com.google.android.gms.vision.face.internal.client.FaceSettingsParcel, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        float f = -1.0f;
        int i3 = 0;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    i = AbstractC2112wM.p(parcel, readInt);
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    i3 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 4:
                    i2 = AbstractC2112wM.p(parcel, readInt);
                    break;
                case 5:
                    z = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 6:
                    z2 = AbstractC2112wM.m(parcel, readInt);
                    break;
                case 7:
                    f = AbstractC2112wM.n(parcel, readInt);
                    break;
                default:
                    AbstractC2112wM.s(parcel, readInt);
                    break;
            }
        }
        AbstractC2112wM.k(parcel, t);
        ?? abstractSafeParcelable = new AbstractSafeParcelable();
        abstractSafeParcelable.a = i;
        abstractSafeParcelable.b = i3;
        abstractSafeParcelable.c = i2;
        abstractSafeParcelable.d = z;
        abstractSafeParcelable.e = z2;
        abstractSafeParcelable.f = f;
        return abstractSafeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new FaceSettingsParcel[i];
    }
}
