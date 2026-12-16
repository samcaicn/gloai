package com.bytedance.android.livesdkapi.depend.live;

import android.content.Context;
import com.bytedance.android.livesdkapi.depend.IDependency;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayController extends IDependency {
    public static final int MSG_WHAT_TRY_AGAIN_TIMER = 9;
    public static final int VIDEO_SIZE_MASK = 65535;
    public static final int VIDEO_SIZE_OFFSET = 16;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface PlayerMessageListener {
        void onPlayerMessage(PlayerMessage playerMessage, Object obj);
    }

    void destroy(Context context);

    String getPullStreamData();

    String getUrl();

    int getVideoSize();

    IRenderView getVideoView();

    boolean isFirstFrameDecoded();

    boolean isPlaying();

    boolean releaseAll(Context context);

    void releaseAllFocus();

    void releasePlayer();

    void setMute(boolean z, Context context);

    void setPreviewFlag(boolean z);

    void setShouldDestory(boolean z);

    void start(String str, IRenderView iRenderView, int i, SrOptions srOptions, PlayerMessageListener playerMessageListener, String str2) throws Exception;

    void start(String str, String str2, IRenderView iRenderView, int i, SrOptions srOptions, PlayerMessageListener playerMessageListener) throws Exception;

    void stop(Context context);

    void stopFocus();

    void stopWhenPlayingOther(Context context);

    void switchResolution(String str);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum PlayerMessage {
        UNKNOWN,
        PLAYER_PREPARED,
        COMPLETE_PLAY,
        MEDIA_ERROR,
        DISPLAYED_PLAY,
        STOP_WHEN_PLAYING_OTHER,
        STOP_WHEN_JOIN_INTERACT,
        BUFFERING_START,
        BUFFERING_END,
        INTERACT_SEI,
        VIDEO_SIZE_CHANGED,
        FIRST_FRAME_LOG_INFO,
        PLAYER_DETACHED,
        PLAYER_MUTE;

        public static PlayerMessage valueOf(String str) {
            return (PlayerMessage) ZeusTransformUtils.preCheckCast(Enum.valueOf(PlayerMessage.class, str), PlayerMessage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public static PlayerMessage valueOf(int i) {
            if (i < 0 || i >= values().length) {
                return UNKNOWN;
            }
            return values()[i];
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class SrOptions {
        public final boolean antiAlias;
        public final boolean enabled;
        public final int strength;

        public static Builder builder() {
            return new Builder();
        }

        private SrOptions(Builder builder) {
            this.enabled = builder.enabled;
            this.antiAlias = builder.antiAlias;
            this.strength = builder.strength;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static class Builder {
            private boolean enabled = false;
            private boolean antiAlias = false;
            private int strength = 0;

            public Builder enable(boolean z) {
                this.enabled = z;
                return this;
            }

            public Builder antiAlias(boolean z) {
                this.antiAlias = z;
                return this;
            }

            public Builder strength(int i) {
                this.strength = i;
                return this;
            }

            public SrOptions build() {
                return new SrOptions(this);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class PlayContextTag {
        public static String getPlayContextTag(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return context2 == null ? "@" : context2.toString();
        }
    }
}
