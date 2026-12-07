package com.yunke.api.studio.model;
public final class StudioTemplate {
    private int backgroundColor;
    private String backgroundImagePath;
    private int canvasHeight;
    private int canvasWidth;
    private java.util.List components;
    private long createTime;
    private final String id;
    private boolean isSystemTemplate;
    private String name;
    private String thumbnailPath;
    private long updateTime;

    public StudioTemplate(String p2, String p3, String p4, java.util.List p5, int p6, String p7, int p8, int p9, long p10, long p12, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "components");
        this.id = p2;
        this.name = p3;
        this.thumbnailPath = p4;
        this.components = p5;
        this.backgroundColor = p6;
        this.backgroundImagePath = p7;
        this.canvasWidth = p8;
        this.canvasHeight = p9;
        this.createTime = p10;
        this.updateTime = p12;
        this.isSystemTemplate = p14;
        return;
    }

    public synthetic StudioTemplate(String p18, String p19, String p20, java.util.List p21, int p22, String p23, int p24, int p25, long p26, long p28, boolean p30, int p31, kotlin.jvm.internal.DefaultConstructorMarker p32)
    {
        String v6;
        if ((p31 & 4) == 0) {
            v6 = p20;
        } else {
            v6 = 0;
        }
        java.util.List v7;
        if ((p31 & 8) == 0) {
            v7 = p21;
        } else {
            v7 = kotlin.collections.o.j();
        }
        int v8;
        if ((p31 & 16) == 0) {
            v8 = p22;
        } else {
            v8 = -16777216;
        }
        String v9;
        if ((p31 & 32) == 0) {
            v9 = p23;
        } else {
            v9 = 0;
        }
        int v10;
        if ((p31 & 64) == 0) {
            v10 = p24;
        } else {
            v10 = 1080;
        }
        int v11;
        if ((p31 & 128) == 0) {
            v11 = p25;
        } else {
            v11 = 1920;
        }
        long v12;
        if ((p31 & 256) == 0) {
            v12 = p26;
        } else {
            v12 = System.currentTimeMillis();
        }
        long v14;
        if ((p31 & 512) == 0) {
            v14 = p28;
        } else {
            v14 = System.currentTimeMillis();
        }
        boolean v16;
        if ((p31 & 1024) == 0) {
            v16 = p30;
        } else {
            v16 = 0;
        }
        this(p18, p19, v6, v7, v8, v9, v10, v11, v12, v14, v16);
        return;
    }

    public static synthetic com.yunke.api.studio.model.StudioTemplate copy$default(com.yunke.api.studio.model.StudioTemplate p12, String p13, String p14, String p15, java.util.List p16, int p17, String p18, int p19, int p20, long p21, long p23, boolean p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.id;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.name;
        }
        String v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.thumbnailPath;
        }
        java.util.List v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.components;
        }
        int v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.backgroundColor;
        }
        String v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.backgroundImagePath;
        }
        int v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.canvasWidth;
        }
        int v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.canvasHeight;
        }
        long v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.createTime;
        }
        long v10_1;
        if ((p26 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.updateTime;
        }
        if ((p26 & 1024) == 0) {
            p27 = p25;
        } else {
            p27 = p12.isSystemTemplate;
        }
        return p12.copy(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v10_1, p27);
    }

    public final String component1()
    {
        return this.id;
    }

    public final long component10()
    {
        return this.updateTime;
    }

    public final boolean component11()
    {
        return this.isSystemTemplate;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.thumbnailPath;
    }

    public final java.util.List component4()
    {
        return this.components;
    }

    public final int component5()
    {
        return this.backgroundColor;
    }

    public final String component6()
    {
        return this.backgroundImagePath;
    }

    public final int component7()
    {
        return this.canvasWidth;
    }

    public final int component8()
    {
        return this.canvasHeight;
    }

    public final long component9()
    {
        return this.createTime;
    }

    public final com.yunke.api.studio.model.StudioTemplate copy(String p15, String p16, String p17, java.util.List p18, int p19, String p20, int p21, int p22, long p23, long p25, boolean p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "components");
        return new com.yunke.api.studio.model.StudioTemplate(p15, p16, p17, p18, p19, p20, p21, p22, p23, p25, p27);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.studio.model.StudioTemplate)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.studio.model.StudioTemplate) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.studio.model.StudioTemplate) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thumbnailPath, ((com.yunke.api.studio.model.StudioTemplate) p8).thumbnailPath)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.components, ((com.yunke.api.studio.model.StudioTemplate) p8).components)) {
                                if (this.backgroundColor == ((com.yunke.api.studio.model.StudioTemplate) p8).backgroundColor) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundImagePath, ((com.yunke.api.studio.model.StudioTemplate) p8).backgroundImagePath)) {
                                        if (this.canvasWidth == ((com.yunke.api.studio.model.StudioTemplate) p8).canvasWidth) {
                                            if (this.canvasHeight == ((com.yunke.api.studio.model.StudioTemplate) p8).canvasHeight) {
                                                if (this.createTime == ((com.yunke.api.studio.model.StudioTemplate) p8).createTime) {
                                                    if (this.updateTime == ((com.yunke.api.studio.model.StudioTemplate) p8).updateTime) {
                                                        if (this.isSystemTemplate == ((com.yunke.api.studio.model.StudioTemplate) p8).isSystemTemplate) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getBackgroundColor()
    {
        return this.backgroundColor;
    }

    public final String getBackgroundImagePath()
    {
        return this.backgroundImagePath;
    }

    public final int getCanvasHeight()
    {
        return this.canvasHeight;
    }

    public final int getCanvasWidth()
    {
        return this.canvasWidth;
    }

    public final java.util.List getComponents()
    {
        return this.components;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getThumbnailPath()
    {
        return this.thumbnailPath;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_21 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        int v1_16 = this.thumbnailPath;
        int v2 = 0;
        if (v1_16 != 0) {
            v1_0 = v1_16.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_7 = ((((((v0_21 + v1_0) * 31) + this.components.hashCode()) * 31) + Integer.hashCode(this.backgroundColor)) * 31);
        int v1_5 = this.backgroundImagePath;
        if (v1_5 != 0) {
            v2 = v1_5.hashCode();
        }
        return (((((((((((v0_7 + v2) * 31) + Integer.hashCode(this.canvasWidth)) * 31) + Integer.hashCode(this.canvasHeight)) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.updateTime)) * 31) + Boolean.hashCode(this.isSystemTemplate));
    }

    public final boolean isSystemTemplate()
    {
        return this.isSystemTemplate;
    }

    public final void setBackgroundColor(int p1)
    {
        this.backgroundColor = p1;
        return;
    }

    public final void setBackgroundImagePath(String p1)
    {
        this.backgroundImagePath = p1;
        return;
    }

    public final void setCanvasHeight(int p1)
    {
        this.canvasHeight = p1;
        return;
    }

    public final void setCanvasWidth(int p1)
    {
        this.canvasWidth = p1;
        return;
    }

    public final void setComponents(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.components = p2;
        return;
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setSystemTemplate(boolean p1)
    {
        this.isSystemTemplate = p1;
        return;
    }

    public final void setThumbnailPath(String p1)
    {
        this.thumbnailPath = p1;
        return;
    }

    public final void setUpdateTime(long p1)
    {
        this.updateTime = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.thumbnailPath;
        java.util.List v3 = this.components;
        int v4 = this.backgroundColor;
        String v5 = this.backgroundImagePath;
        int v6 = this.canvasWidth;
        int v7 = this.canvasHeight;
        long v8 = this.createTime;
        long v10 = this.updateTime;
        String v14_1 = this.isSystemTemplate;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("StudioTemplate(id=");
        v12_1.append(v0_0);
        v12_1.append(", name=");
        v12_1.append(v1);
        v12_1.append(", thumbnailPath=");
        v12_1.append(v2);
        v12_1.append(", components=");
        v12_1.append(v3);
        v12_1.append(", backgroundColor=");
        v12_1.append(v4);
        v12_1.append(", backgroundImagePath=");
        v12_1.append(v5);
        v12_1.append(", canvasWidth=");
        v12_1.append(v6);
        v12_1.append(", canvasHeight=");
        v12_1.append(v7);
        v12_1.append(", createTime=");
        v12_1.append(v8);
        v12_1.append(", updateTime=");
        v12_1.append(v10);
        v12_1.append(", isSystemTemplate=");
        v12_1.append(v14_1);
        v12_1.append(")");
        return v12_1.toString();
    }
}
