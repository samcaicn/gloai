package com.yunke.module_api.bean;
public final class GroupApiBean implements java.io.Serializable {
    private final String answer;
    private final long id;
    private final String name;
    private final String question;

    public GroupApiBean(long p1, String p3, String p4, String p5)
    {
        this.id = p1;
        this.name = p3;
        this.question = p4;
        this.answer = p5;
        return;
    }

    public static synthetic com.yunke.module_api.bean.GroupApiBean copy$default(com.yunke.module_api.bean.GroupApiBean p6, long p7, String p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.id;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.name;
        }
        if ((p12 & 4) != 0) {
            p10 = p6.question;
        }
        if ((p12 & 8) != 0) {
            p11 = p6.answer;
        }
        return p6.copy(p7, p9, p10, p11);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.question;
    }

    public final String component4()
    {
        return this.answer;
    }

    public final com.yunke.module_api.bean.GroupApiBean copy(long p1, String p3, String p4, String p5)
    {
        return new com.yunke.module_api.bean.GroupApiBean(p1, p3, p4, p5);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.GroupApiBean)) {
                if (this.id == ((com.yunke.module_api.bean.GroupApiBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.GroupApiBean) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.question, ((com.yunke.module_api.bean.GroupApiBean) p8).question)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer, ((com.yunke.module_api.bean.GroupApiBean) p8).answer)) {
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

    public final String getAnswer()
    {
        return this.answer;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getQuestion()
    {
        return this.question;
    }

    public int hashCode()
    {
        int v1_3;
        int v0_7 = (Long.hashCode(this.id) * 31);
        int v1_2 = this.name;
        int v2 = 0;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_7 + v1_3) * 31);
        int v1_0 = this.question;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_4 = ((v0_2 + v1_1) * 31);
        String v3_1 = this.answer;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_4 + v2);
    }

    public String toString()
    {
        String v3 = this.question;
        String v6_3 = this.answer;
        StringBuilder v0_1 = s12.n(this.id, "GroupApiBean(id=", ", name=", this.name);
        qq0.x(v0_1, ", question=", v3, ", answer=", v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
