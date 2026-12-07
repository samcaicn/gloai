package com.yunke.api.studio.model;
public final class ScriptComponent extends com.yunke.api.studio.model.BaseComponent {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String _id;
    private String _name;
    private boolean autoPolishScript;
    private boolean isLoop;
    private long paragraphPauseMs;
    private boolean playOriginalScript;
    private int scriptCount;
    private String scriptId;
    private String scriptVoiceId;
    private String scriptVoiceName;
    private long sentencePauseMs;
    private int speechRate;
    private String voiceResourceId;
    private String voiceVersion;

    static ScriptComponent()
    {
        com.yunke.api.studio.model.ScriptComponent.CREATOR = new com.yunke.api.studio.model.ScriptComponent$Creator();
        return;
    }

    public ScriptComponent(String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, int p10, int p11, long p12, long p14, boolean p16, boolean p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "_name");
        super(p2, p3, com.yunke.api.studio.model.ComponentType.SCRIPT);
        super._id = p2;
        super._name = p3;
        super.scriptId = p4;
        super.scriptVoiceId = p5;
        super.voiceVersion = p6;
        super.voiceResourceId = p7;
        super.scriptVoiceName = p8;
        super.isLoop = p9;
        super.scriptCount = p10;
        super.speechRate = p11;
        super.sentencePauseMs = p12;
        super.paragraphPauseMs = p14;
        super.autoPolishScript = p16;
        super.playOriginalScript = p17;
        super.setHasLayer(0);
        return;
    }

    public synthetic ScriptComponent(String p21, String p22, String p23, String p24, String p25, String p26, String p27, boolean p28, int p29, int p30, long p31, long p33, boolean p35, boolean p36, int p37, kotlin.jvm.internal.DefaultConstructorMarker p38)
    {
        String v6;
        if ((p37 & 4) == 0) {
            v6 = p23;
        } else {
            v6 = 0;
        }
        String v7;
        if ((p37 & 8) == 0) {
            v7 = p24;
        } else {
            v7 = 0;
        }
        String v8;
        if ((p37 & 16) == 0) {
            v8 = p25;
        } else {
            v8 = 0;
        }
        String v9;
        if ((p37 & 32) == 0) {
            v9 = p26;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p37 & 64) == 0) {
            v10 = p27;
        } else {
            v10 = 0;
        }
        boolean v11;
        if ((p37 & 128) == 0) {
            v11 = p28;
        } else {
            v11 = 0;
        }
        int v12;
        if ((p37 & 256) == 0) {
            v12 = p29;
        } else {
            v12 = 0;
        }
        int v13;
        if ((p37 & 512) == 0) {
            v13 = p30;
        } else {
            v13 = 0;
        }
        long v14;
        if ((p37 & 1024) == 0) {
            v14 = p31;
        } else {
            v14 = 300;
        }
        long v16;
        if ((p37 & 2048) == 0) {
            v16 = p33;
        } else {
            v16 = 800;
        }
        boolean v18;
        if ((p37 & 4096) == 0) {
            v18 = p35;
        } else {
            v18 = 0;
        }
        boolean v19;
        if ((p37 & 8192) == 0) {
            v19 = p36;
        } else {
            v19 = 1;
        }
        this(p21, p22, v6, v7, v8, v9, v10, v11, v12, v13, v14, v16, v18, v19);
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public final boolean getAutoPolishScript()
    {
        return this.autoPolishScript;
    }

    public final long getParagraphPauseMs()
    {
        return this.paragraphPauseMs;
    }

    public final boolean getPlayOriginalScript()
    {
        return this.playOriginalScript;
    }

    public final int getScriptCount()
    {
        return this.scriptCount;
    }

    public final String getScriptId()
    {
        return this.scriptId;
    }

    public final String getScriptVoiceId()
    {
        return this.scriptVoiceId;
    }

    public final String getScriptVoiceName()
    {
        return this.scriptVoiceName;
    }

    public final long getSentencePauseMs()
    {
        return this.sentencePauseMs;
    }

    public final int getSpeechRate()
    {
        return this.speechRate;
    }

    public final String getVoiceResourceId()
    {
        return this.voiceResourceId;
    }

    public final String getVoiceVersion()
    {
        return this.voiceVersion;
    }

    public final String get_id()
    {
        return this._id;
    }

    public final String get_name()
    {
        return this._name;
    }

    public final boolean hasScript()
    {
        boolean v0_0 = this.scriptId;
        if (((!v0_0) || (kotlin.text.StringsKt__StringsKt.W(v0_0))) && (this.scriptCount <= 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isLoop()
    {
        return this.isLoop;
    }

    public final void setAutoPolishScript(boolean p1)
    {
        this.autoPolishScript = p1;
        return;
    }

    public final void setLoop(boolean p1)
    {
        this.isLoop = p1;
        return;
    }

    public final void setParagraphPauseMs(long p1)
    {
        this.paragraphPauseMs = p1;
        return;
    }

    public final void setPlayOriginalScript(boolean p1)
    {
        this.playOriginalScript = p1;
        return;
    }

    public final void setScriptCount(int p1)
    {
        this.scriptCount = p1;
        return;
    }

    public final void setScriptId(String p1)
    {
        this.scriptId = p1;
        return;
    }

    public final void setScriptVoiceId(String p1)
    {
        this.scriptVoiceId = p1;
        return;
    }

    public final void setScriptVoiceName(String p1)
    {
        this.scriptVoiceName = p1;
        return;
    }

    public final void setSentencePauseMs(long p1)
    {
        this.sentencePauseMs = p1;
        return;
    }

    public final void setSpeechRate(int p1)
    {
        this.speechRate = p1;
        return;
    }

    public final void setVoiceResourceId(String p1)
    {
        this.voiceResourceId = p1;
        return;
    }

    public final void setVoiceVersion(String p1)
    {
        this.voiceVersion = p1;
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
        p3.writeString(this.scriptId);
        p3.writeString(this.scriptVoiceId);
        p3.writeString(this.voiceVersion);
        p3.writeString(this.voiceResourceId);
        p3.writeString(this.scriptVoiceName);
        p3.writeInt(this.isLoop);
        p3.writeInt(this.scriptCount);
        p3.writeInt(this.speechRate);
        p3.writeLong(this.sentencePauseMs);
        p3.writeLong(this.paragraphPauseMs);
        p3.writeInt(this.autoPolishScript);
        p3.writeInt(this.playOriginalScript);
        return;
    }
}
