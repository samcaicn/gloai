package WV;

import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1358kZ implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ParcelUuid parcelUuid;
        Bundle readBundle = parcel.readBundle();
        if (readBundle != null && readBundle.getLong("version", -1L) == 0 && (parcelUuid = (ParcelUuid) readBundle.getParcelable("processguard")) != null && WebContentsImpl.n.compareTo(parcelUuid.getUuid()) == 0) {
            return (WebContents) J.N.OJ(21, readBundle.getLong("webcontents"));
        }
        return null;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new WebContents[i];
    }
}
