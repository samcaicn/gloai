package com.yunke.module_auxiliary.http.bean;
public final class ChatDataBean implements java.io.Serializable {
    private final java.util.List choices;
    private final String id;
    private final com.yunke.module_auxiliary.http.bean.MetadataBean metadata;
    private final String model;

    public ChatDataBean(String p1, String p2, java.util.List p3, com.yunke.module_auxiliary.http.bean.MetadataBean p4)
    {
        this.id = p1;
        this.model = p2;
        this.choices = p3;
        this.metadata = p4;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.ChatDataBean copy$default(com.yunke.module_auxiliary.http.bean.ChatDataBean p0, String p1, String p2, java.util.List p3, com.yunke.module_auxiliary.http.bean.MetadataBean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.model;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.choices;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.metadata;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.model;
    }

    public final java.util.List component3()
    {
        return this.choices;
    }

    public final com.yunke.module_auxiliary.http.bean.MetadataBean component4()
    {
        return this.metadata;
    }

    public final com.yunke.module_auxiliary.http.bean.ChatDataBean copy(String p2, String p3, java.util.List p4, com.yunke.module_auxiliary.http.bean.MetadataBean p5)
    {
        return new com.yunke.module_auxiliary.http.bean.ChatDataBean(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.ChatDataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_auxiliary.http.bean.ChatDataBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.module_auxiliary.http.bean.ChatDataBean) p5).model)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.choices, ((com.yunke.module_auxiliary.http.bean.ChatDataBean) p5).choices)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.metadata, ((com.yunke.module_auxiliary.http.bean.ChatDataBean) p5).metadata)) {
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

    public final java.util.List getChoices()
    {
        return this.choices;
    }

    public final String getId()
    {
        return this.id;
    }

    public final com.yunke.module_auxiliary.http.bean.MetadataBean getMetadata()
    {
        return this.metadata;
    }

    public final String getModel()
    {
        return this.model;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        com.yunke.module_auxiliary.http.bean.MetadataBean v2_0;
        int v0_7 = (v0_6 * 31);
        com.yunke.module_auxiliary.http.bean.MetadataBean v2_4 = this.model;
        if (v2_4 != null) {
            v2_0 = v2_4.hashCode();
        } else {
            v2_0 = 0;
        }
        com.yunke.module_auxiliary.http.bean.MetadataBean v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        com.yunke.module_auxiliary.http.bean.MetadataBean v2_1 = this.choices;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        com.yunke.module_auxiliary.http.bean.MetadataBean v2_3 = this.metadata;
        if (v2_3 != null) {
            v1 = v2_3.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        java.util.List v2 = this.choices;
        com.yunke.module_auxiliary.http.bean.MetadataBean v3 = this.metadata;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("ChatDataBean(id=", this.id, ", model=", this.model, ", choices=");
        v0_2.append(v2);
        v0_2.append(", metadata=");
        v0_2.append(v3);
        v0_2.append(")");
        return v0_2.toString();
    }
}
