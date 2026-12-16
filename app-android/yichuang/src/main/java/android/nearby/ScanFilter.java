package android.nearby;

import android.annotation.SystemApi;
import android.os.Parcel;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public abstract class ScanFilter {
    private final int mMaxPathLoss;
    private final int mType;

    public static ScanFilter createFromParcel(Parcel in) {
        int type = in.readInt();
        switch (type) {
            case 2:
                return PresenceScanFilter.createFromParcelBody(in);
            default:
                throw new IllegalStateException("Unexpected scan type (value " + type + ") in parcel.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScanFilter(int type, int maxPathLoss) {
        this.mType = type;
        this.mMaxPathLoss = maxPathLoss;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScanFilter(int type, Parcel in) {
        this.mType = type;
        this.mMaxPathLoss = in.readInt();
    }

    public int getType() {
        return this.mType;
    }

    public int getMaxPathLoss() {
        return this.mMaxPathLoss;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mType);
        dest.writeInt(this.mMaxPathLoss);
    }
}
