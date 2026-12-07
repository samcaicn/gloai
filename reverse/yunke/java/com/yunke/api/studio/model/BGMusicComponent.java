package com.yunke.api.studio.model;
public final class BGMusicComponent extends com.yunke.api.studio.model.BaseComponent {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String _id;
    private String _name;
    private java.util.List audioLibraryList;
    private boolean shuffleModeEnabled;
    private float volume;

    static BGMusicComponent()
    {
        com.yunke.api.studio.model.BGMusicComponent.CREATOR = new com.yunke.api.studio.model.BGMusicComponent$Creator();
        return;
    }

    public BGMusicComponent(String p2, String p3, java.util.List p4, boolean p5, float p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioLibraryList");
        super(p2, p3, com.yunke.api.studio.model.ComponentType.BG_MUSIC);
        super._id = p2;
        super._name = p3;
        super.audioLibraryList = p4;
        super.shuffleModeEnabled = p5;
        super.volume = p6;
        super.setHasLayer(0);
        return;
    }

    public synthetic BGMusicComponent(String p7, String p8, java.util.List p9, boolean p10, float p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p9 = new java.util.ArrayList();
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 1045220557;
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public final java.util.List getAudioLibraryList()
    {
        return this.audioLibraryList;
    }

    public final boolean getShuffleModeEnabled()
    {
        return this.shuffleModeEnabled;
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

    public final void setAudioLibraryList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.audioLibraryList = p2;
        return;
    }

    public final void setShuffleModeEnabled(boolean p1)
    {
        this.shuffleModeEnabled = p1;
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
        java.util.Iterator v0_4 = this.audioLibraryList;
        p3.writeInt(v0_4.size());
        java.util.Iterator v0_1 = v0_4.iterator();
        while (v0_1.hasNext()) {
            ((com.yunke.api.live.model.AudioInfo) v0_1.next()).writeToParcel(p3, p4);
        }
        p3.writeInt(this.shuffleModeEnabled);
        p3.writeFloat(this.volume);
        return;
    }
}
