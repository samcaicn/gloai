package android.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface MediaDrmThrowable {
    default int getVendorError() {
        return 0;
    }

    default int getOemError() {
        return 0;
    }

    default int getErrorContext() {
        return 0;
    }
}
