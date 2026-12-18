package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import glide.g_.a.j.k.x.b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface ImageHeaderParser {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);

        private final boolean hasAlpha;

        ImageType(boolean z) {
            this.hasAlpha = z;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }
    }

    @NonNull
    ImageType a(@NonNull ByteBuffer byteBuffer);

    @NonNull
    ImageType b(@NonNull InputStream inputStream);

    int c(@NonNull InputStream inputStream, @NonNull b bVar);
}
