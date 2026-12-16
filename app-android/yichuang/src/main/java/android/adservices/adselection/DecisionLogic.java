package android.adservices.adselection;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class DecisionLogic implements Parcelable {
    public static final Parcelable.Creator<DecisionLogic> CREATOR = new Parcelable.Creator<DecisionLogic>() { // from class: android.adservices.adselection.DecisionLogic.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DecisionLogic createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new DecisionLogic(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DecisionLogic[] newArray(int size) {
            return new DecisionLogic[size];
        }
    };
    private String mDecisionLogic;

    public DecisionLogic(String buyerDecisionLogic) {
        Objects.requireNonNull(buyerDecisionLogic);
        this.mDecisionLogic = buyerDecisionLogic;
    }

    private DecisionLogic(Parcel in) {
        this(in.readString());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        dest.writeString(this.mDecisionLogic);
    }

    public String toString() {
        return this.mDecisionLogic;
    }

    public int hashCode() {
        return Objects.hash(this.mDecisionLogic);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DecisionLogic)) {
            return false;
        }
        DecisionLogic decisionLogic = (DecisionLogic) o;
        return this.mDecisionLogic.equals(decisionLogic.getLogic());
    }

    public String getLogic() {
        return this.mDecisionLogic;
    }
}
