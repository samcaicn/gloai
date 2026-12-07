package com.yunke.module_api.bean;
public final class ModelBean implements java.io.Serializable {
    private final long id;
    private boolean isSelected;
    private final String subject;

    public ModelBean(long p1, String p3)
    {
        p3.getClass();
        this.id = p1;
        this.subject = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.ModelBean copy$default(com.yunke.module_api.bean.ModelBean p0, long p1, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p3 = p0.subject;
        }
        return p0.copy(p1, p3);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.subject;
    }

    public final com.yunke.module_api.bean.ModelBean copy(long p1, String p3)
    {
        p3.getClass();
        this = new com.yunke.module_api.bean.ModelBean;
        this(p1, p3);
        return this;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.ModelBean)) {
                if (this.id == ((com.yunke.module_api.bean.ModelBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.subject, ((com.yunke.module_api.bean.ModelBean) p8).subject)) {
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

    public final long getId()
    {
        return this.id;
    }

    public final String getSubject()
    {
        return this.subject;
    }

    public int hashCode()
    {
        return (this.subject.hashCode() + (Long.hashCode(this.id) * 31));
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
        String v4_2 = s12.n(this.id, "ModelBean(id=", ", subject=", this.subject);
        v4_2.append(")");
        return v4_2.toString();
    }
}
