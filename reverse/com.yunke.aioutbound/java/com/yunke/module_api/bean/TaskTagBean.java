package com.yunke.module_api.bean;
public final class TaskTagBean implements java.io.Serializable {
    private final String tagCode;
    private final String tagDescription;
    private final String tagName;

    public TaskTagBean(String p1, String p2, String p3)
    {
        s12.t(p1, p2, p3);
        this.tagCode = p1;
        this.tagName = p2;
        this.tagDescription = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.TaskTagBean copy$default(com.yunke.module_api.bean.TaskTagBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.tagCode;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.tagName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.tagDescription;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.tagCode;
    }

    public final String component2()
    {
        return this.tagName;
    }

    public final String component3()
    {
        return this.tagDescription;
    }

    public final com.yunke.module_api.bean.TaskTagBean copy(String p1, String p2, String p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        this = new com.yunke.module_api.bean.TaskTagBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TaskTagBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagCode, ((com.yunke.module_api.bean.TaskTagBean) p5).tagCode)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagName, ((com.yunke.module_api.bean.TaskTagBean) p5).tagName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagDescription, ((com.yunke.module_api.bean.TaskTagBean) p5).tagDescription)) {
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

    public final String getTagCode()
    {
        return this.tagCode;
    }

    public final String getTagDescription()
    {
        return this.tagDescription;
    }

    public final String getTagName()
    {
        return this.tagName;
    }

    public int hashCode()
    {
        return (this.tagDescription.hashCode() + ax3.b((this.tagCode.hashCode() * 31), 31, this.tagName));
    }

    public String toString()
    {
        return ee.k(qq0.m("TaskTagBean(tagCode=", this.tagCode, ", tagName=", this.tagName, ", tagDescription="), this.tagDescription, ")");
    }
}
