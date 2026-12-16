package com.tencent.liteav.videoproducer.capture;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class CameraCaptureParams extends CaptureSourceInterface.CaptureParams {
    public Boolean a;

    public CameraCaptureParams() {
        this.a = null;
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureParams
    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof CameraCaptureParams)) {
            return false;
        }
        CameraCaptureParams cameraCaptureParams = (CameraCaptureParams) obj;
        return super.equals(cameraCaptureParams) && com.tencent.liteav.base.util.h.a(this.a, cameraCaptureParams.a);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureParams
    @NonNull
    public String toString() {
        return String.format(Locale.ENGLISH, "%s, frontCamera: %b", super.toString(), this.a);
    }

    public CameraCaptureParams(CameraCaptureParams cameraCaptureParams) {
        super(cameraCaptureParams);
        this.a = null;
        this.a = cameraCaptureParams.a;
    }
}
