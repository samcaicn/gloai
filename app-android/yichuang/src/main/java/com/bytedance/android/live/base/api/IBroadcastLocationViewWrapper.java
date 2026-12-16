package com.bytedance.android.live.base.api;

import android.os.Bundle;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBroadcastLocationViewWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastLocationView";

    Bundle getCurrentLocation();

    View getView();

    void release();

    void updateLocation();
}
