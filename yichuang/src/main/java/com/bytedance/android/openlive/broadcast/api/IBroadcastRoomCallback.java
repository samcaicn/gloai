package com.bytedance.android.openlive.broadcast.api;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.android.openlive.broadcast.api.model.ResumeLiveResp;
import com.bytedance.android.openlive.broadcast.api.model.StartLiveResp;

@MainThread
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IBroadcastRoomCallback {
    void onActivityCreated(@Nullable Bundle bundle);

    void onAttach();

    void onCloseClick();

    void onContinueResult(@NonNull ResumeLiveResp resumeLiveResp);

    void onCreate();

    @Nullable
    View onCreatePushView();

    void onDestroyView();

    void onDetach();

    void onHideClick();

    void onMoreClick(@NonNull Context context);

    void onResult(@Nullable StartLiveResp startLiveResp);

    void onResume();

    void onStart();

    void onStop();

    void onTurnOffResult(Boolean bool);
}
