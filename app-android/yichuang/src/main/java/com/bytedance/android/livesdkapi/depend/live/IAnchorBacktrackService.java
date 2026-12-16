package com.bytedance.android.livesdkapi.depend.live;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IAnchorBacktrackService {
    void discardBacktrack();

    long getDuration();

    String getM3u8Url();

    int getOperationProgress();

    int getProgress();

    State getState();

    void release();

    void startBacktrack();

    void startDownload(String str);

    void startSaveDraft(Context context);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum State {
        IDLE,
        BACKTRACK_DOING,
        BACKTRACK_DONE,
        DOWNLOAD,
        SAVE_DRAFT,
        DONE;

        public static State valueOf(String str) {
            return (State) ZeusTransformUtils.preCheckCast(Enum.valueOf(State.class, str), State.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
