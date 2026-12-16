package android.bluetooth.le;

import android.annotation.SystemApi;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class ScanSettings implements Parcelable {
    public static final long AUTO_BATCH_MIN_REPORT_DELAY_MILLIS = 600000;
    public static final int CALLBACK_TYPE_ALL_MATCHES = 1;
    public static final int CALLBACK_TYPE_ALL_MATCHES_AUTO_BATCH = 8;
    public static final int CALLBACK_TYPE_FIRST_MATCH = 2;
    public static final int CALLBACK_TYPE_MATCH_LOST = 4;
    public static final int CALLBACK_TYPE_SENSOR_ROUTING = 16;
    public static final Parcelable.Creator<ScanSettings> CREATOR = new Parcelable.Creator<ScanSettings>() { // from class: android.bluetooth.le.ScanSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanSettings[] newArray(int size) {
            return new ScanSettings[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ScanSettings createFromParcel(Parcel in) {
            return new ScanSettings(in);
        }
    };
    public static final int MATCH_MODE_AGGRESSIVE = 1;
    public static final int MATCH_MODE_STICKY = 2;
    public static final int MATCH_NUM_FEW_ADVERTISEMENT = 2;
    public static final int MATCH_NUM_MAX_ADVERTISEMENT = 3;
    public static final int MATCH_NUM_ONE_ADVERTISEMENT = 1;
    public static final int PHY_LE_ALL_SUPPORTED = 255;

    @SystemApi
    public static final int SCAN_MODE_AMBIENT_DISCOVERY = 3;
    public static final int SCAN_MODE_BALANCED = 1;
    public static final int SCAN_MODE_LOW_LATENCY = 2;
    public static final int SCAN_MODE_LOW_POWER = 0;
    public static final int SCAN_MODE_OPPORTUNISTIC = -1;
    public static final int SCAN_MODE_SCREEN_OFF = 4;
    public static final int SCAN_MODE_SCREEN_OFF_BALANCED = 5;
    public static final int SCAN_MODE_ULTRA_LOW_POWER = 6;

    @SystemApi
    public static final int SCAN_RESULT_TYPE_ABBREVIATED = 1;

    @SystemApi
    public static final int SCAN_RESULT_TYPE_FULL = 0;
    private int mCallbackType;
    private boolean mIsNonUpGradeScan;
    private boolean mIsSenselessScan;
    private boolean mLegacy;
    private int mMatchMode;
    private int mNumOfMatchesPerFilter;
    private int mPhy;
    private long mReportDelayMillis;
    private int mRssiThreshold;
    private int mScanMode;
    private int mScanResultType;

    public int getScanMode() {
        return this.mScanMode;
    }

    public int getCallbackType() {
        return this.mCallbackType;
    }

    public int getScanResultType() {
        return this.mScanResultType;
    }

    public int getMatchMode() {
        return this.mMatchMode;
    }

    public int getNumOfMatches() {
        return this.mNumOfMatchesPerFilter;
    }

    public boolean getLegacy() {
        return this.mLegacy;
    }

    public int getPhy() {
        return this.mPhy;
    }

    public long getReportDelayMillis() {
        return this.mReportDelayMillis;
    }

    public int getRssiThreshold() {
        return this.mRssiThreshold;
    }

    public boolean isSenselessScan() {
        return this.mIsSenselessScan;
    }

    public void setIsSenselessScan(boolean senseless) {
        this.mIsSenselessScan = senseless;
    }

    public boolean isNonUpGradeScan() {
        return this.mIsNonUpGradeScan;
    }

    public void setIsNonUpGradeScan(boolean isNonUpGradeScan) {
        this.mIsNonUpGradeScan = isNonUpGradeScan;
    }

    private ScanSettings(int scanMode, int callbackType, int scanResultType, long reportDelayMillis, int matchMode, int numOfMatchesPerFilter, boolean legacy, int phy, int rssiThreshold, boolean isSenselessScan, boolean isNonUpGradeScan) {
        this.mIsSenselessScan = false;
        this.mIsNonUpGradeScan = false;
        this.mScanMode = scanMode;
        this.mCallbackType = callbackType;
        this.mScanResultType = scanResultType;
        this.mReportDelayMillis = reportDelayMillis;
        this.mNumOfMatchesPerFilter = numOfMatchesPerFilter;
        this.mMatchMode = matchMode;
        this.mLegacy = legacy;
        this.mPhy = phy;
        this.mRssiThreshold = rssiThreshold;
        this.mIsSenselessScan = isSenselessScan;
        this.mIsNonUpGradeScan = isNonUpGradeScan;
    }

    private ScanSettings(Parcel in) {
        this.mIsSenselessScan = false;
        this.mIsNonUpGradeScan = false;
        this.mScanMode = in.readInt();
        this.mCallbackType = in.readInt();
        this.mScanResultType = in.readInt();
        this.mReportDelayMillis = in.readLong();
        this.mMatchMode = in.readInt();
        this.mNumOfMatchesPerFilter = in.readInt();
        this.mLegacy = in.readInt() != 0;
        this.mPhy = in.readInt();
        this.mRssiThreshold = in.readInt();
        this.mIsSenselessScan = in.readInt() == 1;
        this.mIsNonUpGradeScan = in.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mScanMode);
        parcel.writeInt(this.mCallbackType);
        parcel.writeInt(this.mScanResultType);
        parcel.writeLong(this.mReportDelayMillis);
        parcel.writeInt(this.mMatchMode);
        parcel.writeInt(this.mNumOfMatchesPerFilter);
        parcel.writeInt(this.mLegacy ? 1 : 0);
        parcel.writeInt(this.mPhy);
        parcel.writeInt(this.mRssiThreshold);
        parcel.writeInt(this.mIsSenselessScan ? 1 : 0);
        parcel.writeInt(this.mIsNonUpGradeScan ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class Builder {
        private int mScanMode = 0;
        private int mCallbackType = 1;
        private int mScanResultType = 0;
        private long mReportDelayMillis = 0;
        private int mMatchMode = 1;
        private int mNumOfMatchesPerFilter = 3;
        private boolean mLegacy = true;
        private int mPhy = 255;
        private int mRssiThreshold = PackageManager.INSTALL_ACTIVATION_FAILED;
        private boolean mIsSenselessScan = false;
        private boolean mIsNonUpGradeScan = false;

        public Builder setScanMode(int scanMode) {
            switch (scanMode) {
                case -1:
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                    this.mScanMode = scanMode;
                    return this;
                case 6:
                    if (this.mIsSenselessScan) {
                        this.mScanMode = scanMode;
                        return this;
                    }
                    break;
            }
            throw new IllegalArgumentException("invalid scan mode " + scanMode);
        }

        public Builder setCallbackType(int callbackType) {
            if (!isValidCallbackType(callbackType)) {
                throw new IllegalArgumentException("invalid callback type - " + callbackType);
            }
            this.mCallbackType = callbackType;
            return this;
        }

        private boolean isValidCallbackType(int callbackType) {
            return callbackType == 1 || callbackType == 8 || callbackType == 2 || callbackType == 4 || callbackType == 6;
        }

        @SystemApi
        public Builder setScanResultType(int scanResultType) {
            if (scanResultType < 0 || scanResultType > 1) {
                throw new IllegalArgumentException("invalid scanResultType - " + scanResultType);
            }
            this.mScanResultType = scanResultType;
            return this;
        }

        public Builder setReportDelay(long reportDelayMillis) {
            if (reportDelayMillis < 0) {
                throw new IllegalArgumentException("reportDelay must be > 0");
            }
            this.mReportDelayMillis = reportDelayMillis;
            return this;
        }

        public Builder setNumOfMatches(int numOfMatches) {
            if (numOfMatches < 1 || numOfMatches > 3) {
                throw new IllegalArgumentException("invalid numOfMatches " + numOfMatches);
            }
            this.mNumOfMatchesPerFilter = numOfMatches;
            return this;
        }

        public Builder setMatchMode(int matchMode) {
            if (matchMode < 1 || matchMode > 2) {
                throw new IllegalArgumentException("invalid matchMode " + matchMode);
            }
            this.mMatchMode = matchMode;
            return this;
        }

        public Builder setLegacy(boolean legacy) {
            this.mLegacy = legacy;
            return this;
        }

        public Builder setPhy(int phy) {
            this.mPhy = phy;
            return this;
        }

        public Builder setRssiThreshold(int rssiThreshold) {
            this.mRssiThreshold = rssiThreshold;
            return this;
        }

        public Builder setIsSenselessScan(boolean senseless) {
            this.mIsSenselessScan = senseless;
            return this;
        }

        public Builder setIsNonUpGradeScan(boolean nonUpGradeScan) {
            this.mIsNonUpGradeScan = nonUpGradeScan;
            return this;
        }

        public ScanSettings build() {
            if (this.mCallbackType == 8 && this.mReportDelayMillis < ScanSettings.AUTO_BATCH_MIN_REPORT_DELAY_MILLIS) {
                throw new IllegalArgumentException("report delay for auto batch must be >= 600000");
            }
            return new ScanSettings(this.mScanMode, this.mCallbackType, this.mScanResultType, this.mReportDelayMillis, this.mMatchMode, this.mNumOfMatchesPerFilter, this.mLegacy, this.mPhy, this.mRssiThreshold, this.mIsSenselessScan, this.mIsNonUpGradeScan);
        }
    }
}
