package com.android.internal.util;

import android.content.ContentResolver;
import android.util.ArrayMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IMimeIconUtilsWrapper {
    default ContentResolver.MimeTypeInfo buildTypeInfo(String mimeType, int iconId, int labelId, int extLabelId) {
        return null;
    }

    default ArrayMap<String, ContentResolver.MimeTypeInfo> getCache() {
        return new ArrayMap<>();
    }
}
