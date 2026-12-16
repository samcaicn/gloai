package org.chromium.base.library_loader;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class Linker$LibInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Object();
    public String a;
    public long mLoadAddress;
    public long mLoadSize;
    public int mRelroFd;
    public long mRelroSize;
    public long mRelroStart;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeString(this.a);
        parcel.writeLong(this.mLoadAddress);
        parcel.writeLong(this.mLoadSize);
        parcel.writeLong(this.mRelroStart);
        parcel.writeLong(this.mRelroSize);
        if (this.mRelroFd >= 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        parcel.writeInt(i2);
        int i3 = this.mRelroFd;
        if (i3 >= 0) {
            try {
                ParcelFileDescriptor fromFd = ParcelFileDescriptor.fromFd(i3);
                fromFd.writeToParcel(parcel, 0);
                fromFd.close();
            } catch (IOException e) {
                Log.e("cr_Linker", "Can't write LibInfo file descriptor to parcel", e);
            }
        }
    }
}
