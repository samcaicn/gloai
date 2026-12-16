package android.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public final class ResourceBusyException extends MediaDrmException {
    public ResourceBusyException(String detailMessage) {
        super(detailMessage);
    }

    public ResourceBusyException(String message, int vendorError, int oemError, int context) {
        super(message, vendorError, oemError, context);
    }
}
