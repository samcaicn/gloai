package WV;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Bi, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0034Bi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t = AbstractC2112wM.t(parcel);
        int i = 0;
        int i2 = 0;
        String[] strArr = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundle = null;
        while (parcel.dataPosition() < t) {
            int readInt = parcel.readInt();
            int i3 = 65535 & readInt;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 != 1000) {
                                AbstractC2112wM.s(parcel, readInt);
                            } else {
                                i = AbstractC2112wM.p(parcel, readInt);
                            }
                        } else {
                            bundle = AbstractC2112wM.a(parcel, readInt);
                        }
                    } else {
                        i2 = AbstractC2112wM.p(parcel, readInt);
                    }
                } else {
                    cursorWindowArr = (CursorWindow[]) AbstractC2112wM.i(parcel, readInt, CursorWindow.CREATOR);
                }
            } else {
                strArr = AbstractC2112wM.h(parcel, readInt);
            }
        }
        AbstractC2112wM.k(parcel, t);
        DataHolder dataHolder = new DataHolder(i, strArr, cursorWindowArr, i2, bundle);
        dataHolder.c = new Bundle();
        int i4 = 0;
        while (true) {
            String[] strArr2 = dataHolder.b;
            if (i4 >= strArr2.length) {
                break;
            }
            dataHolder.c.putInt(strArr2[i4], i4);
            i4++;
        }
        CursorWindow[] cursorWindowArr2 = dataHolder.d;
        dataHolder.g = new int[cursorWindowArr2.length];
        int i5 = 0;
        for (int i6 = 0; i6 < cursorWindowArr2.length; i6++) {
            dataHolder.g[i6] = i5;
            i5 += cursorWindowArr2[i6].getNumRows() - (i5 - cursorWindowArr2[i6].getStartPosition());
        }
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new DataHolder[i];
    }
}
