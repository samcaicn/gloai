package com.bytedance.android.livesdkapi.commerce.param;

import com.bytedance.android.livesdkapi.commerce.ICommerceEntranceData;
import com.bytedance.android.livesdkapi.commerce.ICommerceFlashData;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ICommerceInfoTracer {
    void onFlashTraced(ICommerceFlashData iCommerceFlashData);

    void onInfoTraced(ICommerceEntranceData iCommerceEntranceData);
}
