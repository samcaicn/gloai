package com.yunke.repository.model;
public final class TextNetModel {
    private com.yunke.repository.model.TextNetItemModel element_position;
    private java.util.List parsed_content;

    public TextNetModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TextNetModel(com.yunke.repository.model.TextNetItemModel p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parsed_content");
        this.element_position = p2;
        this.parsed_content = p3;
        return;
    }

    public synthetic TextNetModel(com.yunke.repository.model.TextNetItemModel p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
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

    public static synthetic com.yunke.repository.model.TextNetModel copy$default(com.yunke.repository.model.TextNetModel p0, com.yunke.repository.model.TextNetItemModel p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.element_position;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.parsed_content;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.repository.model.TextNetItemModel component1()
    {
        return this.element_position;
    }

    public final java.util.List component2()
    {
        return this.parsed_content;
    }

    public final com.yunke.repository.model.TextNetModel copy(com.yunke.repository.model.TextNetItemModel p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parsed_content");
        return new com.yunke.repository.model.TextNetModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TextNetModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.element_position, ((com.yunke.repository.model.TextNetModel) p5).element_position)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.parsed_content, ((com.yunke.repository.model.TextNetModel) p5).parsed_content)) {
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

    public final com.yunke.repository.model.TextNetItemModel getElement_position()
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
        return ((v0_1 * 31) + this.parsed_content.hashCode());
    }

    public final void setElement_position(com.yunke.repository.model.TextNetItemModel p1)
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
        java.util.List v1 = this.parsed_content;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("TextNetModel(element_position=");
        v2_1.append(v0_0);
        v2_1.append(", parsed_content=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
