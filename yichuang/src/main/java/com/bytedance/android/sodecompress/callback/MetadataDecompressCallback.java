package com.bytedance.android.sodecompress.callback;

import com.bytedance.android.sodecompress.error.MetadataError;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface MetadataDecompressCallback {
    void onMetadataDecompressComplete(String str);

    void onMetadataDecompressError(MetadataError metadataError);
}
