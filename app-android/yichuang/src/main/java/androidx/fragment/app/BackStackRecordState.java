package androidx.fragment.app;

import WV.AbstractComponentCallbacksC1117gp;
import WV.C0612Xp;
import WV.V9;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;
    public final int h;
    public final CharSequence i;
    public final int j;
    public final CharSequence k;
    public final ArrayList l;
    public final ArrayList m;
    public final boolean n;

    public BackStackRecordState(V9 v9) {
        int size = v9.a.size();
        this.a = new int[size * 6];
        if (v9.g) {
            this.b = new ArrayList(size);
            this.c = new int[size];
            this.d = new int[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C0612Xp c0612Xp = (C0612Xp) v9.a.get(i2);
                int i3 = i + 1;
                this.a[i] = c0612Xp.a;
                ArrayList arrayList = this.b;
                AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = c0612Xp.b;
                arrayList.add(abstractComponentCallbacksC1117gp != null ? abstractComponentCallbacksC1117gp.e : null);
                int[] iArr = this.a;
                iArr[i3] = c0612Xp.c ? 1 : 0;
                iArr[i + 2] = c0612Xp.d;
                iArr[i + 3] = c0612Xp.e;
                int i4 = i + 5;
                iArr[i + 4] = c0612Xp.f;
                i += 6;
                iArr[i4] = c0612Xp.g;
                this.c[i2] = c0612Xp.h.ordinal();
                this.d[i2] = c0612Xp.i.ordinal();
            }
            this.e = v9.f;
            this.f = v9.h;
            this.g = v9.s;
            this.h = v9.i;
            this.i = v9.j;
            this.j = v9.k;
            this.k = v9.l;
            this.l = v9.m;
            this.m = v9.n;
            this.n = v9.o;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public BackStackRecordState(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) creator.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
