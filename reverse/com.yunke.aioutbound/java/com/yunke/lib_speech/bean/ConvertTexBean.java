package com.yunke.lib_speech.bean;
public final class ConvertTexBean implements java.io.Serializable {
    private final com.yunke.lib_speech.bean.SentencesBean flash_result;
    private final String message;
    private final String task_id;

    public ConvertTexBean(String p1, String p2, com.yunke.lib_speech.bean.SentencesBean p3)
    {
        this.task_id = p1;
        this.message = p2;
        this.flash_result = p3;
        return;
    }

    public static synthetic com.yunke.lib_speech.bean.ConvertTexBean copy$default(com.yunke.lib_speech.bean.ConvertTexBean p0, String p1, String p2, com.yunke.lib_speech.bean.SentencesBean p3, int p4, Object p5)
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

    public final com.yunke.lib_speech.bean.SentencesBean component3()
    {
        return this.flash_result;
    }

    public final com.yunke.lib_speech.bean.ConvertTexBean copy(String p1, String p2, com.yunke.lib_speech.bean.SentencesBean p3)
    {
        this = new com.yunke.lib_speech.bean.ConvertTexBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_speech.bean.ConvertTexBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.task_id, ((com.yunke.lib_speech.bean.ConvertTexBean) p5).task_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.lib_speech.bean.ConvertTexBean) p5).message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.flash_result, ((com.yunke.lib_speech.bean.ConvertTexBean) p5).flash_result)) {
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

    public final com.yunke.lib_speech.bean.SentencesBean getFlash_result()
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
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.message;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        com.yunke.lib_speech.bean.SentencesBean v3_1 = this.flash_result;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v5_2 = this.flash_result;
        StringBuilder v0_1 = qq0.m("ConvertTexBean(task_id=", this.task_id, ", message=", this.message, ", flash_result=");
        v0_1.append(v5_2);
        v0_1.append(")");
        return v0_1.toString();
    }
}
