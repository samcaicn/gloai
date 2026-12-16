package android.adservices.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.adservices.AdServicesParcelableUtil;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public final class AppInstallFilters implements Parcelable {
    public static final Parcelable.Creator<AppInstallFilters> CREATOR = new Parcelable.Creator<AppInstallFilters>() { // from class: android.adservices.common.AppInstallFilters.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppInstallFilters createFromParcel(Parcel in) {
            Objects.requireNonNull(in);
            return new AppInstallFilters(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AppInstallFilters[] newArray(int size) {
            return new AppInstallFilters[size];
        }
    };
    public static final String PACKAGE_NAMES_FIELD_NAME = "package_names";
    private final Set<String> mPackageNames;

    private AppInstallFilters(Builder builder) {
        Objects.requireNonNull(builder);
        this.mPackageNames = builder.mPackageNames;
    }

    private AppInstallFilters(Parcel in) {
        Objects.requireNonNull(in);
        this.mPackageNames = AdServicesParcelableUtil.readStringSetFromParcel(in);
    }

    public Set<String> getPackageNames() {
        return this.mPackageNames;
    }

    public int getSizeInBytes() {
        int totalSize = 0;
        for (String packageName : this.mPackageNames) {
            totalSize += packageName.getBytes(StandardCharsets.UTF_8).length;
        }
        return totalSize;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject toReturn = new JSONObject();
        JSONArray packageNames = new JSONArray();
        for (String packageName : this.mPackageNames) {
            packageNames.put(packageName);
        }
        toReturn.put(PACKAGE_NAMES_FIELD_NAME, packageNames);
        return toReturn;
    }

    public static AppInstallFilters fromJson(JSONObject json) throws JSONException {
        JSONArray serializedPackageNames = json.getJSONArray(PACKAGE_NAMES_FIELD_NAME);
        Set<String> packageNames = new HashSet<>();
        for (int i = 0; i < serializedPackageNames.length(); i++) {
            Object packageName = serializedPackageNames.get(i);
            if (packageName instanceof String) {
                packageNames.add((String) packageName);
            } else {
                throw new JSONException("Found non-string package name when de-serializing AppInstallFilters");
            }
        }
        return new Builder().setPackageNames(packageNames).build();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Objects.requireNonNull(dest);
        AdServicesParcelableUtil.writeStringSetToParcel(dest, this.mPackageNames);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AppInstallFilters)) {
            return false;
        }
        AppInstallFilters that = (AppInstallFilters) o;
        return this.mPackageNames.equals(that.mPackageNames);
    }

    public int hashCode() {
        return Objects.hash(this.mPackageNames);
    }

    public String toString() {
        return "AppInstallFilters{mPackageNames=" + this.mPackageNames + '}';
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static final class Builder {
        private Set<String> mPackageNames = new HashSet();

        public Builder setPackageNames(Set<String> packageNames) {
            Objects.requireNonNull(packageNames);
            this.mPackageNames = packageNames;
            return this;
        }

        public AppInstallFilters build() {
            return new AppInstallFilters(this);
        }
    }
}
