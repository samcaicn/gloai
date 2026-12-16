package org.chromium.components.autofill_public;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.autofill.AutofillId;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class ViewType implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final AutofillId a;
    public final String b;
    public final String c;
    public final String[] d;

    public ViewType(AutofillId autofillId, String str, String str2, String[] strArr) {
        this.a = autofillId;
        this.b = str;
        this.c = str2;
        this.d = strArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeStringArray(this.d);
    }

    public ViewType(Parcel parcel) {
        this.a = (AutofillId) AutofillId.CREATOR.createFromParcel(parcel);
        this.b = parcel.readString();
        this.c = parcel.readString();
        parcel.readStringArray(this.d);
    }
}
