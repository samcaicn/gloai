package WV;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import org.chromium.base.library_loader.Linker$LibInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0868cz implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r3v1, types: [org.chromium.base.library_loader.Linker$LibInfo, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? obj = new Object();
        obj.mRelroFd = -1;
        obj.a = parcel.readString();
        obj.mLoadAddress = parcel.readLong();
        obj.mLoadSize = parcel.readLong();
        obj.mRelroStart = parcel.readLong();
        obj.mRelroSize = parcel.readLong();
        if (parcel.readInt() != 0) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(parcel);
            if (parcelFileDescriptor != null) {
                obj.mRelroFd = parcelFileDescriptor.detachFd();
            }
            return obj;
        }
        obj.mRelroFd = -1;
        return obj;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new Linker$LibInfo[i];
    }
}
