package WV;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2176xM {
    public static int a(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void b(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    public static void c(Parcel parcel, int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeBundle(bundle);
        b(parcel, a);
    }

    public static void d(Parcel parcel, int i, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeByteArray(bArr);
        b(parcel, a);
    }

    public static void e(Parcel parcel, int i, byte[][] bArr) {
        if (bArr == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        b(parcel, a);
    }

    public static void f(Parcel parcel, int i, int i2) {
        if (i2 >= 65535) {
            parcel.writeInt(i | (-65536));
            parcel.writeInt(i2);
        } else {
            parcel.writeInt(i | (i2 << 16));
        }
    }

    public static void g(Parcel parcel, int i, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeStrongBinder(iBinder);
        b(parcel, a);
    }

    public static void h(Parcel parcel, int i, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeIntArray(iArr);
        b(parcel, a);
    }

    public static void i(Parcel parcel, List list) {
        if (list == null) {
            return;
        }
        int a = a(parcel, 3);
        int size = list.size();
        parcel.writeInt(size);
        for (int i = 0; i < size; i++) {
            parcel.writeInt(((Integer) list.get(i)).intValue());
        }
        b(parcel, a);
    }

    public static void j(Parcel parcel, int i, Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return;
        }
        int a = a(parcel, i);
        parcelable.writeToParcel(parcel, i2);
        b(parcel, a);
    }

    public static void k(Parcel parcel, int i, String str) {
        if (str == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeString(str);
        b(parcel, a);
    }

    public static void l(Parcel parcel, int i, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeStringArray(strArr);
        b(parcel, a);
    }

    public static void m(Parcel parcel, int i, Parcelable[] parcelableArr, int i2) {
        if (parcelableArr == null) {
            return;
        }
        int a = a(parcel, i);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i2);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        b(parcel, a);
    }

    public static void n(Parcel parcel, int i, List list) {
        if (list == null) {
            return;
        }
        int a = a(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Parcelable parcelable = (Parcelable) list.get(i2);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        b(parcel, a);
    }
}
