package com.yunke.home.model.vo;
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

    public static synthetic com.yunke.home.model.vo.GetAiFileDetails copy$default(com.yunke.home.model.vo.GetAiFileDetails p0, String p1, String p2, String p3, String p4, int p5, Object p6)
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

    public final com.yunke.home.model.vo.GetAiFileDetails copy(String p1, String p2, String p3, String p4)
    {
        this = new com.yunke.home.model.vo.GetAiFileDetails;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.GetAiFileDetails)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pk, ((com.yunke.home.model.vo.GetAiFileDetails) p5).pk)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.home.model.vo.GetAiFileDetails) p5).text)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.vo.GetAiFileDetails) p5).source)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.text_order, ((com.yunke.home.model.vo.GetAiFileDetails) p5).text_order)) {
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
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.text;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.source;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.text_order;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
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
        String v5_3 = this.text_order;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("GetAiFileDetails(pk=");
        v3_1.append(v0_0);
        v3_1.append(", text=");
        v3_1.append(v1);
        v3_1.append(", source=");
        v3_1.append(v2);
        v3_1.append(", text_order=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
