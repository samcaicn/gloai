package com.yunke.aioutbound.bean;
public final class ScriptListBean implements java.io.Serializable {
    private final long id;
    private final java.util.List recordList;
    private final int status;
    private final java.util.List tagList;

    public ScriptListBean(long p1, java.util.List p3, java.util.List p4, int p5)
    {
        p3.getClass();
        this.id = p1;
        this.tagList = p3;
        this.recordList = p4;
        this.status = p5;
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.ScriptListBean copy$default(com.yunke.aioutbound.bean.ScriptListBean p6, long p7, java.util.List p9, java.util.List p10, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.id;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.tagList;
        }
        if ((p12 & 4) != 0) {
            p10 = p6.recordList;
        }
        if ((p12 & 8) != 0) {
            p11 = p6.status;
        }
        return p6.copy(p7, p9, p10, p11);
    }

    public final long component1()
    {
        return this.id;
    }

    public final java.util.List component2()
    {
        return this.tagList;
    }

    public final java.util.List component3()
    {
        return this.recordList;
    }

    public final int component4()
    {
        return this.status;
    }

    public final com.yunke.aioutbound.bean.ScriptListBean copy(long p1, java.util.List p3, java.util.List p4, int p5)
    {
        p3.getClass();
        return new com.yunke.aioutbound.bean.ScriptListBean(p1, p3, p4, p5);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aioutbound.bean.ScriptListBean)) {
                if (this.id == ((com.yunke.aioutbound.bean.ScriptListBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagList, ((com.yunke.aioutbound.bean.ScriptListBean) p8).tagList)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordList, ((com.yunke.aioutbound.bean.ScriptListBean) p8).recordList)) {
                            if (this.status == ((com.yunke.aioutbound.bean.ScriptListBean) p8).status) {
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

    public final long getId()
    {
        return this.id;
    }

    public final java.util.List getRecordList()
    {
        return this.recordList;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final java.util.List getTagList()
    {
        return this.tagList;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_5 = ax3.d(this.tagList, (Long.hashCode(this.id) * 31), 31);
        int v2_2 = this.recordList;
        if (v2_2 != 0) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        return (Integer.hashCode(this.status) + ((v0_5 + v2_0) * 31));
    }

    public String toString()
    {
        String v0_0 = this.id;
        java.util.List v2 = this.tagList;
        java.util.List v3 = this.recordList;
        String v6_3 = this.status;
        StringBuilder v4_1 = new StringBuilder("ScriptListBean(id=");
        v4_1.append(v0_0);
        v4_1.append(", tagList=");
        v4_1.append(v2);
        v4_1.append(", recordList=");
        v4_1.append(v3);
        v4_1.append(", status=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
