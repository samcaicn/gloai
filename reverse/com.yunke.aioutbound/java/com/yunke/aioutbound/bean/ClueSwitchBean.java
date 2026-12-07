package com.yunke.aioutbound.bean;
public final class ClueSwitchBean implements java.io.Serializable {
    public static final com.yunke.aioutbound.bean.ClueSwitchBean$Companion Companion = None;
    private static final long serialVersionUID = 1;
    private final int clueType;
    private boolean isNoAllocateAllowed;
    private int seasType;
    private String text;
    private final String title;

    static ClueSwitchBean()
    {
        com.yunke.aioutbound.bean.ClueSwitchBean.Companion = new com.yunke.aioutbound.bean.ClueSwitchBean$Companion(0);
        return;
    }

    public ClueSwitchBean(String p1, int p2)
    {
        p1.getClass();
        this.title = p1;
        this.clueType = p2;
        this.seasType = com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES.getType();
        this.text = "";
        this.isNoAllocateAllowed = 1;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.ClueSwitchBean copy$default(com.yunke.aioutbound.bean.ClueSwitchBean p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.clueType;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final int component2()
    {
        return this.clueType;
    }

    public final com.yunke.aioutbound.bean.ClueSwitchBean copy(String p1, int p2)
    {
        p1.getClass();
        this = new com.yunke.aioutbound.bean.ClueSwitchBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.ClueSwitchBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.aioutbound.bean.ClueSwitchBean) p5).title)) {
                    if (this.clueType == ((com.yunke.aioutbound.bean.ClueSwitchBean) p5).clueType) {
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

    public final int getClueType()
    {
        return this.clueType;
    }

    public final int getSeasType()
    {
        return this.seasType;
    }

    public final String getText()
    {
        return this.text;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.clueType) + (this.title.hashCode() * 31));
    }

    public final boolean isNoAllocateAllowed()
    {
        return this.isNoAllocateAllowed;
    }

    public final void setNoAllocateAllowed(boolean p1)
    {
        this.isNoAllocateAllowed = p1;
        return;
    }

    public final void setSeasType(int p1)
    {
        this.seasType = p1;
        return;
    }

    public final void setText(String p1)
    {
        p1.getClass();
        this.text = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.title;
        String v3_1 = this.clueType;
        StringBuilder v1_1 = new StringBuilder("ClueSwitchBean(title=");
        v1_1.append(v0_0);
        v1_1.append(", clueType=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
