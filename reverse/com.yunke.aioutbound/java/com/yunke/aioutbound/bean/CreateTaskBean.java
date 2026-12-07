package com.yunke.aioutbound.bean;
public final class CreateTaskBean implements java.io.Serializable {
    private String content;
    private final boolean isEditText;
    private final boolean isMust;
    private final int max;
    private String phone;
    private final String title;

    public CreateTaskBean(String p1, String p2, boolean p3, boolean p4, int p5)
    {
        p1.getClass();
        p2.getClass();
        this.title = p1;
        this.content = p2;
        this.isEditText = p3;
        this.isMust = p4;
        this.max = p5;
        this.phone = "";
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.CreateTaskBean copy$default(com.yunke.aioutbound.bean.CreateTaskBean p0, String p1, String p2, boolean p3, boolean p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.content;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.isEditText;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.isMust;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.max;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.content;
    }

    public final boolean component3()
    {
        return this.isEditText;
    }

    public final boolean component4()
    {
        return this.isMust;
    }

    public final int component5()
    {
        return this.max;
    }

    public final com.yunke.aioutbound.bean.CreateTaskBean copy(String p1, String p2, boolean p3, boolean p4, int p5)
    {
        p1.getClass();
        p2.getClass();
        return new com.yunke.aioutbound.bean.CreateTaskBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.CreateTaskBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.aioutbound.bean.CreateTaskBean) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.aioutbound.bean.CreateTaskBean) p5).content)) {
                        if (this.isEditText == ((com.yunke.aioutbound.bean.CreateTaskBean) p5).isEditText) {
                            if (this.isMust == ((com.yunke.aioutbound.bean.CreateTaskBean) p5).isMust) {
                                if (this.max == ((com.yunke.aioutbound.bean.CreateTaskBean) p5).max) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final int getMax()
    {
        return this.max;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.max) + qq0.c(qq0.c(ax3.b((this.title.hashCode() * 31), 31, this.content), 31, this.isEditText), 31, this.isMust));
    }

    public final boolean isEditText()
    {
        return this.isEditText;
    }

    public final boolean isMust()
    {
        return this.isMust;
    }

    public final void setContent(String p1)
    {
        p1.getClass();
        this.content = p1;
        return;
    }

    public final void setPhone(String p1)
    {
        p1.getClass();
        this.phone = p1;
        return;
    }

    public String toString()
    {
        boolean v2 = this.isEditText;
        boolean v3 = this.isMust;
        String v7_2 = this.max;
        StringBuilder v0_1 = qq0.m("CreateTaskBean(title=", this.title, ", content=", this.content, ", isEditText=");
        qq0.z(v0_1, v2, ", isMust=", v3, ", max=");
        return ee.j(v0_1, v7_2, ")");
    }
}
