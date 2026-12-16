package com.motion.core.olive.decoder;

import com.motion.core.olive.decoder.source.ByteArraySourceImpl;
import com.motion.core.olive.decoder.source.FilePathSourceImpl;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface OLiveDecode {
    OLivePhoto decode();

    boolean exportVideo(OutputStream outputStream);

    InputStream getCoverStream();

    InputStream getOriginalStream();

    InputStream getVideoStream();

    boolean isCoverChanged();

    boolean isLivePhoto();

    static OLiveDecode create(String filePath) {
        return new OLiveDecodeImpl(new FilePathSourceImpl(filePath));
    }

    static OLiveDecode create(byte[] fileBytes) {
        return new OLiveDecodeImpl(new ByteArraySourceImpl(fileBytes));
    }
}
