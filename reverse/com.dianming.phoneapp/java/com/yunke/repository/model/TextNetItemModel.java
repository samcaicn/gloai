package com.yunke.repository.model;
public final class TextNetItemModel {
    private java.util.List bbox;
    private String content;
    private boolean interactivity;
    private String type;

    public TextNetItemModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public TextNetItemModel(String p2, String p3, boolean p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "bbox");
        this.type = p2;
        this.content = p3;
        this.interactivity = p4;
        this.bbox = p5;
        return;
    }

    public synthetic TextNetItemModel(String p2, String p3, boolean p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.TextNetItemModel copy$default(com.yunke.repository.model.TextNetItemModel p0, String p1, String p2, boolean p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.content;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.interactivity;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.bbox;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.content;
    }

    public final boolean component3()
    {
        return this.interactivity;
    }

    public final java.util.List component4()
    {
        return this.bbox;
    }

    public final com.yunke.repository.model.TextNetItemModel copy(String p2, String p3, boolean p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "bbox");
        return new com.yunke.repository.model.TextNetItemModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TextNetItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.TextNetItemModel) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.model.TextNetItemModel) p5).content)) {
                        if (this.interactivity == ((com.yunke.repository.model.TextNetItemModel) p5).interactivity) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.bbox, ((com.yunke.repository.model.TextNetItemModel) p5).bbox)) {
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

    public final java.util.List getBbox()
    {
        return this.bbox;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final boolean getInteractivity()
    {
        return this.interactivity;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_6 = ((this.type.hashCode() * 31) + this.content.hashCode());
        int v1_0 = this.interactivity;
        if (v1_0 != 0) {
            v1_0 = 1;
        }
        return ((((v0_6 * 31) + v1_0) * 31) + this.bbox.hashCode());
    }

    public final void setBbox(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.bbox = p2;
        return;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setInteractivity(boolean p1)
    {
        this.interactivity = p1;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.type;
        String v1 = this.content;
        boolean v2 = this.interactivity;
        java.util.List v3 = this.bbox;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("TextNetItemModel(type=");
        v4_1.append(v0_0);
        v4_1.append(", content=");
        v4_1.append(v1);
        v4_1.append(", interactivity=");
        v4_1.append(v2);
        v4_1.append(", bbox=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
