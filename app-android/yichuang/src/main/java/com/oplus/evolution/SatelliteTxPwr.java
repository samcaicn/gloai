package com.oplus.evolution;

import android.os.Parcel;
import android.os.Parcelable;
import android.telephony.Rlog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class SatelliteTxPwr implements Parcelable {
    public static final Parcelable.Creator<SatelliteTxPwr> CREATOR = new Parcelable.Creator() { // from class: com.oplus.evolution.SatelliteTxPwr.1
        @Override // android.os.Parcelable.Creator
        public SatelliteTxPwr createFromParcel(Parcel in) {
            return new SatelliteTxPwr(in);
        }

        @Override // android.os.Parcelable.Creator
        public SatelliteTxPwr[] newArray(int size) {
            return new SatelliteTxPwr[size];
        }
    };
    private static final int FBRX_ERROR_CODE0 = 0;
    private static final int FBRX_ERROR_CODE1 = 1;
    private static final int FBRX_ERROR_CODE2 = 2;
    private static final int FBRX_ERROR_CODE3 = 3;
    private static final int FBRX_ERROR_CODE4 = 4;
    private static final int FBRX_ERROR_CODE5 = 5;
    private static final int FBRX_ERROR_CODE_THRESHOLD0 = 150;
    private static final int FBRX_ERROR_CODE_THRESHOLD1 = 300;
    private static final int FBRX_ERROR_CODE_THRESHOLD2 = 450;
    private static final int FBRX_ERROR_CODE_THRESHOLD3 = 600;
    private static final int FBRX_ERROR_CODE_THRESHOLD4 = 1200;
    public static final int INVALID = Integer.MAX_VALUE;
    private static final String LOG_TAG = "SatelliteTxPwr";
    private static final int RFIC_TEMP_CODE0 = 0;
    private static final int RFIC_TEMP_CODE1 = 1;
    private static final int RFIC_TEMP_CODE2 = 2;
    private static final int RFIC_TEMP_CODE3 = 3;
    private static final int RFIC_TEMP_CODE4 = 4;
    private static final int RFIC_TEMP_CODE5 = 5;
    private static final int RFIC_TEMP_CODE6 = 6;
    private static final int RFIC_TEMP_CODE7 = 7;
    private static final int RFIC_TEMP_CODE8 = 8;
    private static final int RFIC_TEMP_CODE_THRESHOLD0 = 5;
    private static final int RFIC_TEMP_CODE_THRESHOLD1 = 10;
    private static final int RFIC_TEMP_CODE_THRESHOLD2 = 15;
    private static final int RFIC_TEMP_CODE_THRESHOLD3 = 20;
    private static final int RFIC_TEMP_CODE_THRESHOLD4 = 30;
    private static final int RFIC_TEMP_CODE_THRESHOLD5 = 40;
    private static final int RFIC_TEMP_CODE_THRESHOLD6 = 50;
    private static final int RFIC_TEMP_CODE_THRESHOLD7 = 60;
    private static final int TARGET_PWR_CODE0 = 0;
    private static final int TARGET_PWR_CODE1 = 1;
    private static final int TARGET_PWR_CODE2 = 2;
    private static final int TARGET_PWR_CODE3 = 3;
    private static final int TARGET_PWR_CODE4 = 4;
    private static final int TARGET_PWR_CODE_THRESHOLD0 = 3500;
    private static final int TARGET_PWR_CODE_THRESHOLD1 = 3000;
    private static final int TARGET_PWR_CODE_THRESHOLD2 = 2500;
    private static final int TARGET_PWR_CODE_THRESHOLD3 = 2000;
    private final int mAntenaId;
    private final int mRealPower;
    private final int mTargetPower;

    public SatelliteTxPwr() {
        this.mTargetPower = Integer.MAX_VALUE;
        this.mRealPower = Integer.MAX_VALUE;
        this.mAntenaId = Integer.MAX_VALUE;
    }

    public SatelliteTxPwr(int targetPower, int realPower, int antenaId) {
        this.mTargetPower = targetPower;
        this.mRealPower = realPower;
        this.mAntenaId = antenaId;
    }

    public SatelliteTxPwr(Parcel in) {
        this.mTargetPower = in.readInt();
        this.mRealPower = in.readInt();
        this.mAntenaId = in.readInt();
    }

    public SatelliteTxPwr(SatelliteTxPwr t) {
        this.mTargetPower = t.getTargetPwr();
        this.mRealPower = t.getRealPwr();
        this.mAntenaId = t.getAntenaId();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mTargetPower);
        out.writeInt(this.mRealPower);
        out.writeInt(this.mAntenaId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getTargetPwr() {
        return this.mTargetPower;
    }

    public int getRealPwr() {
        return this.mRealPower;
    }

    public int getAntenaId() {
        return this.mAntenaId;
    }

    public int getFbrxError() {
        int ret = this.mTargetPower - this.mRealPower;
        return ret > 0 ? ret : -ret;
    }

    public static int getFbrxError(int tgPwr, int realPwr) {
        int ret = tgPwr - realPwr;
        return ret > 0 ? ret : -ret;
    }

    public static int getFbrxErrorCode(int fbrxError) {
        if (fbrxError < 150) {
            return 0;
        }
        if (fbrxError < 300) {
            return 1;
        }
        if (fbrxError < FBRX_ERROR_CODE_THRESHOLD2) {
            return 2;
        }
        if (fbrxError < 600) {
            return 3;
        }
        if (fbrxError < 1200) {
            return 4;
        }
        return 5;
    }

    public int getFbrxErrorCode() {
        int fbrxError = getFbrxError();
        if (fbrxError < 150) {
            return 0;
        }
        if (fbrxError < 300) {
            return 1;
        }
        if (fbrxError < FBRX_ERROR_CODE_THRESHOLD2) {
            return 2;
        }
        if (fbrxError < 600) {
            return 3;
        }
        if (fbrxError < 1200) {
            return 4;
        }
        return 5;
    }

    public static int getFbrxErrorCode(int tgPwr, int realPwr) {
        int fbrxError = getFbrxError(tgPwr, realPwr);
        return getFbrxErrorCode(fbrxError);
    }

    public int getTgPwrCode() {
        if (this.mTargetPower >= TARGET_PWR_CODE_THRESHOLD0) {
            return 0;
        }
        if (this.mTargetPower >= 3000) {
            return 1;
        }
        if (this.mTargetPower >= TARGET_PWR_CODE_THRESHOLD2) {
            return 2;
        }
        if (this.mTargetPower >= 2000) {
            return 3;
        }
        return 4;
    }

    public static int getTgPwrCode(int tgPwr) {
        if (tgPwr >= TARGET_PWR_CODE_THRESHOLD0) {
            return 0;
        }
        if (tgPwr >= 3000) {
            return 1;
        }
        if (tgPwr >= TARGET_PWR_CODE_THRESHOLD2) {
            return 2;
        }
        if (tgPwr >= 2000) {
            return 3;
        }
        return 4;
    }

    public static int getRficTempCode(int temp) {
        if (temp < 5) {
            return 0;
        }
        if (temp < 10) {
            return 1;
        }
        if (temp < 15) {
            return 2;
        }
        if (temp < 20) {
            return 3;
        }
        if (temp < 30) {
            return 4;
        }
        if (temp < 40) {
            return 5;
        }
        if (temp < 50) {
            return 6;
        }
        if (temp < 60) {
            return 7;
        }
        return 8;
    }

    public String toString() {
        return "SatelliteTxPwr [Target Power=" + this.mTargetPower + ", Real Power=" + this.mRealPower + ", Antena Id=" + this.mAntenaId + "]";
    }

    private static void log(String s) {
        Rlog.d(LOG_TAG, s);
    }
}
