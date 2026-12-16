package android.nearby;

import android.annotation.SystemApi;
import android.net.connectivity.com.android.internal.util.Preconditions;
import android.util.ArraySet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public abstract class NearbyDevice {
    private final List<Integer> mMediums;
    private final String mName;
    private final int mRssi;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface Medium {
        public static final int BLE = 1;
        public static final int BLUETOOTH = 2;
    }

    public NearbyDevice(String name, List<Integer> mediums, int rssi) {
        Iterator<Integer> it = mediums.iterator();
        while (it.hasNext()) {
            int medium = it.next().intValue();
            Preconditions.checkState(isValidMedium(medium), "Not supported medium: " + medium + ", scan medium must be one of NearbyDevice#Medium.");
        }
        this.mName = name;
        this.mMediums = mediums;
        this.mRssi = rssi;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String mediumToString(int medium) {
        switch (medium) {
            case 1:
                return "BLE";
            case 2:
                return "Bluetooth Classic";
            default:
                return "Unknown";
        }
    }

    public static boolean isValidMedium(int medium) {
        return medium == 1 || medium == 2;
    }

    public String getName() {
        return this.mName;
    }

    public List<Integer> getMediums() {
        return this.mMediums;
    }

    public int getRssi() {
        return this.mRssi;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NearbyDevice [");
        if (this.mName != null && !this.mName.isEmpty()) {
            stringBuilder.append("name=").append(this.mName).append(", ");
        }
        stringBuilder.append("medium={");
        Iterator<Integer> it = this.mMediums.iterator();
        while (it.hasNext()) {
            int medium = it.next().intValue();
            stringBuilder.append(mediumToString(medium));
        }
        stringBuilder.append("} rssi=").append(this.mRssi);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public boolean equals(Object other) {
        if (!(other instanceof NearbyDevice)) {
            return false;
        }
        NearbyDevice otherDevice = (NearbyDevice) other;
        Set<Integer> mediumSet = new ArraySet<>(this.mMediums);
        Set<Integer> otherMediumSet = new ArraySet<>(otherDevice.mMediums);
        return mediumSet.equals(otherMediumSet) && Objects.equals(this.mName, otherDevice.mName) && this.mRssi == otherDevice.mRssi;
    }

    public int hashCode() {
        return Objects.hash(this.mName, this.mMediums, Integer.valueOf(this.mRssi));
    }
}
