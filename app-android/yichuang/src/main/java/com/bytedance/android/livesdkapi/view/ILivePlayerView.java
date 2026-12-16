package com.bytedance.android.livesdkapi.view;

import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerView {
    public static final int DECODE_ERROR = 2;
    public static final int DECODE_NONE = 0;
    public static final int DECODE_SUCCESS = 1;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface DecodeStatus {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface PlayerCallback {
        void onBufferingEnd();

        void onBufferingStart();

        void onError(String str);

        void onInteractSeiUpdate(Object obj);

        void onMute(boolean z);

        void onPlayComplete();

        void onPlayDisplayed();

        void onRoomFinish();

        void onUserKicked();

        void onVideoSizeChanged(int i, int i2);
    }

    void attachParentView(ViewGroup viewGroup);

    void detachParentView();

    void onBackground();

    void onForeground();

    void release();

    void setDataSource(String str, String str2, LiveMode liveMode);

    void setDefaultDataSource(StreamUrl streamUrl, String str, LiveMode liveMode);

    void setMute(boolean z);

    void setPlayerCallback(PlayerCallback playerCallback);

    boolean start();

    void stop(boolean z);

    boolean tryResumePlay();
}
