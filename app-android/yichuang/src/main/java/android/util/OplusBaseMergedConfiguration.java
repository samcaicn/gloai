package android.util;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.darkmode.OplusDarkModeData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class OplusBaseMergedConfiguration {
    public Parcelable mOplusDarkModeData;
    public int mOplusForceDarkValue;
    public float mDialogBgMaxL = -1.0f;
    public float mBackgroundMaxL = -1.0f;
    public float mForegroundMinL = -1.0f;

    public void writeParcel(Parcel dest, int flags) {
        OplusDarkModeData oplusDarkModeData = null;
        if (this.mOplusDarkModeData != null && OplusDarkModeData.class.isInstance(this.mOplusDarkModeData)) {
            oplusDarkModeData = this.mOplusDarkModeData;
        }
        dest.writeParcelable(oplusDarkModeData, 0);
    }

    public void readParcel(Parcel source) {
        this.mOplusDarkModeData = source.readParcelable(OplusBaseMergedConfiguration.class.getClassLoader());
    }
}
