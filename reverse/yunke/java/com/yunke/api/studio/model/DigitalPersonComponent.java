package com.yunke.api.studio.model;
public final class DigitalPersonComponent extends com.yunke.api.studio.model.BaseComponent {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String _id;
    private String _name;
    private int digitalPersonType;
    private int hbxUseInteractionType;
    private boolean isAutoPlay;
    private boolean isLoop;
    private boolean isMuted;
    private boolean isPauseVideoGreenMattingEnabled;
    private java.util.List pauseVideoList;
    private float playbackSpeed;
    private int roomId;
    private String roomName;
    private int scriptId;
    private int speakerDelayMs;
    private String url;
    private int volume;

    static DigitalPersonComponent()
    {
        com.yunke.api.studio.model.DigitalPersonComponent.CREATOR = new com.yunke.api.studio.model.DigitalPersonComponent$Creator();
        return;
    }

    public DigitalPersonComponent(String p3, String p4, boolean p5, boolean p6, int p7, float p8, boolean p9, String p10, int p11, String p12, int p13, int p14, int p15, boolean p16, java.util.List p17, int p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "pauseVideoList");
        super(p3, p4, com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON);
        super._id = p3;
        super._name = p4;
        super.isLoop = p5;
        super.isMuted = p6;
        super.volume = p7;
        super.playbackSpeed = p8;
        super.isAutoPlay = p9;
        super.url = p10;
        super.roomId = p11;
        super.roomName = p12;
        super.scriptId = p13;
        super.digitalPersonType = p14;
        super.hbxUseInteractionType = p15;
        super.isPauseVideoGreenMattingEnabled = p16;
        super.pauseVideoList = p17;
        super.speakerDelayMs = p18;
        return;
    }

    public synthetic DigitalPersonComponent(String p21, String p22, boolean p23, boolean p24, int p25, float p26, boolean p27, String p28, int p29, String p30, int p31, int p32, int p33, boolean p34, java.util.List p35, int p36, int p37, kotlin.jvm.internal.DefaultConstructorMarker p38)
    {
        boolean v6;
        if ((p37 & 4) == 0) {
            v6 = p23;
        } else {
            v6 = 1;
        }
        boolean v7;
        if ((p37 & 8) == 0) {
            v7 = p24;
        } else {
            v7 = 0;
        }
        int v8;
        if ((p37 & 16) == 0) {
            v8 = p25;
        } else {
            v8 = 100;
        }
        float v9;
        if ((p37 & 32) == 0) {
            v9 = p26;
        } else {
            v9 = 1065353216;
        }
        boolean v10;
        if ((p37 & 64) == 0) {
            v10 = p27;
        } else {
            v10 = 1;
        }
        String v11;
        if ((p37 & 128) == 0) {
            v11 = p28;
        } else {
            v11 = "";
        }
        int v12;
        if ((p37 & 256) == 0) {
            v12 = p29;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p37 & 512) == 0) {
            v13 = p30;
        } else {
            v13 = 0;
        }
        int v14;
        if ((p37 & 1024) == 0) {
            v14 = p31;
        } else {
            v14 = 0;
        }
        int v15;
        if ((p37 & 2048) == 0) {
            v15 = p32;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p37 & 4096) == 0) {
            v16 = p33;
        } else {
            v16 = 2;
        }
        boolean v17;
        if ((p37 & 8192) == 0) {
            v17 = p34;
        } else {
            v17 = 0;
        }
        java.util.List v18;
        if ((p37 & 16384) == 0) {
            v18 = p35;
        } else {
            v18 = new java.util.ArrayList();
        }
        int v19;
        String v4;
        com.yunke.api.studio.model.DigitalPersonComponent v3_0;
        String v5;
        if ((p37 & 32768) == 0) {
            v19 = p36;
            v3_0 = this;
            v4 = p21;
            v5 = p22;
        } else {
            v19 = 0;
            v4 = p21;
            v5 = p22;
            v3_0 = this;
        }
        v3_0(v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19);
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public final int getDigitalPersonType()
    {
        return this.digitalPersonType;
    }

    public final int getHbxUseInteractionType()
    {
        return this.hbxUseInteractionType;
    }

    public final java.util.List getPauseVideoList()
    {
        return this.pauseVideoList;
    }

    public final float getPlaybackSpeed()
    {
        return this.playbackSpeed;
    }

    public final int getRoomId()
    {
        return this.roomId;
    }

    public final String getRoomName()
    {
        return this.roomName;
    }

    public final int getScriptId()
    {
        return this.scriptId;
    }

    public final int getSpeakerDelayMs()
    {
        return this.speakerDelayMs;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final int getVolume()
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

    public final boolean isLoop()
    {
        return this.isLoop;
    }

    public final boolean isMuted()
    {
        return this.isMuted;
    }

    public final boolean isPauseVideoGreenMattingEnabled()
    {
        return this.isPauseVideoGreenMattingEnabled;
    }

    public final void setAutoPlay(boolean p1)
    {
        this.isAutoPlay = p1;
        return;
    }

    public final void setDigitalPersonType(int p1)
    {
        this.digitalPersonType = p1;
        return;
    }

    public final void setHbxUseInteractionType(int p1)
    {
        this.hbxUseInteractionType = p1;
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

    public final void setPauseVideoGreenMattingEnabled(boolean p1)
    {
        this.isPauseVideoGreenMattingEnabled = p1;
        return;
    }

    public final void setPauseVideoList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.pauseVideoList = p2;
        return;
    }

    public final void setPlaybackSpeed(float p1)
    {
        this.playbackSpeed = p1;
        return;
    }

    public final void setRoomId(int p1)
    {
        this.roomId = p1;
        return;
    }

    public final void setRoomName(String p1)
    {
        this.roomName = p1;
        return;
    }

    public final void setScriptId(int p1)
    {
        this.scriptId = p1;
        return;
    }

    public final void setSpeakerDelayMs(int p1)
    {
        this.speakerDelayMs = p1;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public final void setVolume(int p1)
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
        p3.writeInt(this.isLoop);
        p3.writeInt(this.isMuted);
        p3.writeInt(this.volume);
        p3.writeFloat(this.playbackSpeed);
        p3.writeInt(this.isAutoPlay);
        p3.writeString(this.url);
        p3.writeInt(this.roomId);
        p3.writeString(this.roomName);
        p3.writeInt(this.scriptId);
        p3.writeInt(this.digitalPersonType);
        p3.writeInt(this.hbxUseInteractionType);
        p3.writeInt(this.isPauseVideoGreenMattingEnabled);
        java.util.Iterator v0_12 = this.pauseVideoList;
        p3.writeInt(v0_12.size());
        java.util.Iterator v0_13 = v0_12.iterator();
        while (v0_13.hasNext()) {
            ((com.yunke.api.live.model.VideoInfo) v0_13.next()).writeToParcel(p3, p4);
        }
        p3.writeInt(this.speakerDelayMs);
        return;
    }
}
