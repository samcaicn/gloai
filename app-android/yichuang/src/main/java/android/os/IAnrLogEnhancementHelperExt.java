package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IAnrLogEnhancementHelperExt {
    public static final String ATTACHAPPLICATIONLOCKED = "attachApplicationLocked";
    public static final String BINDSERVICE = "bindService";
    public static final String BINDSERVICELOCKED = "bindServiceLocked";
    public static final String BROADCASTINTENTLOCKED = "broadcastIntentLocked";
    public static final String CREATESERVICE = "createService";
    public static final String DELIVERINPUTEVENT = "deliverInputEvent";
    public static final String DYNAMICRECEIVER = "dynamic_receiver";
    public static final String GETCONTENTPROVIDER = "getContentProvider";
    public static final String INPUT_POKEUSERACTIVITY = "input_pokeUserActivity";
    public static final String INSTALLPROVIDER = "installProvider";
    public static final String PUBLISHCONTENTPROVIDERS = "publishContentProviders";
    public static final String STARTSERVICELOCKED = "startServiceLocked";
    public static final String STATICRECEIVER = "static_receiver";

    default long getCallStartTime() {
        return 0L;
    }

    default void printSlowLog(long startTime, String message, int pid, boolean isSystem) {
    }

    default void recordBarrierMessageInfo(MessageQueue mMessageQueue, Message msg) {
    }
}
