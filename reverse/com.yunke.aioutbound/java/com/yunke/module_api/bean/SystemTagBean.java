package com.yunke.module_api.bean;
public final class SystemTagBean implements java.io.Serializable {
    private boolean isSelected;
    private final int tagCode;
    private final String tagName;
    private final String type;

    public SystemTagBean(int p1, String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        this.tagCode = p1;
        this.tagName = p2;
        this.type = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.SystemTagBean copy$default(com.yunke.module_api.bean.SystemTagBean p0, int p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.tagCode;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.tagName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.type;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.tagCode;
    }

    public final String component2()
    {
        return this.tagName;
    }

    public final String component3()
    {
        return this.type;
    }

    public final com.yunke.module_api.bean.SystemTagBean copy(int p1, String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        this = new com.yunke.module_api.bean.SystemTagBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SystemTagBean)) {
                if (this.tagCode == ((com.yunke.module_api.bean.SystemTagBean) p5).tagCode) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagName, ((com.yunke.module_api.bean.SystemTagBean) p5).tagName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.module_api.bean.SystemTagBean) p5).type)) {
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
            return 1;
        }
    }

    public final int getTagCode()
    {
        return this.tagCode;
    }

    public final String getTagName()
    {
        return this.tagName;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return (this.type.hashCode() + ax3.b((Integer.hashCode(this.tagCode) * 31), 31, this.tagName));
    }

    public final boolean isSelected()
    {
        return this.isSelected;
    }

    public final void setSelected(boolean p1)
    {
        this.isSelected = p1;
        return;
    }

    public String toString()
    {
        return ee.k(ax3.t("SystemTagBean(tagCode=", this.tagCode, ", tagName=", this.tagName, ", type="), this.type, ")");
    }
}
