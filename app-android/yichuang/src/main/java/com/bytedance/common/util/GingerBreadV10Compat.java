package com.bytedance.common.util;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.Build;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class GingerBreadV10Compat {
    static final BaseImpl IMPL;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class BaseImpl {
        BaseImpl() {
        }

        public Bitmap createVideoThumbnail(String str, int i, int i2) {
            return ThumbnailUtils.createVideoThumbnail(str, i);
        }

        public Bitmap createVideoThumbnail(String str, int i, int i2, int i3) {
            return ThumbnailUtils.createVideoThumbnail(str, i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class V10Impl extends BaseImpl {
        V10Impl() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[RETURN] */
        @Override // com.bytedance.common.util.GingerBreadV10Compat.BaseImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public android.graphics.Bitmap createVideoThumbnail(java.lang.String r3, int r4, int r5) {
            /*
                r2 = this;
                android.media.MediaMetadataRetriever r4 = new android.media.MediaMetadataRetriever
                r4.<init>()
                r5 = 0
                r4.setDataSource(r3)     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L1a
                r0 = -1
                android.graphics.Bitmap r3 = r4.getFrameAtTime(r0)     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L1a
                r4.release()     // Catch: java.lang.RuntimeException -> L13
                goto L1e
            L13:
                goto L1e
            L15:
                r3 = move-exception
                r4.release()     // Catch: java.lang.RuntimeException -> L19
            L19:
                throw r3
            L1a:
                r4.release()     // Catch: java.lang.RuntimeException -> L1d
            L1d:
                r3 = r5
            L1e:
                if (r3 != 0) goto L21
                return r5
            L21:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.util.GingerBreadV10Compat.V10Impl.createVideoThumbnail(java.lang.String, int, int):android.graphics.Bitmap");
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
        @Override // com.bytedance.common.util.GingerBreadV10Compat.BaseImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public android.graphics.Bitmap createVideoThumbnail(java.lang.String r4, int r5, int r6, int r7) {
            /*
                r3 = this;
                android.media.MediaMetadataRetriever r5 = new android.media.MediaMetadataRetriever
                r5.<init>()
                r0 = 0
                r5.setDataSource(r4)     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L1a
                r1 = -1
                android.graphics.Bitmap r4 = r5.getFrameAtTime(r1)     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L1a
                r5.release()     // Catch: java.lang.RuntimeException -> L13
                goto L1e
            L13:
                goto L1e
            L15:
                r4 = move-exception
                r5.release()     // Catch: java.lang.RuntimeException -> L19
            L19:
                throw r4
            L1a:
                r5.release()     // Catch: java.lang.RuntimeException -> L1d
            L1d:
                r4 = r0
            L1e:
                if (r4 != 0) goto L21
                return r0
            L21:
                r5 = 1
                android.graphics.Bitmap r4 = android.graphics.Bitmap.createScaledBitmap(r4, r6, r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.util.GingerBreadV10Compat.V10Impl.createVideoThumbnail(java.lang.String, int, int, int):android.graphics.Bitmap");
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 10) {
            IMPL = new V10Impl();
        } else {
            IMPL = new BaseImpl();
        }
    }

    public static Bitmap createVideoThumbnail(String str, int i, int i2) {
        return IMPL.createVideoThumbnail(str, i, i2);
    }

    public static Bitmap createVideoThumbnail(String str, int i, int i2, int i3) {
        return IMPL.createVideoThumbnail(str, i, i2, i3);
    }
}
