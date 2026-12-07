package com.yunke.rpa.business.scripts.aiimg.model;
public final class TextNetModel {
    private com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel element_position;
    private java.util.List parsed_content;

    public TextNetModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TextNetModel(com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parsed_content");
        this.element_position = p2;
        this.parsed_content = p3;
        return;
    }

    public synthetic TextNetModel(com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.rpa.business.scripts.aiimg.model.TextNetModel copy$default(com.yunke.rpa.business.scripts.aiimg.model.TextNetModel p0, com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.element_position;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.parsed_content;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel component1()
    {
        return this.element_position;
    }

    public final java.util.List component2()
    {
        return this.parsed_content;
    }

    public final com.yunke.rpa.business.scripts.aiimg.model.TextNetModel copy(com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parsed_content");
        com.yunke.rpa.business.scripts.aiimg.model.TextNetModel v0_1 = new com.yunke.rpa.business.scripts.aiimg.model.TextNetModel;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.business.scripts.aiimg.model.TextNetModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.element_position, ((com.yunke.rpa.business.scripts.aiimg.model.TextNetModel) p5).element_position)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.parsed_content, ((com.yunke.rpa.business.scripts.aiimg.model.TextNetModel) p5).parsed_content)) {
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
            return 1;
        }
    }

    public final com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel getElement_position()
    {
        return this.element_position;
    }

    public final java.util.List getParsed_content()
    {
        return this.parsed_content;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.element_position;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return (this.parsed_content.hashCode() + (v0_1 * 31));
    }

    public final void setElement_position(com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel p1)
    {
        this.element_position = p1;
        return;
    }

    public final void setParsed_content(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.parsed_content = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.element_position;
        String v3_1 = this.parsed_content;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("TextNetModel(element_position=");
        v1_1.append(v0_0);
        v1_1.append(", parsed_content=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
