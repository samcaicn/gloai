package com.yunke.common.net.entity;
public final class TaskStatPageEntity implements x2.b {
    private int count;
    private java.util.List list;
    private int pages;

    public TaskStatPageEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TaskStatPageEntity(java.util.List p1, int p2, int p3)
    {
        this.list = p1;
        this.count = p2;
        this.pages = p3;
        return;
    }

    public synthetic TaskStatPageEntity(java.util.List p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TaskStatPageEntity copy$default(com.yunke.common.net.entity.TaskStatPageEntity p0, java.util.List p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.list;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.count;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.pages;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.list;
    }

    public final int component2()
    {
        return this.count;
    }

    public final int component3()
    {
        return this.pages;
    }

    public final com.yunke.common.net.entity.TaskStatPageEntity copy(java.util.List p2, int p3, int p4)
    {
        return new com.yunke.common.net.entity.TaskStatPageEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TaskStatPageEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.list, ((com.yunke.common.net.entity.TaskStatPageEntity) p5).list)) {
                    if (this.count == ((com.yunke.common.net.entity.TaskStatPageEntity) p5).count) {
                        if (this.pages == ((com.yunke.common.net.entity.TaskStatPageEntity) p5).pages) {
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

    public final int getCount()
    {
        return this.count;
    }

    public final java.util.List getList()
    {
        return this.list;
    }

    public final int getPages()
    {
        return this.pages;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.list;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        return ((((v0_3 * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.pages));
    }

    public final void setCount(int p1)
    {
        this.count = p1;
        return;
    }

    public final void setList(java.util.List p1)
    {
        this.list = p1;
        return;
    }

    public final void setPages(int p1)
    {
        this.pages = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TaskStatPageEntity(list=");
        v0_1.append(this.list);
        v0_1.append(", count=");
        v0_1.append(this.count);
        v0_1.append(", pages=");
        v0_1.append(this.pages);
        v0_1.append(41);
        return v0_1.toString();
    }
}
