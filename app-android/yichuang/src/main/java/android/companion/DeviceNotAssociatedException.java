package android.companion;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class DeviceNotAssociatedException extends RuntimeException {
    public DeviceNotAssociatedException(String deviceName) {
        super("Device not associated with the current app: " + deviceName);
    }
}
