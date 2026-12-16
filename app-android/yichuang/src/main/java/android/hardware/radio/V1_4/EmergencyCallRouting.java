package android.hardware.radio.V1_4;

import android.hardware.gnss.GnssSignalType;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public final class EmergencyCallRouting {
    public static final int EMERGENCY = 1;
    public static final int NORMAL = 2;
    public static final int UNKNOWN = 0;

    public static final String toString(int o) {
        if (o == 0) {
            return GnssSignalType.CODE_TYPE_UNKNOWN;
        }
        if (o == 1) {
            return "EMERGENCY";
        }
        if (o == 2) {
            return "NORMAL";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add(GnssSignalType.CODE_TYPE_UNKNOWN);
        if ((o & 1) == 1) {
            list.add("EMERGENCY");
            flipped = 0 | 1;
        }
        if ((o & 2) == 2) {
            list.add("NORMAL");
            flipped |= 2;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
