package android.adservices.common;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdServicesCommonStates implements Parcelable {
    public static final Parcelable.Creator<AdServicesCommonStates> CREATOR = new Parcelable.Creator<AdServicesCommonStates>() { // from class: android.adservices.common.AdServicesCommonStates.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesCommonStates createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdServicesCommonStates(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesCommonStates[] newArray(int size) {
            return new AdServicesCommonStates[size];
        }
    };
    private final int mMeasurementState;
    private final int mPaState;

    private AdServicesCommonStates(int measurementState, int paState) {
        this.mMeasurementState = measurementState;
        this.mPaState = paState;
    }

    private AdServicesCommonStates(Parcel in) {
        this.mMeasurementState = in.readInt();
        this.mPaState = in.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mMeasurementState);
        out.writeInt(this.mPaState);
    }

    public int getMeasurementState() {
        return this.mMeasurementState;
    }

    public int getPaState() {
        return this.mPaState;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof AdServicesCommonStates)) {
            return false;
        }
        AdServicesCommonStates adservicesCommonStates = (AdServicesCommonStates) object;
        return getMeasurementState() == adservicesCommonStates.getMeasurementState() && getPaState() == adservicesCommonStates.getPaState();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(getMeasurementState()), Integer.valueOf(getPaState()));
    }

    public String toString() {
        return "AdservicesCommonStates{mMeasurementState=" + this.mMeasurementState + ", mPaState=" + this.mPaState + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private int mMeasurementState;
        private int mPaState;

        public Builder setMeasurementState(int measurementState) {
            this.mMeasurementState = measurementState;
            return this;
        }

        public Builder setPaState(int paState) {
            this.mPaState = paState;
            return this;
        }

        public AdServicesCommonStates build() {
            return new AdServicesCommonStates(this.mMeasurementState, this.mPaState);
        }
    }
}
