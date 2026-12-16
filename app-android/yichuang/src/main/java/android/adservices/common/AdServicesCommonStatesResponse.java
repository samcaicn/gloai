package android.adservices.common;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdServicesCommonStatesResponse implements Parcelable {
    public static final Parcelable.Creator<AdServicesCommonStatesResponse> CREATOR = new Parcelable.Creator<AdServicesCommonStatesResponse>() { // from class: android.adservices.common.AdServicesCommonStatesResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesCommonStatesResponse createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdServicesCommonStatesResponse(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesCommonStatesResponse[] newArray(int size) {
            return new AdServicesCommonStatesResponse[size];
        }
    };
    private AdServicesCommonStates mAdServicesCommonStates;

    private AdServicesCommonStatesResponse(AdServicesCommonStates adservicesCommonStates) {
        this.mAdServicesCommonStates = adservicesCommonStates;
    }

    private AdServicesCommonStatesResponse(Parcel in) {
        this.mAdServicesCommonStates = (AdServicesCommonStates) in.readParcelable(AdServicesCommonStates.class.getClassLoader());
    }

    public AdServicesCommonStates getAdServicesCommonStates() {
        return this.mAdServicesCommonStates;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeParcelable(this.mAdServicesCommonStates, flags);
    }

    public String toString() {
        return "EnableAdServicesResponse{mAdservicesCommonStates=" + this.mAdServicesCommonStates + "'}";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private AdServicesCommonStates mAdServicesCommonStates;

        public Builder(AdServicesCommonStates adservicesCommonStates) {
            this.mAdServicesCommonStates = adservicesCommonStates;
        }

        public Builder setAdservicesCommonStates(AdServicesCommonStates adservicesCommonStates) {
            this.mAdServicesCommonStates = adservicesCommonStates;
            return this;
        }

        public AdServicesCommonStatesResponse build() {
            return new AdServicesCommonStatesResponse(this.mAdServicesCommonStates);
        }
    }
}
