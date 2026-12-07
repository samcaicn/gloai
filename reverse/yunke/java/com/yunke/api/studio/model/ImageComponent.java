package com.yunke.api.studio.model;
public final class ImageComponent extends com.yunke.api.studio.model.BaseComponent {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String _id;
    private String _name;
    private java.util.List imagePathList;
    private boolean isAutoSwitch;
    private boolean isGif;
    private boolean isLoop;
    private float originalHeight;
    private float originalWidth;
    private float originalX;
    private float originalY;
    private long switchInterval;

    static ImageComponent()
    {
        com.yunke.api.studio.model.ImageComponent.CREATOR = new com.yunke.api.studio.model.ImageComponent$Creator();
        return;
    }

    public ImageComponent(String p2, String p3, boolean p4, boolean p5, java.util.List p6, long p7, boolean p9, float p10, float p11, float p12, float p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "_name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "imagePathList");
        super(p2, p3, com.yunke.api.studio.model.ComponentType.IMAGE);
        super._id = p2;
        super._name = p3;
        super.isGif = p4;
        super.isLoop = p5;
        super.imagePathList = p6;
        super.switchInterval = p7;
        super.isAutoSwitch = p9;
        super.originalWidth = p10;
        super.originalHeight = p11;
        super.originalX = p12;
        super.originalY = p13;
        return;
    }

    public synthetic ImageComponent(String p2, String p3, boolean p4, boolean p5, java.util.List p6, long p7, boolean p9, float p10, float p11, float p12, float p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 4) != 0) {
            p4 = 0;
        }
        if ((p14 & 8) != 0) {
            p5 = 1;
        }
        if ((p14 & 16) != 0) {
            p6 = new java.util.ArrayList();
        }
        if ((p14 & 32) != 0) {
            p7 = 10000;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        if ((p14 & 1024) != 0) {
            p13 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p9, p10, p11, p12, p13);
        return;
    }

    public int describeContents()
    {
        return 0;
    }

    public final java.util.List getAllImagePaths()
    {
        java.util.List v1_1 = this.imagePathList;
        if (v1_1.isEmpty()) {
            v1_1 = kotlin.collections.o.j();
        }
        return v1_1;
    }

    public final java.util.List getImagePathList()
    {
        return this.imagePathList;
    }

    public final float getOriginalHeight()
    {
        return this.originalHeight;
    }

    public final float getOriginalWidth()
    {
        return this.originalWidth;
    }

    public final float getOriginalX()
    {
        return this.originalX;
    }

    public final float getOriginalY()
    {
        return this.originalY;
    }

    public final long getSwitchInterval()
    {
        return this.switchInterval;
    }

    public final String get_id()
    {
        return this._id;
    }

    public final String get_name()
    {
        return this._name;
    }

    public final boolean isAutoSwitch()
    {
        return this.isAutoSwitch;
    }

    public final boolean isGif()
    {
        return this.isGif;
    }

    public final boolean isLoop()
    {
        return this.isLoop;
    }

    public final boolean isMultiImageMode()
    {
        if (this.imagePathList.size() <= 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void restoreOriginalSizeAndPosition()
    {
        float v0_0 = this.originalWidth;
        if ((v0_0 > 0) && (this.originalHeight > 0)) {
            this.setWidth(v0_0);
            this.setHeight(this.originalHeight);
            this.setX(this.originalX);
            this.setY(this.originalY);
        }
        return;
    }

    public final void saveCurrentSizeAndPosition()
    {
        if (!this.isFullScreen()) {
            this.originalWidth = this.getWidth();
            this.originalHeight = this.getHeight();
            this.originalX = this.getX();
            this.originalY = this.getY();
        }
        return;
    }

    public final void setAutoSwitch(boolean p1)
    {
        this.isAutoSwitch = p1;
        return;
    }

    public final void setGif(boolean p1)
    {
        this.isGif = p1;
        return;
    }

    public final void setImagePathList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.imagePathList = p2;
        return;
    }

    public final void setLoop(boolean p1)
    {
        this.isLoop = p1;
        return;
    }

    public final void setOriginalHeight(float p1)
    {
        this.originalHeight = p1;
        return;
    }

    public final void setOriginalWidth(float p1)
    {
        this.originalWidth = p1;
        return;
    }

    public final void setOriginalX(float p1)
    {
        this.originalX = p1;
        return;
    }

    public final void setOriginalY(float p1)
    {
        this.originalY = p1;
        return;
    }

    public final void setSwitchInterval(long p1)
    {
        this.switchInterval = p1;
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
        p3.writeInt(this.isGif);
        p3.writeInt(this.isLoop);
        p3.writeStringList(this.imagePathList);
        p3.writeLong(this.switchInterval);
        p3.writeInt(this.isAutoSwitch);
        p3.writeFloat(this.originalWidth);
        p3.writeFloat(this.originalHeight);
        p3.writeFloat(this.originalX);
        p3.writeFloat(this.originalY);
        return;
    }
}
