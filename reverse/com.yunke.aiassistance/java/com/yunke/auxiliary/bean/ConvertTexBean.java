package com.yunke.auxiliary.bean;
public final class ConvertTexBean implements java.io.Serializable {
    private final com.yunke.auxiliary.bean.SentencesBean flash_result;
    private final String message;
    private final String task_id;

    public ConvertTexBean(String p1, String p2, com.yunke.auxiliary.bean.SentencesBean p3)
    {
        this.task_id = p1;
        this.message = p2;
        this.flash_result = p3;
        return;
    }

    public static synthetic com.yunke.auxiliary.bean.ConvertTexBean copy$default(com.yunke.auxiliary.bean.ConvertTexBean p0, String p1, String p2, com.yunke.auxiliary.bean.SentencesBean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.task_id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.message;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.flash_result;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.task_id;
    }

    public final String component2()
    {
        return this.message;
    }

    public final com.yunke.auxiliary.bean.SentencesBean component3()
    {
        return this.flash_result;
    }

    public final com.yunke.auxiliary.bean.ConvertTexBean copy(String p2, String p3, com.yunke.auxiliary.bean.SentencesBean p4)
    {
        return new com.yunke.auxiliary.bean.ConvertTexBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.bean.ConvertTexBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.task_id, ((com.yunke.auxiliary.bean.ConvertTexBean) p5).task_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.auxiliary.bean.ConvertTexBean) p5).message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.flash_result, ((com.yunke.auxiliary.bean.ConvertTexBean) p5).flash_result)) {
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

    public final com.yunke.auxiliary.bean.SentencesBean getFlash_result()
    {
        return this.flash_result;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getTask_id()
    {
        return this.task_id;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.task_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        com.yunke.auxiliary.bean.SentencesBean v2_0;
        int v0_5 = (v0_4 * 31);
        com.yunke.auxiliary.bean.SentencesBean v2_2 = this.message;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        com.yunke.auxiliary.bean.SentencesBean v2_1 = this.flash_result;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return new StringBuilder("ConvertTexBean(task_id=").append(this.task_id).append(", message=").append(this.message).append(", flash_result=").append(this.flash_result).append(")").toString();
    }
}
