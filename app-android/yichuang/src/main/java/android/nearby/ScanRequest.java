package android.nearby;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class ScanRequest implements Parcelable {
    public static final Parcelable.Creator<ScanRequest> CREATOR = new Parcelable.Creator<ScanRequest>() { // from class: android.nearby.ScanRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanRequest createFromParcel(Parcel in) {
            Builder builder = new Builder().setScanType(in.readInt()).setScanMode(in.readInt()).setBleEnabled(in.readBoolean()).setOffloadOnly(in.readBoolean()).setWorkSource((WorkSource) in.readTypedObject(WorkSource.CREATOR));
            int size = in.readInt();
            for (int i = 0; i < size; i++) {
                builder.addScanFilter(ScanFilter.createFromParcel(in));
            }
            return builder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanRequest[] newArray(int size) {
            return new ScanRequest[size];
        }
    };
    public static final int SCAN_MODE_BALANCED = 1;
    public static final int SCAN_MODE_CHRE_ONLY = 3;
    public static final int SCAN_MODE_LOW_LATENCY = 2;
    public static final int SCAN_MODE_LOW_POWER = 0;
    public static final int SCAN_MODE_NO_POWER = -1;
    public static final int SCAN_TYPE_FAST_PAIR = 1;
    public static final int SCAN_TYPE_NEARBY_PRESENCE = 2;
    private final boolean mBleEnabled;
    private final boolean mOffloadOnly;
    private final List<ScanFilter> mScanFilters;
    private final int mScanMode;
    private final int mScanType;
    private final WorkSource mWorkSource;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface ScanMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface ScanType {
    }

    private ScanRequest(int scanType, int scanMode, boolean bleEnabled, boolean offloadOnly, WorkSource workSource, List<ScanFilter> scanFilters) {
        this.mScanType = scanType;
        this.mScanMode = scanMode;
        this.mBleEnabled = bleEnabled;
        this.mOffloadOnly = offloadOnly;
        this.mWorkSource = workSource;
        this.mScanFilters = scanFilters;
    }

    public static String scanModeToString(int scanMode) {
        switch (scanMode) {
            case -1:
                return "SCAN_MODE_NO_POWER";
            case 0:
                return "SCAN_MODE_LOW_POWER";
            case 1:
                return "SCAN_MODE_BALANCED";
            case 2:
                return "SCAN_MODE_LOW_LATENCY";
            default:
                return "SCAN_MODE_INVALID";
        }
    }

    public static boolean isValidScanType(int scanType) {
        return scanType == 1 || scanType == 2;
    }

    public static boolean isValidScanMode(int scanMode) {
        return scanMode == 2 || scanMode == 1 || scanMode == 0 || scanMode == -1;
    }

    public int getScanType() {
        return this.mScanType;
    }

    public int getScanMode() {
        return this.mScanMode;
    }

    public boolean isBleEnabled() {
        return this.mBleEnabled;
    }

    public boolean isOffloadOnly() {
        return this.mOffloadOnly;
    }

    public List<ScanFilter> getScanFilters() {
        return this.mScanFilters;
    }

    @SystemApi
    public WorkSource getWorkSource() {
        return this.mWorkSource;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request[").append("scanType=").append(this.mScanType);
        stringBuilder.append(", scanMode=").append(scanModeToString(this.mScanMode));
        if (Build.VERSION.SDK_INT >= 34) {
            stringBuilder.append(", bleEnabled=").append(this.mBleEnabled);
            stringBuilder.append(", offloadOnly=").append(this.mOffloadOnly);
        } else {
            stringBuilder.append(", enableBle=").append(this.mBleEnabled);
        }
        stringBuilder.append(", workSource=").append(this.mWorkSource);
        stringBuilder.append(", scanFilters=").append(this.mScanFilters);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mScanType);
        dest.writeInt(this.mScanMode);
        dest.writeBoolean(this.mBleEnabled);
        dest.writeBoolean(this.mOffloadOnly);
        dest.writeTypedObject(this.mWorkSource, 0);
        int size = this.mScanFilters.size();
        dest.writeInt(size);
        for (int i = 0; i < size; i++) {
            this.mScanFilters.get(i).writeToParcel(dest, flags);
        }
    }

    public boolean equals(Object other) {
        if (!(other instanceof ScanRequest)) {
            return false;
        }
        ScanRequest otherRequest = (ScanRequest) other;
        return this.mScanType == otherRequest.mScanType && this.mScanMode == otherRequest.mScanMode && this.mBleEnabled == otherRequest.mBleEnabled && this.mOffloadOnly == otherRequest.mOffloadOnly && Objects.equals(this.mWorkSource, otherRequest.mWorkSource);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mScanType), Integer.valueOf(this.mScanMode), Boolean.valueOf(this.mBleEnabled), Boolean.valueOf(this.mOffloadOnly), this.mWorkSource);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static final class Builder {
        private static final int INVALID_SCAN_TYPE = -1;
        private int mScanMode;
        private int mScanType = -1;
        private boolean mBleEnabled = true;
        private boolean mOffloadOnly = false;
        private WorkSource mWorkSource = new WorkSource();
        private List<ScanFilter> mScanFilters = new ArrayList();

        public Builder setScanType(int scanType) {
            this.mScanType = scanType;
            return this;
        }

        public Builder setScanMode(int scanMode) {
            this.mScanMode = scanMode;
            return this;
        }

        public Builder setBleEnabled(boolean bleEnabled) {
            this.mBleEnabled = bleEnabled;
            return this;
        }

        public Builder setOffloadOnly(boolean offloadOnly) {
            this.mOffloadOnly = offloadOnly;
            return this;
        }

        @SystemApi
        public Builder setWorkSource(WorkSource workSource) {
            if (workSource == null) {
                this.mWorkSource = new WorkSource();
            } else {
                this.mWorkSource = workSource;
            }
            return this;
        }

        public Builder addScanFilter(ScanFilter scanFilter) {
            Objects.requireNonNull(scanFilter);
            this.mScanFilters.add(scanFilter);
            return this;
        }

        public ScanRequest build() {
            Preconditions.checkState(ScanRequest.isValidScanType(this.mScanType), "invalid scan type : " + this.mScanType + ", scan type must be one of ScanRequest#SCAN_TYPE_");
            Preconditions.checkState(ScanRequest.isValidScanMode(this.mScanMode), "invalid scan mode : " + this.mScanMode + ", scan mode must be one of ScanMode#SCAN_MODE_");
            return new ScanRequest(this.mScanType, this.mScanMode, this.mBleEnabled, this.mOffloadOnly, this.mWorkSource, this.mScanFilters);
        }
    }
}
