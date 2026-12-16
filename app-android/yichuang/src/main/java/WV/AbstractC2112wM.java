package WV;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2112wM {
    public static Bundle a(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        Bundle readBundle = parcel.readBundle();
        parcel.setDataPosition(dataPosition + r);
        return readBundle;
    }

    public static byte[] b(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        byte[] createByteArray = parcel.createByteArray();
        parcel.setDataPosition(dataPosition + r);
        return createByteArray;
    }

    public static byte[][] c(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        int readInt = parcel.readInt();
        byte[][] bArr = new byte[readInt];
        for (int i2 = 0; i2 < readInt; i2++) {
            bArr[i2] = parcel.createByteArray();
        }
        parcel.setDataPosition(dataPosition + r);
        return bArr;
    }

    public static int[] d(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        int[] createIntArray = parcel.createIntArray();
        parcel.setDataPosition(dataPosition + r);
        return createIntArray;
    }

    public static ArrayList e(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int readInt = parcel.readInt();
        for (int i2 = 0; i2 < readInt; i2++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(dataPosition + r);
        return arrayList;
    }

    public static Parcelable f(Parcel parcel, int i, Parcelable.Creator creator) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(dataPosition + r);
        return parcelable;
    }

    public static String g(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        String readString = parcel.readString();
        parcel.setDataPosition(dataPosition + r);
        return readString;
    }

    public static String[] h(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        String[] createStringArray = parcel.createStringArray();
        parcel.setDataPosition(dataPosition + r);
        return createStringArray;
    }

    public static Object[] i(Parcel parcel, int i, Parcelable.Creator creator) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        Object[] createTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(dataPosition + r);
        return createTypedArray;
    }

    public static ArrayList j(Parcel parcel, int i, Parcelable.Creator creator) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(dataPosition + r);
        return createTypedArrayList;
    }

    public static void k(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
        } else {
            throw new SafeParcelReader$ParseException(AbstractC0657Zi.a(i, "Overread allowed size end="), parcel);
        }
    }

    public static void l(Parcel parcel, int i, int i2) {
        int r = r(parcel, i);
        if (r == i2) {
            return;
        }
        throw new SafeParcelReader$ParseException("Expected size " + i2 + " got " + r + " (0x" + Integer.toHexString(r) + ")", parcel);
    }

    public static boolean m(Parcel parcel, int i) {
        l(parcel, i, 4);
        if (parcel.readInt() != 0) {
            return true;
        }
        return false;
    }

    public static float n(Parcel parcel, int i) {
        l(parcel, i, 4);
        return parcel.readFloat();
    }

    public static IBinder o(Parcel parcel, int i) {
        int r = r(parcel, i);
        int dataPosition = parcel.dataPosition();
        if (r == 0) {
            return null;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(dataPosition + r);
        return readStrongBinder;
    }

    public static int p(Parcel parcel, int i) {
        l(parcel, i, 4);
        return parcel.readInt();
    }

    public static long q(Parcel parcel, int i) {
        l(parcel, i, 8);
        return parcel.readLong();
    }

    public static int r(Parcel parcel, int i) {
        if ((i & (-65536)) != -65536) {
            return (i >> 16) & 65535;
        }
        return parcel.readInt();
    }

    public static void s(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + r(parcel, i));
    }

    public static int t(Parcel parcel) {
        int readInt = parcel.readInt();
        int r = r(parcel, readInt);
        int dataPosition = parcel.dataPosition();
        if ((65535 & readInt) == 20293) {
            int i = r + dataPosition;
            if (i >= dataPosition && i <= parcel.dataSize()) {
                return i;
            }
            throw new SafeParcelReader$ParseException(S2.a(dataPosition, "Size read is invalid start=", i, " end="), parcel);
        }
        throw new SafeParcelReader$ParseException(AbstractC0247Jn.a("Expected object header. Got 0x", Integer.toHexString(readInt)), parcel);
    }
}
