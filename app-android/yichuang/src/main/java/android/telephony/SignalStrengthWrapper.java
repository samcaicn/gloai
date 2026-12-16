package android.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SignalStrengthWrapper {
    public static SignalStrength makeSignalStrength() {
        return new SignalStrength();
    }

    public static int getDbm(SignalStrength signal) {
        return signal.getDbm();
    }

    public static int getLteRsrp(SignalStrength signal) {
        return signal.getLteRsrp();
    }

    public static int getLteRssnr(SignalStrength signal) {
        return signal.getLteRssnr();
    }

    public static int getLteRsrq(SignalStrength signal) {
        return signal.getLteRsrq();
    }

    public static int getWcdmaRscp(SignalStrength signal) {
        return signal.getWcdmaRscp();
    }

    public static int getGsmDbm(SignalStrength signal) {
        return signal.getGsmDbm();
    }
}
