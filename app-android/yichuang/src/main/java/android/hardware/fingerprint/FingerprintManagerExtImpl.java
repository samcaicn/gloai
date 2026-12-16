package android.hardware.fingerprint;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FingerprintManagerExtImpl implements IFingerprintManagerExt {
    public static final int FINGERPRINT_ACQUIRED_ALREADY_ENROLLED = 1002;
    public static final int FINGERPRINT_ACQUIRED_ALREADY_ENROLLED_AIDL = 102;
    public static final int FINGERPRINT_ACQUIRED_ENROLL_SLIDE_DIRTY = 1114;
    public static final byte FINGERPRINT_ACQUIRED_ENROLL_SLIDE_DIRTY_AIDL = 114;
    public static final int FINGERPRINT_ACQUIRED_ENROLL_SLIDE_FASTUP_LIFT = 1110;
    public static final byte FINGERPRINT_ACQUIRED_ENROLL_SLIDE_FASTUP_LIFT_AIDL = 110;
    public static final int FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST = 1111;
    public static final byte FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST_AIDL = 111;
    public static final int FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_SLOW = 1112;
    public static final byte FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_SLOW_AIDL = 112;
    public static final int FINGERPRINT_ACQUIRED_ENROLL_SLIDE_PARTIAL = 1115;
    public static final byte FINGERPRINT_ACQUIRED_ENROLL_SLIDE_PARTIAL_AIDL = 115;
    public static final int FINGERPRINT_ACQUIRED_ENROLL_SLIDE_REDUNDANT = 1116;
    public static final byte FINGERPRINT_ACQUIRED_ENROLL_SLIDE_REDUNDANT_AIDL = 116;
    public static final int FINGERPRINT_ACQUIRED_ENROLL_SLIDE_TOUCH_MOVE = 1113;
    public static final byte FINGERPRINT_ACQUIRED_ENROLL_SLIDE_TOUCH_MOVE_AIDL = 113;
    public static final int FINGERPRINT_ACQUIRED_INCOMPAT_FILM_DETECTED_AIDL = 103;
    public static final int FINGERPRINT_ACQUIRED_TOO_SIMILAR = 1001;
    public static final int FINGERPRINT_ACQUIRED_TOO_SIMILAR_AIDL = 101;
    public static final int FINGERPRINT_ACQUIRED_TOUCH_UP = 1301;
    private static final String TAG = "FingerprintManagerExtImpl";
    public Context mContext;
    public String mStrReturn = "already enrolled finger";

    public FingerprintManagerExtImpl(Object base) {
        Slog.d(TAG, "FingerprintManagerExtImpl is inited");
    }

    public String getAcquiredString(int acquireInfo, int vendorCode) {
        switch (acquireInfo) {
            case 101:
                this.mStrReturn = "acquared too similar";
                return this.mStrReturn;
            case 102:
                this.mStrReturn = "already enrolled finger";
                return this.mStrReturn;
            case 103:
                this.mStrReturn = "incompat film detected of aidl";
                return this.mStrReturn;
            case 110:
                this.mStrReturn = "enroll slide fastup lift";
                return this.mStrReturn;
            case 111:
                this.mStrReturn = "enroll slide move fast";
                return this.mStrReturn;
            case 112:
                this.mStrReturn = "enroll slide move slow";
                return this.mStrReturn;
            case 113:
                this.mStrReturn = "enroll slide touch move";
                return this.mStrReturn;
            case 114:
                this.mStrReturn = "enroll slide dirty";
                return this.mStrReturn;
            case 115:
                this.mStrReturn = "enroll slide partial";
                return this.mStrReturn;
            case 116:
                this.mStrReturn = "enroll slide redundant";
                return this.mStrReturn;
            case 1001:
                this.mStrReturn = "acquared too similar";
                return this.mStrReturn;
            case 1002:
                this.mStrReturn = "already enrolled finger";
                return this.mStrReturn;
            case FINGERPRINT_ACQUIRED_ENROLL_SLIDE_FASTUP_LIFT /* 1110 */:
                this.mStrReturn = "enroll slide fastup lift";
                return this.mStrReturn;
            case FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_FAST /* 1111 */:
                this.mStrReturn = "enroll slide move fast";
                return this.mStrReturn;
            case FINGERPRINT_ACQUIRED_ENROLL_SLIDE_MOVE_SLOW /* 1112 */:
                this.mStrReturn = "enroll slide move slow";
                return this.mStrReturn;
            case FINGERPRINT_ACQUIRED_ENROLL_SLIDE_TOUCH_MOVE /* 1113 */:
                this.mStrReturn = "enroll slide touch move";
                return this.mStrReturn;
            case FINGERPRINT_ACQUIRED_ENROLL_SLIDE_DIRTY /* 1114 */:
                this.mStrReturn = "enroll slide dirty";
                return this.mStrReturn;
            case FINGERPRINT_ACQUIRED_ENROLL_SLIDE_PARTIAL /* 1115 */:
                this.mStrReturn = "enroll slide partial";
                return this.mStrReturn;
            case FINGERPRINT_ACQUIRED_ENROLL_SLIDE_REDUNDANT /* 1116 */:
                this.mStrReturn = "enroll slide redundant";
                return this.mStrReturn;
            case 1301:
                this.mStrReturn = "fingerprint touch up";
                return this.mStrReturn;
            default:
                return null;
        }
    }

    public boolean isKeyguard(Context context, String clientPackage) {
        ComponentName keyguardComponent = ComponentName.unflattenFromString(context.getResources().getString(R.string.day));
        String keyguardPackage = keyguardComponent != null ? keyguardComponent.getPackageName() : "com.android.systemui";
        return keyguardPackage != null && keyguardPackage.equals(clientPackage);
    }
}
