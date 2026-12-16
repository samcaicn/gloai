package android.graphics.fonts;

import android.annotation.SystemApi;
import android.os.ParcelFileDescriptor;
import java.util.Objects;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public final class FontFileUpdateRequest {
    private final ParcelFileDescriptor mParcelFileDescriptor;
    private final byte[] mSignature;

    public FontFileUpdateRequest(ParcelFileDescriptor parcelFileDescriptor, byte[] signature) {
        Objects.requireNonNull(parcelFileDescriptor);
        Objects.requireNonNull(signature);
        this.mParcelFileDescriptor = parcelFileDescriptor;
        this.mSignature = signature;
    }

    public ParcelFileDescriptor getParcelFileDescriptor() {
        return this.mParcelFileDescriptor;
    }

    public byte[] getSignature() {
        return this.mSignature;
    }
}
