package android.adservices.exceptions;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public class UnsupportedPayloadSizeException extends IllegalStateException {
    private final int mPayloadSizeKb;

    public UnsupportedPayloadSizeException(int payloadSizeKb, String message) {
        super(message);
        this.mPayloadSizeKb = payloadSizeKb;
    }

    public int getPayloadSizeKb() {
        return this.mPayloadSizeKb;
    }
}
