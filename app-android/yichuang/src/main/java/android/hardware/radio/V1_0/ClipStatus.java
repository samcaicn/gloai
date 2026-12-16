package android.hardware.radio.V1_0;

import android.hardware.gnss.GnssSignalType;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public final class ClipStatus {
    public static final int CLIP_PROVISIONED = 0;
    public static final int CLIP_UNPROVISIONED = 1;
    public static final int UNKNOWN = 2;

    public static final String toString(int o) {
        if (o == 0) {
            return "CLIP_PROVISIONED";
        }
        if (o == 1) {
            return "CLIP_UNPROVISIONED";
        }
        if (o == 2) {
            return GnssSignalType.CODE_TYPE_UNKNOWN;
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("CLIP_PROVISIONED");
        if ((o & 1) == 1) {
            list.add("CLIP_UNPROVISIONED");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add(GnssSignalType.CODE_TYPE_UNKNOWN);
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
