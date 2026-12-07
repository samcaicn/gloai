package com.yunke.api.live.model;
public final class StudioLayerConfig {
    private int backgroundColor;
    private String backgroundImagePath;
    private int canvasHeight;
    private int canvasWidth;
    private java.util.List components;
    private String templateId;
    private String templateName;

    public StudioLayerConfig()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public StudioLayerConfig(String p2, String p3, java.util.List p4, int p5, String p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "components");
        this.templateId = p2;
        this.templateName = p3;
        this.components = p4;
        this.backgroundColor = p5;
        this.backgroundImagePath = p6;
        this.canvasWidth = p7;
        this.canvasHeight = p8;
        return;
    }

    public synthetic StudioLayerConfig(String p2, String p3, java.util.List p4, int p5, String p6, int p7, int p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = 0;
        }
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = kotlin.collections.o.j();
        }
        if ((p9 & 8) != 0) {
            p5 = -16777216;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 1080;
        }
        if ((p9 & 64) != 0) {
            p8 = 1920;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.api.live.model.StudioLayerConfig copy$default(com.yunke.api.live.model.StudioLayerConfig p0, String p1, String p2, java.util.List p3, int p4, String p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.templateId;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.templateName;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.components;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.backgroundColor;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.backgroundImagePath;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.canvasWidth;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.canvasHeight;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.templateId;
    }

    public final String component2()
    {
        return this.templateName;
    }

    public final java.util.List component3()
    {
        return this.components;
    }

    public final int component4()
    {
        return this.backgroundColor;
    }

    public final String component5()
    {
        return this.backgroundImagePath;
    }

    public final int component6()
    {
        return this.canvasWidth;
    }

    public final int component7()
    {
        return this.canvasHeight;
    }

    public final com.yunke.api.live.model.StudioLayerConfig copy(String p9, String p10, java.util.List p11, int p12, String p13, int p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "components");
        return new com.yunke.api.live.model.StudioLayerConfig(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.StudioLayerConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.templateId, ((com.yunke.api.live.model.StudioLayerConfig) p5).templateId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.templateName, ((com.yunke.api.live.model.StudioLayerConfig) p5).templateName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.components, ((com.yunke.api.live.model.StudioLayerConfig) p5).components)) {
                            if (this.backgroundColor == ((com.yunke.api.live.model.StudioLayerConfig) p5).backgroundColor) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundImagePath, ((com.yunke.api.live.model.StudioLayerConfig) p5).backgroundImagePath)) {
                                    if (this.canvasWidth == ((com.yunke.api.live.model.StudioLayerConfig) p5).canvasWidth) {
                                        if (this.canvasHeight == ((com.yunke.api.live.model.StudioLayerConfig) p5).canvasHeight) {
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

    public final String getTemplateId()
    {
        return this.templateId;
    }

    public final String getTemplateName()
    {
        return this.templateName;
    }

    public int hashCode()
    {
        int v0_12;
        int v0_0 = this.templateId;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_12 = v0_0.hashCode();
        } else {
            v0_12 = 0;
        }
        String v2_0;
        int v0_13 = (v0_12 * 31);
        String v2_6 = this.templateName;
        if (v2_6 != null) {
            v2_0 = v2_6.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_6 = ((((((v0_13 + v2_0) * 31) + this.components.hashCode()) * 31) + Integer.hashCode(this.backgroundColor)) * 31);
        String v2_5 = this.backgroundImagePath;
        if (v2_5 != null) {
            v1_0 = v2_5.hashCode();
        }
        return (((((v0_6 + v1_0) * 31) + Integer.hashCode(this.canvasWidth)) * 31) + Integer.hashCode(this.canvasHeight));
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

    public final void setTemplateId(String p1)
    {
        this.templateId = p1;
        return;
    }

    public final void setTemplateName(String p1)
    {
        this.templateName = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.templateId;
        String v1 = this.templateName;
        java.util.List v2 = this.components;
        int v3 = this.backgroundColor;
        String v4 = this.backgroundImagePath;
        int v5 = this.canvasWidth;
        String v8_3 = this.canvasHeight;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("StudioLayerConfig(templateId=");
        v6_1.append(v0_0);
        v6_1.append(", templateName=");
        v6_1.append(v1);
        v6_1.append(", components=");
        v6_1.append(v2);
        v6_1.append(", backgroundColor=");
        v6_1.append(v3);
        v6_1.append(", backgroundImagePath=");
        v6_1.append(v4);
        v6_1.append(", canvasWidth=");
        v6_1.append(v5);
        v6_1.append(", canvasHeight=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
