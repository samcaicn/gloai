package com.ss.android.socialbase.downloader.constants;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum EnqueueType {
    ENQUEUE_NONE,
    ENQUEUE_HEAD,
    ENQUEUE_TAIL;

    public static EnqueueType valueOf(String str) {
        return (EnqueueType) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnqueueType.class, str), EnqueueType.class, "com.byted.broadcast.lite");
    }
}
