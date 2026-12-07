package com.yunke.repository.model;
public final class GetAiFileDetails {
    private String pk;
    private String source;
    private String text;
    private String text_order;

    public GetAiFileDetails()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public GetAiFileDetails(String p1, String p2, String p3, String p4)
    {
        this.pk = p1;
        this.text = p2;
        this.source = p3;
        this.text_order = p4;
        return;
    }

    public synthetic GetAiFileDetails(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.GetAiFileDetails copy$default(com.yunke.repository.model.GetAiFileDetails p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.pk;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.text;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.source;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.text_order;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.pk;
    }

    public final String component2()
    {
        return this.text;
    }

    public final String component3()
    {
        return this.source;
    }

    public final String component4()
    {
        return this.text_order;
    }

    public final com.yunke.repository.model.GetAiFileDetails copy(String p2, String p3, String p4, String p5)
    {
        return new com.yunke.repository.model.GetAiFileDetails(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.GetAiFileDetails)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pk, ((com.yunke.repository.model.GetAiFileDetails) p5).pk)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.repository.model.GetAiFileDetails) p5).text)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.repository.model.GetAiFileDetails) p5).source)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.text_order, ((com.yunke.repository.model.GetAiFileDetails) p5).text_order)) {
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

    public final String getPk()
    {
        return this.pk;
    }

    public final String getSource()
    {
        return this.source;
    }

    public final String getText()
    {
        return this.text;
    }

    public final String getText_order()
    {
        return this.text_order;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.pk;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        String v2_0;
        int v0_7 = (v0_6 * 31);
        String v2_4 = this.text;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        String v2_1 = this.source;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.text_order;
        if (v2_3 != null) {
            v1 = v2_3.hashCode();
        }
        return (v0_4 + v1);
    }

    public final void setPk(String p1)
    {
        this.pk = p1;
        return;
    }

    public final void setSource(String p1)
    {
        this.source = p1;
        return;
    }

    public final void setText(String p1)
    {
        this.text = p1;
        return;
    }

    public final void setText_order(String p1)
    {
        this.text_order = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.pk;
        String v1 = this.text;
        String v2 = this.source;
        String v3 = this.text_order;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("GetAiFileDetails(pk=");
        v4_1.append(v0_0);
        v4_1.append(", text=");
        v4_1.append(v1);
        v4_1.append(", source=");
        v4_1.append(v2);
        v4_1.append(", text_order=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
