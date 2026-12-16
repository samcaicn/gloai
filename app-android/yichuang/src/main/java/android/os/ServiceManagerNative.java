package android.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class ServiceManagerNative {
    private ServiceManagerNative() {
    }

    public static IServiceManager asInterface(IBinder obj) {
        if (obj == null) {
            return null;
        }
        return new ServiceManagerProxy(obj);
    }
}
