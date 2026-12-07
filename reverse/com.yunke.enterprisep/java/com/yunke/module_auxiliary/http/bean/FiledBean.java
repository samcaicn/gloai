package com.yunke.module_auxiliary.http.bean;
public final class FiledBean implements java.io.Serializable {
    private final String filedName;
    private final String isList;
    private final String sort;
    private final String value;

    public FiledBean(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sort");
        this.filedName = p2;
        this.sort = p3;
        this.value = p4;
        this.isList = p5;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.FiledBean copy$default(com.yunke.module_auxiliary.http.bean.FiledBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.filedName;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.sort;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.value;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.isList;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.filedName;
    }

    public final String component2()
    {
        return this.sort;
    }

    public final String component3()
    {
        return this.value;
    }

    public final String component4()
    {
        return this.isList;
    }

    public final com.yunke.module_auxiliary.http.bean.FiledBean copy(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sort");
        return new com.yunke.module_auxiliary.http.bean.FiledBean(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.FiledBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.filedName, ((com.yunke.module_auxiliary.http.bean.FiledBean) p5).filedName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sort, ((com.yunke.module_auxiliary.http.bean.FiledBean) p5).sort)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.module_auxiliary.http.bean.FiledBean) p5).value)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isList, ((com.yunke.module_auxiliary.http.bean.FiledBean) p5).isList)) {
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

    public final String getFiledName()
    {
        return this.filedName;
    }

    public final String getSort()
    {
        return this.sort;
    }

    public final String getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        int v0_5;
        int v0_0 = this.filedName;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_5 = v0_0.hashCode();
        } else {
            v0_5 = 0;
        }
        String v2_1;
        int v0_1 = androidx.constraintlayout.core.motion.utils.a.d(this.sort, (v0_5 * 31), 31);
        String v2_0 = this.value;
        if (v2_0 != null) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v0_3 = ((v0_1 + v2_1) * 31);
        String v2_2 = this.isList;
        if (v2_2 != null) {
            v1 = v2_2.hashCode();
        }
        return (v0_3 + v1);
    }

    public final String isList()
    {
        return this.isList;
    }

    public String toString()
    {
        return androidx.work.impl.f.t(androidx.constraintlayout.core.motion.utils.a.u("FiledBean(filedName=", this.filedName, ", sort=", this.sort, ", value="), this.value, ", isList=", this.isList, ")");
    }
}
