package android.adservices.adselection;

import android.adservices.common.AdData;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdWithBid implements Parcelable {
    public static final Parcelable.Creator<AdWithBid> CREATOR = new Parcelable.Creator<AdWithBid>() { // from class: android.adservices.adselection.AdWithBid.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdWithBid createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdWithBid(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdWithBid[] newArray(int size) {
            return new AdWithBid[size];
        }
    };
    private final AdData mAdData;
    private final double mBid;

    public AdWithBid(AdData adData, double bid) {
        Objects.requireNonNull(adData);
        this.mAdData = adData;
        this.mBid = bid;
    }

    private AdWithBid(Parcel in) {
        Objects.requireNonNull(in);
        this.mAdData = AdData.CREATOR.createFromParcel(in);
        this.mBid = in.readDouble();
    }

    public AdData getAdData() {
        return this.mAdData;
    }

    public double getBid() {
        return this.mBid;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        this.mAdData.writeToParcel(dest, flags);
        dest.writeDouble(this.mBid);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdWithBid)) {
            return false;
        }
        AdWithBid adWithBid = (AdWithBid) o;
        return Double.compare(adWithBid.mBid, this.mBid) == 0 && Objects.equals(this.mAdData, adWithBid.mAdData);
    }

    public int hashCode() {
        return Objects.hash(this.mAdData, Double.valueOf(this.mBid));
    }
}
