package android.adservices.measurement;

import android.adservices.common.AdServicesResponse;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class MeasurementErrorResponse extends AdServicesResponse {
    public static final Parcelable.Creator<MeasurementErrorResponse> CREATOR = new Parcelable.Creator<MeasurementErrorResponse>() { // from class: android.adservices.measurement.MeasurementErrorResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasurementErrorResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new MeasurementErrorResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MeasurementErrorResponse[] newArray(int size) {
            return new MeasurementErrorResponse[size];
        }
    };

    protected MeasurementErrorResponse(Builder builder) {
        super(builder.mStatusCode, builder.mErrorMessage);
    }

    protected MeasurementErrorResponse(Parcel in) {
        super(in);
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeInt(this.mStatusCode);
        dest.writeString(this.mErrorMessage);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mErrorMessage;
        private int mStatusCode = 0;

        public Builder setStatusCode(int statusCode) {
            this.mStatusCode = statusCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public MeasurementErrorResponse build() {
            return new MeasurementErrorResponse(this);
        }
    }
}
