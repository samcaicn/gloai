package WV;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.BackStackRecordState;
import androidx.fragment.app.BackStackState;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import androidx.fragment.app.FragmentManagerState;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Mp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0326Mp implements Parcelable.Creator {
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.FragmentManagerState, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ?? obj = new Object();
        obj.e = null;
        obj.f = new ArrayList();
        obj.g = new ArrayList();
        obj.a = parcel.createStringArrayList();
        obj.b = parcel.createStringArrayList();
        obj.c = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
        obj.d = parcel.readInt();
        obj.e = parcel.readString();
        obj.f = parcel.createStringArrayList();
        obj.g = parcel.createTypedArrayList(BackStackState.CREATOR);
        obj.h = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
        return obj;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new FragmentManagerState[i];
    }
}
