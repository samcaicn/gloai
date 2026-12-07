package com.yunke.aioutbound.bean;
public final class TaskDetailTagBean implements java.io.Serializable {
    private final java.util.List tagList;
    private final String title;

    public TaskDetailTagBean(String p1, java.util.List p2)
    {
        p1.getClass();
        p2.getClass();
        this.title = p1;
        this.tagList = p2;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.TaskDetailTagBean copy$default(com.yunke.aioutbound.bean.TaskDetailTagBean p0, String p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.tagList;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.title;
    }

    public final java.util.List component2()
    {
        return this.tagList;
    }

    public final com.yunke.aioutbound.bean.TaskDetailTagBean copy(String p1, java.util.List p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.aioutbound.bean.TaskDetailTagBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.TaskDetailTagBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.aioutbound.bean.TaskDetailTagBean) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagList, ((com.yunke.aioutbound.bean.TaskDetailTagBean) p5).tagList)) {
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

    public final java.util.List getTagList()
    {
        return this.tagList;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        return (this.tagList.hashCode() + (this.title.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.title;
        String v3_1 = this.tagList;
        StringBuilder v1_1 = new StringBuilder("TaskDetailTagBean(title=");
        v1_1.append(v0_0);
        v1_1.append(", tagList=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
