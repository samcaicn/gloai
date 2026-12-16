package com.ss.android.videoshop.settings;

import android.animation.TimeInterpolator;
import com.ss.android.videoshop.fullscreen.FullscreenConfig;
import com.ss.ttvideoengine.Resolution;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PlaySettings {
    private static final int DEFAULT_AUDIO_FOCUS_DURATION_HINT = 1;
    private static final int DEFAULT_BACKGROUND_COLOR = -16777216;
    private static final FullscreenConfig DEFAULT_FULLSCREEN_CONFIG = new FullscreenConfig(true);
    public static final int DEFAULT_SETTING_AUDIO_FOCUS_FLAGS = 1;
    private static final boolean DEFAULT_SETTING_KEEP_POSITION = true;
    private static final boolean DEFAULT_SETTING_LOOP = false;
    private static final boolean DEFAULT_SETTING_MUTE = false;
    private static final boolean DEFAULT_SETTING_NO_AUDIO_FOCUS_WHEN_MUTE = false;
    private static final boolean DEFAULT_SETTING_PORTRAIT_ANIMATION_ENABLE = false;
    private static final int DEFAULT_SETTING_PORTRAIT_ANIMATION_INTERVAL = 200;
    private static final int DEFAULT_SETTING_PROGRESS_UPDATE_FILTER = 0;
    private static final int DEFAULT_SETTING_PROGRESS_UPDATE_INTERVAL = 500;
    private static final int DEFAULT_SETTING_RENDER_MODE = 1;
    private static final boolean DEFAULT_SETTING_REUSE_TEXTURE = true;
    private static final int DEFAULT_SETTING_TEXTURE_LAYOUT = 0;
    private static final boolean DEFAULT_SURFACE_DELAY_SETTING = false;
    private int audioFocusDurationHint;
    private int audioFocusFlags;
    private int backgroundColor;
    private FullscreenConfig fullscreenConfig;
    private boolean isPlayNeedSurfaceValid;
    private boolean keepPosition;
    private boolean loop;
    private boolean mute;
    private boolean noAudioFocusWhenMute;
    private boolean portraitAnimationEnable;
    private TimeInterpolator portraitAnimationInterpolator;
    private int portraitAnimationInterval;
    private int progressUpdateFilterInterval;
    private int progressUpdateInterval;
    private int renderMode;
    private Resolution resolution;
    private boolean reuseTexture;
    private boolean surfaceDelay;
    private int textureLayout;

    public static PlaySettings getDefaultSettings() {
        PlaySettings playSettings = new PlaySettings();
        playSettings.reuseTexture = true;
        playSettings.textureLayout = 0;
        playSettings.renderMode = 1;
        playSettings.portraitAnimationEnable = false;
        playSettings.portraitAnimationInterval = 200;
        playSettings.portraitAnimationInterpolator = null;
        playSettings.audioFocusFlags = 1;
        playSettings.audioFocusDurationHint = 1;
        playSettings.keepPosition = true;
        playSettings.progressUpdateInterval = 500;
        playSettings.mute = false;
        playSettings.loop = false;
        playSettings.fullscreenConfig = DEFAULT_FULLSCREEN_CONFIG;
        playSettings.isPlayNeedSurfaceValid = true;
        playSettings.noAudioFocusWhenMute = false;
        playSettings.audioFocusDurationHint = 1;
        playSettings.surfaceDelay = false;
        playSettings.backgroundColor = DEFAULT_BACKGROUND_COLOR;
        return playSettings;
    }

    private PlaySettings() {
        this.portraitAnimationInterval = 200;
        this.audioFocusFlags = 1;
        this.audioFocusDurationHint = 1;
    }

    private PlaySettings(Builder builder) {
        this.portraitAnimationInterval = 200;
        this.audioFocusFlags = 1;
        this.audioFocusDurationHint = 1;
        this.reuseTexture = builder.reuseTexture;
        this.textureLayout = builder.textureLayout;
        this.renderMode = builder.renderMode;
        this.portraitAnimationEnable = builder.portraitAnimationEnable;
        this.portraitAnimationInterval = builder.portraitAnimationInterval;
        this.portraitAnimationInterpolator = builder.portraitAnimationInterpolator;
        this.keepPosition = builder.keepPosition;
        this.progressUpdateInterval = builder.progressUpdateInterval;
        this.progressUpdateFilterInterval = builder.progressUpdateFilterInterval;
        this.loop = builder.loop;
        this.mute = builder.mute;
        this.audioFocusFlags = builder.audioFocusFlags;
        this.audioFocusDurationHint = builder.audioFocusDurationHint;
        this.resolution = builder.resolution;
        this.fullscreenConfig = builder.fullscreenConfig;
        this.isPlayNeedSurfaceValid = builder.isPlayNeedSurfaceValid;
        this.noAudioFocusWhenMute = builder.noAudioFocusWhenMute;
        this.surfaceDelay = builder.surfaceDelay;
        this.backgroundColor = builder.backgroundColor;
    }

    public boolean isReuseTexture() {
        return this.reuseTexture;
    }

    public boolean isSurfaceDelay() {
        return this.surfaceDelay;
    }

    public void setSurfaceDelay(boolean z) {
        this.surfaceDelay = z;
    }

    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public int getTextureLayout() {
        return this.textureLayout;
    }

    public void setTextureLayout(int i) {
        this.textureLayout = i;
    }

    public void setRenderMode(int i) {
        this.renderMode = i;
    }

    public int getRenderMode() {
        return this.renderMode;
    }

    public boolean isPortraitAnimationEnable() {
        return this.portraitAnimationEnable;
    }

    public int getPortraitAnimationInterval() {
        return this.portraitAnimationInterval;
    }

    public TimeInterpolator getPortraitAnimationInterpolator() {
        return this.portraitAnimationInterpolator;
    }

    public int getProgressUpdateInterval() {
        return this.progressUpdateInterval;
    }

    public int getProgressUpdateFilterInterval() {
        return this.progressUpdateFilterInterval;
    }

    public boolean isMute() {
        return this.mute;
    }

    public void setMute(boolean z) {
        this.mute = z;
    }

    public boolean isLoop() {
        return this.loop;
    }

    public void setLoop(boolean z) {
        this.loop = z;
    }

    public boolean isKeepPosition() {
        return this.keepPosition;
    }

    public void setKeepPosition(boolean z) {
        this.keepPosition = z;
    }

    public int getAudioFocusDurationHint() {
        return this.audioFocusDurationHint;
    }

    public void setAudioFocusDurationHint(int i) {
        this.audioFocusDurationHint = i;
    }

    public int getAudioFocusFlags() {
        return this.audioFocusFlags;
    }

    public void setAudioFocusFlags(int i) {
        this.audioFocusFlags = i;
    }

    public Resolution getResolution() {
        return this.resolution;
    }

    public void setResolution(Resolution resolution) {
        this.resolution = (Resolution) ZeusTransformUtils.wrapperContextForParams(resolution, Resolution.class, "com.byted.broadcast.lite");
    }

    public FullscreenConfig getFullscreenConfig() {
        return this.fullscreenConfig;
    }

    public void setFullscreenConfig(FullscreenConfig fullscreenConfig) {
        this.fullscreenConfig = fullscreenConfig;
    }

    public boolean isPlayNeedSurfaceValid() {
        return this.isPlayNeedSurfaceValid;
    }

    public boolean isNoAudioFocusWhenMute() {
        return this.noAudioFocusWhenMute;
    }

    public void setNoAudioFocusWhenMute(boolean z) {
        this.noAudioFocusWhenMute = z;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class Builder {
        private FullscreenConfig fullscreenConfig;
        private boolean isPlayNeedSurfaceValid;
        private boolean loop;
        private boolean mute;
        private boolean portraitAnimationEnable;
        private TimeInterpolator portraitAnimationInterpolator;
        private Resolution resolution;
        private boolean reuseTexture = true;
        private int textureLayout = 0;
        private int renderMode = 1;
        private int portraitAnimationInterval = 200;
        private boolean keepPosition = true;
        private int progressUpdateInterval = 500;
        private int progressUpdateFilterInterval = 0;
        private int audioFocusDurationHint = 1;
        private int audioFocusFlags = 1;
        private boolean noAudioFocusWhenMute = false;
        private int backgroundColor = PlaySettings.DEFAULT_BACKGROUND_COLOR;
        private boolean surfaceDelay = false;

        public Builder isSurfaceValid(boolean z) {
            this.isPlayNeedSurfaceValid = z;
            return this;
        }

        public Builder reuseTexture(boolean z) {
            this.reuseTexture = z;
            return this;
        }

        public Builder surfaceDelay(boolean z) {
            this.surfaceDelay = z;
            return this;
        }

        public Builder setBackgroundColor(int i) {
            this.backgroundColor = i;
            return this;
        }

        public Builder textureLayout(int i) {
            this.textureLayout = i;
            return this;
        }

        public Builder renderMode(int i) {
            this.renderMode = i;
            return this;
        }

        public Builder portraitAnimationEnable(boolean z) {
            this.portraitAnimationEnable = z;
            return this;
        }

        public Builder portraitAnimationInterval(int i) {
            this.portraitAnimationInterval = i;
            return this;
        }

        public Builder portraitAnimationInterpolator(TimeInterpolator timeInterpolator) {
            this.portraitAnimationInterpolator = (TimeInterpolator) ZeusTransformUtils.wrapperContextForParams(timeInterpolator, TimeInterpolator.class, "com.byted.broadcast.lite");
            return this;
        }

        public Builder keepPosition(boolean z) {
            this.keepPosition = z;
            return this;
        }

        public Builder mute(boolean z) {
            this.mute = z;
            return this;
        }

        public Builder loop(boolean z) {
            this.loop = z;
            return this;
        }

        public Builder audioFocusDurationHint(int i) {
            this.audioFocusDurationHint = i;
            return this;
        }

        public Builder noAudioFocusWhenMute(boolean z) {
            this.noAudioFocusWhenMute = z;
            return this;
        }

        public Builder setAudioFocusFlags(int i) {
            this.audioFocusFlags = i;
            return this;
        }

        public Builder progressUpdateInterval(int i) {
            this.progressUpdateInterval = i;
            return this;
        }

        public Builder progressUpdateFilterInterval(int i) {
            if (i > 0 && i % 10 == 0) {
                this.progressUpdateFilterInterval = i;
            }
            return this;
        }

        public Builder fullscreenConfig(FullscreenConfig fullscreenConfig) {
            this.fullscreenConfig = fullscreenConfig;
            return this;
        }

        public PlaySettings build() {
            return new PlaySettings(this);
        }
    }
}
