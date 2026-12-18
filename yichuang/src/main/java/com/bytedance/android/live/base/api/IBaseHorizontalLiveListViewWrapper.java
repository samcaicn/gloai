package com.bytedance.android.live.base.api;

import android.view.View;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBaseHorizontalLiveListViewWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.IBaseHorizontalLiveListView";

    void refresh();

    View self();

    void setEmptyListener(CallbackWrapper<Boolean> callbackWrapper);

    void setErrorListener(CallbackWrapper<Boolean> callbackWrapper);

    void setRoomCountListener(CallbackWrapper<Integer> callbackWrapper);
}
