package com.bytedance.android.sodecompress.exception;

import com.bytedance.android.sodecompress.error.MetadataError;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MetadataErrorException extends RuntimeException {
    public MetadataErrorException(MetadataError metadataError) {
        this("Error Code: " + metadataError.code + ", Error Message: " + metadataError.msg, metadataError.t);
    }

    public MetadataErrorException(String str, Throwable th) {
        super(str, th);
    }
}
