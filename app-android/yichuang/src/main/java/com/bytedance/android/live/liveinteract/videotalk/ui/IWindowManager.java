package com.bytedance.android.live.liveinteract.videotalk.ui;

import android.view.SurfaceView;
import android.view.View;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import java.util.ArrayList;
import java.util.HashMap;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IWindowManager {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface CallBack {
        void endCountDown();

        ArrayList<d> getOnlineList();

        HashMap<String, View> getSurfaceViewMap();

        HashMap<String, Boolean> getVideoState();

        void invalidateSei();
    }

    void end();

    @Nullable
    SurfaceView getAnchorView();

    int getPosition(String str);

    boolean isCameraOpen(String str);

    void onFirstRemoteVideoFrame(String str, View view);

    void onRemoteVideoMute(String str, boolean z);

    void onResume();

    void onSei(String str);

    void onSeiUpdated(SeiAppData seiAppData);

    void onStart();

    void onStopSuccess();

    void onTalkStateUpdated(String[] strArr, boolean[] zArr);

    void onUserJoin(String str);

    void onUserLeaved(String str);

    void resetStateToNormal();

    void start();

    void startInviteGuideEffect();
}
