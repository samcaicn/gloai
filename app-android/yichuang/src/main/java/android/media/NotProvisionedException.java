package android.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public final class NotProvisionedException extends MediaDrmException {
    public NotProvisionedException(String detailMessage) {
        super(detailMessage);
    }

    public NotProvisionedException(String message, int vendorError, int oemError, int context) {
        super(message, vendorError, oemError, context);
    }
}
