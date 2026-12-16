package android.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ServiceStateWrapper {
    public static final int RIL_RADIO_TECHNOLOGY_1xRTT = 6;
    public static final int RIL_RADIO_TECHNOLOGY_EDGE = 2;
    public static final int RIL_RADIO_TECHNOLOGY_EHRPD = 13;
    public static final int RIL_RADIO_TECHNOLOGY_EVDO_0 = 7;
    public static final int RIL_RADIO_TECHNOLOGY_EVDO_A = 8;
    public static final int RIL_RADIO_TECHNOLOGY_EVDO_B = 12;
    public static final int RIL_RADIO_TECHNOLOGY_GPRS = 1;
    public static final int RIL_RADIO_TECHNOLOGY_GSM = 16;
    public static final int RIL_RADIO_TECHNOLOGY_HSDPA = 9;
    public static final int RIL_RADIO_TECHNOLOGY_HSPA = 11;
    public static final int RIL_RADIO_TECHNOLOGY_HSPAP = 15;
    public static final int RIL_RADIO_TECHNOLOGY_HSUPA = 10;
    public static final int RIL_RADIO_TECHNOLOGY_IS95A = 4;
    public static final int RIL_RADIO_TECHNOLOGY_IS95B = 5;
    public static final int RIL_RADIO_TECHNOLOGY_IWLAN = 18;
    public static final int RIL_RADIO_TECHNOLOGY_LTE = 14;
    public static final int RIL_RADIO_TECHNOLOGY_LTE_CA = 19;
    public static final int RIL_RADIO_TECHNOLOGY_NR = 20;
    public static final int RIL_RADIO_TECHNOLOGY_TD_SCDMA = 17;
    public static final int RIL_RADIO_TECHNOLOGY_UMTS = 3;
    public static final int RIL_RADIO_TECHNOLOGY_UNKNOWN = 0;

    public static int getDataRegState(ServiceState ss) {
        return ss.getDataRegState();
    }

    public static int getDataRoamingType(ServiceState ss) {
        return ss.getDataRoamingType();
    }

    public static NetworkRegistrationInfo getNetworkRegistrationInfo(ServiceState ss, int domain, int transportType) {
        return ss.getNetworkRegistrationInfo(domain, transportType);
    }

    public static int getRilDataRadioTechnology(ServiceState ss) {
        return ss.getRilDataRadioTechnology();
    }

    public static int getRilVoiceRadioTechnology(ServiceState ss) {
        return ss.getRilVoiceRadioTechnology();
    }

    public static int getVoiceNetworkType(ServiceState ss) {
        return ss.getVoiceNetworkType();
    }

    public static int getDataNetworkType(ServiceState ss) {
        return ss.getDataNetworkType();
    }

    public static int getNrState(ServiceState ss) {
        return ss.getNrState();
    }

    public static boolean isUsingCarrierAggregation(ServiceState ss) {
        return ss.isUsingCarrierAggregation();
    }
}
