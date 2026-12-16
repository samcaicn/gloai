package com.bytedance.android.dy.sdk.api.live;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface EEDetectLiveStatusCallback {
    void onFail(String str);

    void onSuccess(List<EELiveStatus> list);
}
