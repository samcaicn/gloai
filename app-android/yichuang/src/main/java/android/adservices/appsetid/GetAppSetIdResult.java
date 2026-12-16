package android.adservices.appsetid;

import android.adservices.common.AdServicesResponse;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class GetAppSetIdResult extends AdServicesResponse {
    public static final Parcelable.Creator<GetAppSetIdResult> CREATOR = new Parcelable.Creator<GetAppSetIdResult>() { // from class: android.adservices.appsetid.GetAppSetIdResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAppSetIdResult createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new GetAppSetIdResult(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GetAppSetIdResult[] newArray(int size) {
            return new GetAppSetIdResult[size];
        }
    };
    public static final int SCOPE_APP = 1;
    public static final int SCOPE_DEVELOPER = 2;
    private final String mAppSetId;
    private final int mAppSetIdScope;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public @interface AppSetIdScope {
    }

    private GetAppSetIdResult(int resultCode, String errorMessage, String appSetId, int appSetIdScope) {
        super(resultCode, errorMessage);
        this.mAppSetId = appSetId;
        this.mAppSetIdScope = appSetIdScope;
    }

    private GetAppSetIdResult(Parcel in) {
        super(in);
        Objects.requireNonNull(in);
        this.mAppSetId = in.readString();
        this.mAppSetIdScope = in.readInt();
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.adservices.common.AdServicesResponse, android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mStatusCode);
        out.writeString(this.mErrorMessage);
        out.writeString(this.mAppSetId);
        out.writeInt(this.mAppSetIdScope);
    }

    @Override // android.adservices.common.AdServicesResponse
    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public String getAppSetId() {
        return this.mAppSetId;
    }

    public int getAppSetIdScope() {
        return this.mAppSetIdScope;
    }

    public String toString() {
        return "GetAppSetIdResult{mResultCode=" + this.mStatusCode + ", mErrorMessage='" + this.mErrorMessage + "', mAppSetId=" + this.mAppSetId + ", mAppSetIdScope=" + this.mAppSetIdScope + '}';
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetAppSetIdResult)) {
            return false;
        }
        GetAppSetIdResult that = (GetAppSetIdResult) o;
        return this.mStatusCode == that.mStatusCode && Objects.equals(this.mErrorMessage, that.mErrorMessage) && Objects.equals(this.mAppSetId, that.mAppSetId) && this.mAppSetIdScope == that.mAppSetIdScope;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mStatusCode), this.mErrorMessage, this.mAppSetId, Integer.valueOf(this.mAppSetIdScope));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private String mAppSetId;
        private int mAppSetIdScope;
        private String mErrorMessage;
        private int mStatusCode;

        public Builder setStatusCode(int statusCode) {
            this.mStatusCode = statusCode;
            return this;
        }

        public Builder setErrorMessage(String errorMessage) {
            this.mErrorMessage = errorMessage;
            return this;
        }

        public Builder setAppSetId(String appSetId) {
            this.mAppSetId = appSetId;
            return this;
        }

        public Builder setAppSetIdScope(int scope) {
            this.mAppSetIdScope = scope;
            return this;
        }

        public GetAppSetIdResult build() {
            if (this.mAppSetId == null) {
                throw new IllegalArgumentException("appSetId is null");
            }
            return new GetAppSetIdResult(this.mStatusCode, this.mErrorMessage, this.mAppSetId, this.mAppSetIdScope);
        }
    }
}
