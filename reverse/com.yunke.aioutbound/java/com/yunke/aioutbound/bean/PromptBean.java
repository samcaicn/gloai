package com.yunke.aioutbound.bean;
public final class PromptBean implements java.io.Serializable {
    private final String content;
    private final long dbId;
    private boolean isSelect;
    private final String name;

    public PromptBean(long p1, String p3, String p4, boolean p5)
    {
        p3.getClass();
        p4.getClass();
        this.dbId = p1;
        this.name = p3;
        this.content = p4;
        this.isSelect = p5;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.PromptBean copy$default(com.yunke.aioutbound.bean.PromptBean p6, long p7, String p9, String p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.dbId;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.name;
        }
        if ((p12 & 4) != 0) {
            p10 = p6.content;
        }
        if ((p12 & 8) != 0) {
            p11 = p6.isSelect;
        }
        return p6.copy(p7, p9, p10, p11);
    }

    public final long component1()
    {
        return this.dbId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.content;
    }

    public final boolean component4()
    {
        return this.isSelect;
    }

    public final com.yunke.aioutbound.bean.PromptBean copy(long p1, String p3, String p4, boolean p5)
    {
        p3.getClass();
        p4.getClass();
        return new com.yunke.aioutbound.bean.PromptBean(p1, p3, p4, p5);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aioutbound.bean.PromptBean)) {
                if (this.dbId == ((com.yunke.aioutbound.bean.PromptBean) p8).dbId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.aioutbound.bean.PromptBean) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.aioutbound.bean.PromptBean) p8).content)) {
                            if (this.isSelect == ((com.yunke.aioutbound.bean.PromptBean) p8).isSelect) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final long getDbId()
    {
        return this.dbId;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.isSelect) + ax3.b(ax3.b((Long.hashCode(this.dbId) * 31), 31, this.name), 31, this.content));
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public String toString()
    {
        String v3 = this.content;
        String v6_3 = this.isSelect;
        StringBuilder v0_1 = s12.n(this.dbId, "PromptBean(dbId=", ", name=", this.name);
        v0_1.append(", content=");
        v0_1.append(v3);
        v0_1.append(", isSelect=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
