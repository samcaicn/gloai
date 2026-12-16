package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AdSelectionSignals implements Parcelable {
    private final String mSignals;
    public static final AdSelectionSignals EMPTY = fromString("{}");
    public static final Parcelable.Creator<AdSelectionSignals> CREATOR = new Parcelable.Creator<AdSelectionSignals>() { // from class: android.adservices.common.AdSelectionSignals.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionSignals createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AdSelectionSignals(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdSelectionSignals[] newArray(int size) {
            return new AdSelectionSignals[size];
        }
    };

    private AdSelectionSignals(Parcel in) {
        this(in.readString());
    }

    private AdSelectionSignals(String adSelectionSignals) {
        this(adSelectionSignals, true);
    }

    private AdSelectionSignals(String adSelectionSignals, boolean validate) {
        Objects.requireNonNull(adSelectionSignals);
        if (validate) {
            validate(adSelectionSignals);
        }
        this.mSignals = adSelectionSignals;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mSignals);
    }

    public boolean equals(Object o) {
        return (o instanceof AdSelectionSignals) && this.mSignals.equals(((AdSelectionSignals) o).toString());
    }

    public int hashCode() {
        return this.mSignals.hashCode();
    }

    public String toString() {
        return this.mSignals;
    }

    public static AdSelectionSignals fromString(String source) {
        return new AdSelectionSignals(source, true);
    }

    public static AdSelectionSignals fromString(String source, boolean validate) {
        return new AdSelectionSignals(source, validate);
    }

    public int getSizeInBytes() {
        return this.mSignals.getBytes(StandardCharsets.UTF_8).length;
    }

    public boolean containsAdCost() {
        try {
            JSONObject json = new JSONObject(this.mSignals);
            return json.get("adCost") != null;
        } catch (JSONException e) {
            return false;
        }
    }

    public boolean containsDataVersion() {
        try {
            JSONObject json = new JSONObject(this.mSignals);
            return json.get("dataVersion") != null;
        } catch (JSONException e) {
            return false;
        }
    }

    private void validate(String inputString) {
    }
}
