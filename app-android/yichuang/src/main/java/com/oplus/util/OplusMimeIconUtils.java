package com.oplus.util;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.internal.util.MimeTypeIconUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusMimeIconUtils {
    private OplusMimeIconUtils() {
    }

    public static ContentResolver.MimeTypeInfo getTypeInfo(String mimeType) {
        return MimeTypeIconUtil.getTypeInfo(mimeType);
    }

    public static Drawable getTypeDrawable(String mimeType, Context context) {
        return getTypeInfo(mimeType).getIcon().loadDrawable(context);
    }

    public static String getMimeTypeFromExtension(String extension) {
        return MimeTypeIconUtil.getContentTypeFor(extension);
    }
}
