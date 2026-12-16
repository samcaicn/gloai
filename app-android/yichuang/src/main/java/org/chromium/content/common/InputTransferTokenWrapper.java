package org.chromium.content.common;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.window.InputTransferToken;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class InputTransferTokenWrapper implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public final InputTransferToken a;

    public InputTransferTokenWrapper(InputTransferToken inputTransferToken) {
        this.a = inputTransferToken;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        if (Build.VERSION.SDK_INT >= 35) {
            this.a.writeToParcel(parcel, i);
        }
    }
}
