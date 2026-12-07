package com.yunke.api.studio.model;
public final class VideoComponent extends com.yunke.api.studio.model.BaseComponent {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String _id;
    private String _name;
    private boolean isAutoPlay;
    private boolean isLandscapeOrientation;
    private boolean isLoop;
    private boolean isMuted;
    private float playbackSpeed;
    private boolean shuffleModeEnabled;
    private int speakerDelayMs;
    private java.util.List videoList;
    private float volume;

    static VideoComponent()
    {
        com.yunke.api.studio.model.VideoComponent.CREATOR = new com.yunke.api.studio.model.VideoComponent$Creator();
        return;
    }

    public VideoComponent(String p2, String p3, java.util.List p4, boolean p5, boolean p6, float p7, float p8, boolean p9, boolean p10, boolean p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "videoList");
        super(p2, p3, com.yunke.api.studio.model.ComponentType.VIDEO);
        super._id = p2;
        super._name = p3;
        super.videoList = p4;
        super.isLoop = p5;
        super.isMuted = p6;
        super.volume = p7;
        super.playbackSpeed = p8;
        super.isAutoPlay = p9;
        super.shuffleModeEnabled = p10;
        super.isLandscapeOrientation = p11;
        super.speakerDelayMs = p12;
        super.setFullScreen(1);
        return;
    }

    public synthetic VideoComponent(String p15, String p16, java.util.List p17, boolean p18, boolean p19, float p20, float p21, boolean p22, boolean p23, boolean p24, int p25, int p26, kotlin.jvm.internal.DefaultConstructorMarker p27)
    {
        java.util.List v5;
        if ((p26 & 4) == 0) {
            v5 = p17;
        } else {
            v5 = new java.util.ArrayList();
        }
        boolean v6;
        if ((p26 & 8) == 0) {
            v6 = p18;
        } else {
            v6 = 1;
        }
        boolean v7;
        if ((p26 & 16) == 0) {
            v7 = p19;
        } else {
            v7 = 0;
        }
        float v8;
        if ((p26 & 32) == 0) {
            v8 = p20;
        } else {
            v8 = 1065353216;
        }
        float v9;
        if ((p26 & 64) == 0) {
            v9 = p21;
        } else {
            v9 = 1065353216;
        }
        boolean v10;
        if ((p26 & 128) == 0) {
            v10 = p22;
        } else {
            v10 = 1;
        }
        boolean v11;
        if ((p26 & 256) == 0) {
            v11 = p23;
        } else {
            v11 = 0;
        }
        boolean v12;
        if ((p26 & 512) == 0) {
            v12 = p24;
        } else {
            v12 = 0;
        }
        String v4_1;
        String v3_1;
        int v13;
        com.yunke.api.studio.model.VideoComponent v2_0;
        if ((p26 & 1024) == 0) {
            v13 = p25;
            v2_0 = this;
            v3_1 = p15;
            v4_1 = p16;
        } else {
            v13 = 0;
            v2_0 = this;
            v4_1 = p16;
            v3_1 = p15;
        }
        v2_0(v3_1, v4_1, v5, v6, v7, v8, v9, v10, v11, v12, v13);
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public final float getPlaybackSpeed()
    {
        return this.playbackSpeed;
    }

    public final boolean getShuffleModeEnabled()
    {
        return this.shuffleModeEnabled;
    }

    public final int getSpeakerDelayMs()
    {
        return this.speakerDelayMs;
    }

    public final java.util.List getVideoList()
    {
        return this.videoList;
    }

    public final float getVolume()
    {
        return this.volume;
    }

    public final String get_id()
    {
        return this._id;
    }

    public final String get_name()
    {
        return this._name;
    }

    public final boolean isAutoPlay()
    {
        return this.isAutoPlay;
    }

    public final boolean isLandscapeOrientation()
    {
        return this.isLandscapeOrientation;
    }

    public final boolean isLoop()
    {
        return this.isLoop;
    }

    public final boolean isMuted()
    {
        return this.isMuted;
    }

    public final void setAutoPlay(boolean p1)
    {
        this.isAutoPlay = p1;
        return;
    }

    public final void setLandscapeOrientation(boolean p1)
    {
        this.isLandscapeOrientation = p1;
        return;
    }

    public final void setLoop(boolean p1)
    {
        this.isLoop = p1;
        return;
    }

    public final void setMuted(boolean p1)
    {
        this.isMuted = p1;
        return;
    }

    public final void setPlaybackSpeed(float p1)
    {
        this.playbackSpeed = p1;
        return;
    }

    public final void setShuffleModeEnabled(boolean p1)
    {
        this.shuffleModeEnabled = p1;
        return;
    }

    public final void setSpeakerDelayMs(int p1)
    {
        this.speakerDelayMs = p1;
        return;
    }

    public final void setVideoList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.videoList = p2;
        return;
    }

    public final void setVolume(float p1)
    {
        this.volume = p1;
        return;
    }

    public final void set_name(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this._name = p2;
        return;
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this._id);
        p3.writeString(this._name);
        java.util.Iterator v0_4 = this.videoList;
        p3.writeInt(v0_4.size());
        java.util.Iterator v0_1 = v0_4.iterator();
        while (v0_1.hasNext()) {
            ((com.yunke.api.live.model.VideoInfo) v0_1.next()).writeToParcel(p3, p4);
        }
        p3.writeInt(this.isLoop);
        p3.writeInt(this.isMuted);
        p3.writeFloat(this.volume);
        p3.writeFloat(this.playbackSpeed);
        p3.writeInt(this.isAutoPlay);
        p3.writeInt(this.shuffleModeEnabled);
        p3.writeInt(this.isLandscapeOrientation);
        p3.writeInt(this.speakerDelayMs);
        return;
    }
}
