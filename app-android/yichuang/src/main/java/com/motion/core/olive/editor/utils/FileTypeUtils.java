package com.motion.core.olive.editor.utils;

import android.content.Context;
import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FileTypeUtils {
    private static final String[] JPEG_SUFFIX = {"jpeg", "jpg", "JPEG"};

    public static boolean isJpegFile(String filePath) {
        for (String suffix : JPEG_SUFFIX) {
            if (filePath.endsWith(suffix)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isJpegFile(Context context, Uri uri) {
        String mimeType = context.getContentResolver().getType(uri);
        if (mimeType != null) {
            return "image/jpeg".endsWith(mimeType);
        }
        return false;
    }
}
