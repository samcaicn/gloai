package com.yunke.module_api.bean;
public final class CallRecordResultBean implements java.io.Serializable {
    private final java.util.List callRecordlist;
    private final int dataCount;
    private final int totalPage;

    public CallRecordResultBean(java.util.List p1, int p2, int p3)
    {
        this.callRecordlist = p1;
        this.dataCount = p2;
        this.totalPage = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallRecordResultBean copy$default(com.yunke.module_api.bean.CallRecordResultBean p0, java.util.List p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.callRecordlist;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.dataCount;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.totalPage;
        }
        return p0.copy(p1, p2, p3);
    }

    public final java.util.List component1()
    {
        return this.callRecordlist;
    }

    public final int component2()
    {
        return this.dataCount;
    }

    public final int component3()
    {
        return this.totalPage;
    }

    public final com.yunke.module_api.bean.CallRecordResultBean copy(java.util.List p1, int p2, int p3)
    {
        this = new com.yunke.module_api.bean.CallRecordResultBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CallRecordResultBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callRecordlist, ((com.yunke.module_api.bean.CallRecordResultBean) p5).callRecordlist)) {
                    if (this.dataCount == ((com.yunke.module_api.bean.CallRecordResultBean) p5).dataCount) {
                        if (this.totalPage == ((com.yunke.module_api.bean.CallRecordResultBean) p5).totalPage) {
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

    public final java.util.List getCallRecordlist()
    {
        return this.callRecordlist;
    }

    public final int getDataCount()
    {
        return this.dataCount;
    }

    public final int getTotalPage()
    {
        return this.totalPage;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.callRecordlist;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return (Integer.hashCode(this.totalPage) + s12.c(this.dataCount, (v0_1 * 31), 31));
    }

    public String toString()
    {
        String v0_0 = this.callRecordlist;
        int v1 = this.dataCount;
        String v4_2 = this.totalPage;
        StringBuilder v2_1 = new StringBuilder("CallRecordResultBean(callRecordlist=");
        v2_1.append(v0_0);
        v2_1.append(", dataCount=");
        v2_1.append(v1);
        v2_1.append(", totalPage=");
        return ee.j(v2_1, v4_2, ")");
    }
}
