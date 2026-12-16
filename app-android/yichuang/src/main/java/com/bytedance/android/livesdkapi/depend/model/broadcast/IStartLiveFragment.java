package com.bytedance.android.livesdkapi.depend.model.broadcast;

import android.os.Bundle;
import android.util.Pair;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveBroadcast;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IStartLiveFragment {
    public static final String LIVE_LOG_ENTER_FROM = "live_log_enter_from";
    public static final String LIVE_LOG_SOURCE = "live_log_source";

    int getCameraType();

    FrameLayout getCommerceView();

    float getFilterLevel(int i);

    List<Pair<String, String>> getFilterName();

    Fragment getFragment();

    void handleUserVerifyResult(HashMap<String, String> hashMap);

    void notifyEffectParams();

    void onHideStartLiveFragment();

    void onShowBlessingSticker(Sticker sticker, int i);

    void onShowStartLiveFragment();

    void setBundle(Bundle bundle);

    void setCameraType(int i);

    void setEnterSource(String str);

    void setImagePickerStatsListener(ILiveBroadcast.ImagePickerStatsListener imagePickerStatsListener);

    void setLiveFilterPos(int i);

    void setLiveParamsListener(ILiveParamsListener iLiveParamsListener);

    void setRoomTitleLimit(int i);

    void startLive();
}
