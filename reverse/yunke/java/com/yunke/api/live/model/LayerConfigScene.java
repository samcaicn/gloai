package com.yunke.api.live.model;
public final class LayerConfigScene implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final int canvasHeight;
    private final int canvasWidth;
    private int duration;
    private final java.util.List list;

    static LayerConfigScene()
    {
        com.yunke.api.live.model.LayerConfigScene.CREATOR = new com.yunke.api.live.model.LayerConfigScene$Creator();
        return;
    }

    public LayerConfigScene(java.util.List p2, int p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.list = p2;
        this.canvasWidth = p3;
        this.canvasHeight = p4;
        this.duration = p5;
        return;
    }

    public synthetic LayerConfigScene(java.util.List p1, int p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.api.live.model.LayerConfigScene copy$default(com.yunke.api.live.model.LayerConfigScene p0, java.util.List p1, int p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.canvasWidth;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.canvasHeight;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.duration;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final int component2()
    {
        return this.canvasWidth;
    }

    public final int component3()
    {
        return this.canvasHeight;
    }

    public final int component4()
    {
        return this.duration;
    }

    public final com.yunke.api.live.model.LayerConfigScene copy(java.util.List p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "list");
        com.yunke.api.live.model.LayerConfigScene v0_1 = new com.yunke.api.live.model.LayerConfigScene;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LayerConfigScene)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.api.live.model.LayerConfigScene) p5).list)) {
                    if (this.canvasWidth == ((com.yunke.api.live.model.LayerConfigScene) p5).canvasWidth) {
                        if (this.canvasHeight == ((com.yunke.api.live.model.LayerConfigScene) p5).canvasHeight) {
                            if (this.duration == ((com.yunke.api.live.model.LayerConfigScene) p5).duration) {
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getCanvasHeight()
    {
        return this.canvasHeight;
    }

    public final int getCanvasWidth()
    {
        return this.canvasWidth;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public int hashCode()
    {
        return ((((((this.list.hashCode() * 31) + Integer.hashCode(this.canvasWidth)) * 31) + Integer.hashCode(this.canvasHeight)) * 31) + Integer.hashCode(this.duration));
    }

    public final void setDuration(int p1)
    {
        this.duration = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.list;
        int v1 = this.canvasWidth;
        int v2 = this.canvasHeight;
        String v5_3 = this.duration;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("LayerConfigScene(list=");
        v3_1.append(v0_0);
        v3_1.append(", canvasWidth=");
        v3_1.append(v1);
        v3_1.append(", canvasHeight=");
        v3_1.append(v2);
        v3_1.append(", duration=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        java.util.Iterator v0_1 = this.list;
        p3.writeInt(v0_1.size());
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.api.live.model.LayerConfigInfo) v0_2.next()).writeToParcel(p3, p4);
        }
        p3.writeInt(this.canvasWidth);
        p3.writeInt(this.canvasHeight);
        p3.writeInt(this.duration);
        return;
    }
}
