package com.yunke.module_api.bean;
public final class TaskDetailPageBean {
    private final int count;
    private final int customerSource;
    private final java.util.List data;
    private final String id;
    private final int pageNum;
    private final int pages;
    private final int subTaskTotal;

    public TaskDetailPageBean(int p1, String p2, java.util.List p3, int p4, int p5, int p6, int p7)
    {
        p2.getClass();
        p3.getClass();
        this.customerSource = p1;
        this.id = p2;
        this.data = p3;
        this.subTaskTotal = p4;
        this.count = p5;
        this.pages = p6;
        this.pageNum = p7;
        return;
    }

    public synthetic TaskDetailPageBean(int p9, String p10, java.util.List p11, int p12, int p13, int p14, int p15, int p16, kotlin.jvm.internal.DefaultConstructorMarker p17)
    {
        if ((p16 & 8) != 0) {
            p12 = 0;
        }
        this(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TaskDetailPageBean copy$default(com.yunke.module_api.bean.TaskDetailPageBean p0, int p1, String p2, java.util.List p3, int p4, int p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.customerSource;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.data;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.subTaskTotal;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.count;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.pages;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.pageNum;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final int component1()
    {
        return this.customerSource;
    }

    public final String component2()
    {
        return this.id;
    }

    public final java.util.List component3()
    {
        return this.data;
    }

    public final int component4()
    {
        return this.subTaskTotal;
    }

    public final int component5()
    {
        return this.count;
    }

    public final int component6()
    {
        return this.pages;
    }

    public final int component7()
    {
        return this.pageNum;
    }

    public final com.yunke.module_api.bean.TaskDetailPageBean copy(int p1, String p2, java.util.List p3, int p4, int p5, int p6, int p7)
    {
        p2.getClass();
        p3.getClass();
        return new com.yunke.module_api.bean.TaskDetailPageBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TaskDetailPageBean)) {
                if (this.customerSource == ((com.yunke.module_api.bean.TaskDetailPageBean) p5).customerSource) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.TaskDetailPageBean) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.module_api.bean.TaskDetailPageBean) p5).data)) {
                            if (this.subTaskTotal == ((com.yunke.module_api.bean.TaskDetailPageBean) p5).subTaskTotal) {
                                if (this.count == ((com.yunke.module_api.bean.TaskDetailPageBean) p5).count) {
                                    if (this.pages == ((com.yunke.module_api.bean.TaskDetailPageBean) p5).pages) {
                                        if (this.pageNum == ((com.yunke.module_api.bean.TaskDetailPageBean) p5).pageNum) {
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

    public final int getCustomerSource()
    {
        return this.customerSource;
    }

    public final java.util.List getData()
    {
        return this.data;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPages()
    {
        return this.pages;
    }

    public final int getSubTaskTotal()
    {
        return this.subTaskTotal;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.pageNum) + s12.c(this.pages, s12.c(this.count, s12.c(this.subTaskTotal, ax3.d(this.data, ax3.b((Integer.hashCode(this.customerSource) * 31), 31, this.id), 31), 31), 31), 31));
    }

    public String toString()
    {
        String v2_1 = this.data;
        int v3 = this.subTaskTotal;
        int v4 = this.count;
        int v5 = this.pages;
        String v9_2 = this.pageNum;
        StringBuilder v0_1 = ax3.t("TaskDetailPageBean(customerSource=", this.customerSource, ", id=", this.id, ", data=");
        v0_1.append(v2_1);
        v0_1.append(", subTaskTotal=");
        v0_1.append(v3);
        v0_1.append(", count=");
        ax3.B(v0_1, v4, ", pages=", v5, ", pageNum=");
        return ee.j(v0_1, v9_2, ")");
    }
}
