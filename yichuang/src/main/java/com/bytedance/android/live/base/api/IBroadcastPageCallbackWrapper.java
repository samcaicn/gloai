package com.bytedance.android.live.base.api;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBroadcastPageCallbackWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.IBroadcastPageCallback";

    void onActivityCreated(Bundle bundle);

    void onAttach();

    void onCloseClick();

    void onCreate();

    View onCreatePushView();

    void onDestroyView();

    void onDetach();

    void onHideClick();

    void onMoreClick(Context context);

    void onResume();

    void onStart();

    void onStop();
}
