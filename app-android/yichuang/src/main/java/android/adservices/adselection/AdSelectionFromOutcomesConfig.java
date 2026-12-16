package android.adservices.adselection;

import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdSelectionFromOutcomesConfig implements Parcelable {
    public static final Parcelable.Creator<AdSelectionFromOutcomesConfig> CREATOR = new Parcelable.Creator<AdSelectionFromOutcomesConfig>() { // from class: android.adservices.adselection.AdSelectionFromOutcomesConfig.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionFromOutcomesConfig createFromParcel(Parcel in) {
            return new AdSelectionFromOutcomesConfig(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionFromOutcomesConfig[] newArray(int size) {
            return new AdSelectionFromOutcomesConfig[size];
        }
    };
    private final List<Long> mAdSelectionIds;
    private final Uri mSelectionLogicUri;
    private final AdSelectionSignals mSelectionSignals;
    private final AdTechIdentifier mSeller;

    private AdSelectionFromOutcomesConfig(AdTechIdentifier seller, List<Long> adSelectionIds, AdSelectionSignals selectionSignals, Uri selectionLogicUri) {
        Objects.requireNonNull(seller);
        Objects.requireNonNull(adSelectionIds);
        Objects.requireNonNull(selectionSignals);
        Objects.requireNonNull(selectionLogicUri);
        this.mSeller = seller;
        this.mAdSelectionIds = adSelectionIds;
        this.mSelectionSignals = selectionSignals;
        this.mSelectionLogicUri = selectionLogicUri;
    }

    private AdSelectionFromOutcomesConfig(Parcel in) {
        ArrayList readArrayList;
        Objects.requireNonNull(in);
        this.mSeller = AdTechIdentifier.CREATOR.createFromParcel(in);
        if (Build.VERSION.SDK_INT < 33) {
            readArrayList = in.readArrayList(Long.class.getClassLoader());
        } else {
            readArrayList = in.readArrayList(Long.class.getClassLoader(), Long.class);
        }
        this.mAdSelectionIds = readArrayList;
        this.mSelectionSignals = AdSelectionSignals.CREATOR.createFromParcel(in);
        this.mSelectionLogicUri = (Uri) Uri.CREATOR.createFromParcel(in);
    }

    public AdTechIdentifier getSeller() {
        return this.mSeller;
    }

    public List<Long> getAdSelectionIds() {
        return this.mAdSelectionIds;
    }

    public AdSelectionSignals getSelectionSignals() {
        return this.mSelectionSignals;
    }

    public Uri getSelectionLogicUri() {
        return this.mSelectionLogicUri;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mSeller.writeToParcel(dest, flags);
        dest.writeList(this.mAdSelectionIds);
        this.mSelectionSignals.writeToParcel(dest, flags);
        this.mSelectionLogicUri.writeToParcel(dest, flags);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdSelectionFromOutcomesConfig)) {
            return false;
        }
        AdSelectionFromOutcomesConfig that = (AdSelectionFromOutcomesConfig) o;
        return Objects.equals(this.mSeller, that.mSeller) && Objects.equals(this.mAdSelectionIds, that.mAdSelectionIds) && Objects.equals(this.mSelectionSignals, that.mSelectionSignals) && Objects.equals(this.mSelectionLogicUri, that.mSelectionLogicUri);
    }

    public int hashCode() {
        return Objects.hash(this.mSeller, this.mAdSelectionIds, this.mSelectionSignals, this.mSelectionLogicUri);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private List<Long> mAdSelectionIds;
        private Uri mSelectionLogicUri;
        private AdSelectionSignals mSelectionSignals;
        private AdTechIdentifier mSeller;

        public Builder setSeller(AdTechIdentifier seller) {
            Objects.requireNonNull(seller);
            this.mSeller = seller;
            return this;
        }

        public Builder setAdSelectionIds(List<Long> adSelectionIds) {
            Objects.requireNonNull(adSelectionIds);
            this.mAdSelectionIds = adSelectionIds;
            return this;
        }

        public Builder setSelectionSignals(AdSelectionSignals selectionSignals) {
            Objects.requireNonNull(selectionSignals);
            this.mSelectionSignals = selectionSignals;
            return this;
        }

        public Builder setSelectionLogicUri(Uri selectionLogicUri) {
            Objects.requireNonNull(selectionLogicUri);
            this.mSelectionLogicUri = selectionLogicUri;
            return this;
        }

        public AdSelectionFromOutcomesConfig build() {
            Objects.requireNonNull(this.mSeller);
            Objects.requireNonNull(this.mAdSelectionIds);
            Objects.requireNonNull(this.mSelectionSignals);
            Objects.requireNonNull(this.mSelectionLogicUri);
            return new AdSelectionFromOutcomesConfig(this.mSeller, this.mAdSelectionIds, this.mSelectionSignals, this.mSelectionLogicUri);
        }
    }
}
