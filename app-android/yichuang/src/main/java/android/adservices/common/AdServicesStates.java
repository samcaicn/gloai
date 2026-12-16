package android.adservices.common;

import android.annotation.SystemApi;
import android.os.Parcel;
import android.os.Parcelable;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdServicesStates implements Parcelable {
    public static final Parcelable.Creator<AdServicesStates> CREATOR = new Parcelable.Creator<AdServicesStates>() { // from class: android.adservices.common.AdServicesStates.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesStates createFromParcel(Parcel in) {
            return new AdServicesStates(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdServicesStates[] newArray(int size) {
            return new AdServicesStates[size];
        }
    };
    private boolean mIsAdIdEnabled;
    private boolean mIsAdultAccount;
    private boolean mIsPrivacySandboxUiEnabled;
    private boolean mIsPrivacySandboxUiRequest;
    private boolean mIsU18Account;

    private AdServicesStates(boolean isPrivacySandboxUiEnabled, boolean isPrivacySandboxUiRequest, boolean isU18Account, boolean isAdultAccount, boolean isAdIdEnabled) {
        this.mIsPrivacySandboxUiEnabled = isPrivacySandboxUiEnabled;
        this.mIsPrivacySandboxUiRequest = isPrivacySandboxUiRequest;
        this.mIsU18Account = isU18Account;
        this.mIsAdultAccount = isAdultAccount;
        this.mIsAdIdEnabled = isAdIdEnabled;
    }

    private AdServicesStates(Parcel in) {
        this.mIsPrivacySandboxUiEnabled = in.readBoolean();
        this.mIsPrivacySandboxUiRequest = in.readBoolean();
        this.mIsU18Account = in.readBoolean();
        this.mIsAdultAccount = in.readBoolean();
        this.mIsAdIdEnabled = in.readBoolean();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeBoolean(this.mIsPrivacySandboxUiEnabled);
        out.writeBoolean(this.mIsPrivacySandboxUiRequest);
        out.writeBoolean(this.mIsU18Account);
        out.writeBoolean(this.mIsAdultAccount);
        out.writeBoolean(this.mIsAdIdEnabled);
    }

    public boolean isPrivacySandboxUiEnabled() {
        return this.mIsPrivacySandboxUiEnabled;
    }

    public boolean isPrivacySandboxUiRequest() {
        return this.mIsPrivacySandboxUiRequest;
    }

    public boolean isAdIdEnabled() {
        return this.mIsAdIdEnabled;
    }

    public boolean isU18Account() {
        return this.mIsU18Account;
    }

    public boolean isAdultAccount() {
        return this.mIsAdultAccount;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private boolean mIsAdIdEnabled;
        private boolean mIsAdultAccount;
        private boolean mIsPrivacySandboxUiEnabled;
        private boolean mIsPrivacySandboxUiRequest;
        private boolean mIsU18Account;

        public Builder setPrivacySandboxUiEnabled(boolean isPrivacySandboxUiEnabled) {
            this.mIsPrivacySandboxUiEnabled = isPrivacySandboxUiEnabled;
            return this;
        }

        public Builder setPrivacySandboxUiRequest(boolean isPrivacySandboxUiRequest) {
            this.mIsPrivacySandboxUiRequest = isPrivacySandboxUiRequest;
            return this;
        }

        public Builder setU18Account(boolean isU18Account) {
            this.mIsU18Account = isU18Account;
            return this;
        }

        public Builder setAdultAccount(boolean isAdultAccount) {
            this.mIsAdultAccount = isAdultAccount;
            return this;
        }

        public Builder setAdIdEnabled(boolean isAdIdEnabled) {
            this.mIsAdIdEnabled = isAdIdEnabled;
            return this;
        }

        public AdServicesStates build() {
            return new AdServicesStates(this.mIsPrivacySandboxUiEnabled, this.mIsPrivacySandboxUiRequest, this.mIsU18Account, this.mIsAdultAccount, this.mIsAdIdEnabled);
        }
    }
}
