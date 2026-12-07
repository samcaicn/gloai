package com.yunke.home.model.vo;
public final class MaterialPlatformItem {
    private final int color;
    private int downloadProgress;
    private int icon;
    private com.yunke.home.view.MaterialState state;

    public MaterialPlatformItem(com.yunke.home.view.MaterialState p2, int p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        this.state = p2;
        this.downloadProgress = p3;
        this.icon = p4;
        this.color = p5;
        return;
    }

    public synthetic MaterialPlatformItem(com.yunke.home.view.MaterialState p1, int p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = com.yunke.home.view.MaterialState.INIT;
        }
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.MaterialPlatformItem copy$default(com.yunke.home.model.vo.MaterialPlatformItem p0, com.yunke.home.view.MaterialState p1, int p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.state;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.downloadProgress;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.icon;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.color;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final com.yunke.home.view.MaterialState component1()
    {
        return this.state;
    }

    public final int component2()
    {
        return this.downloadProgress;
    }

    public final int component3()
    {
        return this.icon;
    }

    public final int component4()
    {
        return this.color;
    }

    public final com.yunke.home.model.vo.MaterialPlatformItem copy(com.yunke.home.view.MaterialState p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "state");
        com.yunke.home.model.vo.MaterialPlatformItem v0_1 = new com.yunke.home.model.vo.MaterialPlatformItem;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.MaterialPlatformItem)) {
                if (this.state == ((com.yunke.home.model.vo.MaterialPlatformItem) p5).state) {
                    if (this.downloadProgress == ((com.yunke.home.model.vo.MaterialPlatformItem) p5).downloadProgress) {
                        if (this.icon == ((com.yunke.home.model.vo.MaterialPlatformItem) p5).icon) {
                            if (this.color == ((com.yunke.home.model.vo.MaterialPlatformItem) p5).color) {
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

    public final int getColor()
    {
        return this.color;
    }

    public final int getDownloadProgress()
    {
        return this.downloadProgress;
    }

    public final int getIcon()
    {
        return this.icon;
    }

    public final com.yunke.home.view.MaterialState getState()
    {
        return this.state;
    }

    public int hashCode()
    {
        return ((((((this.state.hashCode() * 31) + Integer.hashCode(this.downloadProgress)) * 31) + Integer.hashCode(this.icon)) * 31) + Integer.hashCode(this.color));
    }

    public final void setDownloadProgress(int p1)
    {
        this.downloadProgress = p1;
        return;
    }

    public final void setIcon(int p1)
    {
        this.icon = p1;
        return;
    }

    public final void setState(com.yunke.home.view.MaterialState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.state = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.state;
        int v1 = this.downloadProgress;
        int v2 = this.icon;
        String v5_3 = this.color;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("MaterialPlatformItem(state=");
        v3_1.append(v0_0);
        v3_1.append(", downloadProgress=");
        v3_1.append(v1);
        v3_1.append(", icon=");
        v3_1.append(v2);
        v3_1.append(", color=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
