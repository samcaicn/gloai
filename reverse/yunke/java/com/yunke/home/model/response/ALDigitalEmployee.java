package com.yunke.home.model.response;
public final class ALDigitalEmployee {
    private final String createTime;
    private final String description;
    private final long id;
    private final java.util.List indexIds;
    private final java.util.List knowledgeList;
    private final String model;
    private final String name;
    private final String prompt;
    private final String updateTime;

    public ALDigitalEmployee(long p1, String p3, String p4, String p5, java.util.List p6, java.util.List p7, String p8, String p9, String p10)
    {
        this.id = p1;
        this.name = p3;
        this.model = p4;
        this.prompt = p5;
        this.indexIds = p6;
        this.knowledgeList = p7;
        this.description = p8;
        this.createTime = p9;
        this.updateTime = p10;
        return;
    }

    public static synthetic com.yunke.home.model.response.ALDigitalEmployee copy$default(com.yunke.home.model.response.ALDigitalEmployee p11, long p12, String p14, String p15, String p16, java.util.List p17, java.util.List p18, String p19, String p20, String p21, int p22, Object p23)
    {
        if ((p22 & 1) != 0) {
            p12 = p11.id;
        }
        if ((p22 & 2) != 0) {
            p14 = p11.name;
        }
        if ((p22 & 4) != 0) {
            p15 = p11.model;
        }
        String v5;
        if ((p22 & 8) == 0) {
            v5 = p16;
        } else {
            v5 = p11.prompt;
        }
        java.util.List v6;
        if ((p22 & 16) == 0) {
            v6 = p17;
        } else {
            v6 = p11.indexIds;
        }
        java.util.List v7;
        if ((p22 & 32) == 0) {
            v7 = p18;
        } else {
            v7 = p11.knowledgeList;
        }
        String v8;
        if ((p22 & 64) == 0) {
            v8 = p19;
        } else {
            v8 = p11.description;
        }
        String v9;
        if ((p22 & 128) == 0) {
            v9 = p20;
        } else {
            v9 = p11.createTime;
        }
        String v10;
        if ((p22 & 256) == 0) {
            v10 = p21;
        } else {
            v10 = p11.updateTime;
        }
        return p11.copy(p12, p14, p15, v5, v6, v7, v8, v9, v10);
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
        return this.model;
    }

    public final String component4()
    {
        return this.prompt;
    }

    public final java.util.List component5()
    {
        return this.indexIds;
    }

    public final java.util.List component6()
    {
        return this.knowledgeList;
    }

    public final String component7()
    {
        return this.description;
    }

    public final String component8()
    {
        return this.createTime;
    }

    public final String component9()
    {
        return this.updateTime;
    }

    public final com.yunke.home.model.response.ALDigitalEmployee copy(long p1, String p3, String p4, String p5, java.util.List p6, java.util.List p7, String p8, String p9, String p10)
    {
        return new com.yunke.home.model.response.ALDigitalEmployee(p1, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.response.ALDigitalEmployee)) {
                if (this.id == ((com.yunke.home.model.response.ALDigitalEmployee) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.ALDigitalEmployee) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.home.model.response.ALDigitalEmployee) p8).model)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.home.model.response.ALDigitalEmployee) p8).prompt)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.indexIds, ((com.yunke.home.model.response.ALDigitalEmployee) p8).indexIds)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.knowledgeList, ((com.yunke.home.model.response.ALDigitalEmployee) p8).knowledgeList)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.home.model.response.ALDigitalEmployee) p8).description)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.ALDigitalEmployee) p8).createTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.response.ALDigitalEmployee) p8).updateTime)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final long getId()
    {
        return this.id;
    }

    public final java.util.List getIndexIds()
    {
        return this.indexIds;
    }

    public final java.util.List getKnowledgeList()
    {
        return this.knowledgeList;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPrompt()
    {
        return this.prompt;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_13;
        int v0_8 = (Long.hashCode(this.id) * 31);
        int v1_8 = this.name;
        int v2 = 0;
        if (v1_8 != 0) {
            v1_13 = v1_8.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_13) * 31);
        int v1_0 = this.model;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.prompt;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.indexIds;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        int v1_6 = this.knowledgeList;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v1_10;
        int v0_12 = ((v0_10 + v1_7) * 31);
        int v1_9 = this.description;
        if (v1_9 != 0) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        int v1_12;
        int v0_14 = ((v0_12 + v1_10) * 31);
        int v1_11 = this.createTime;
        if (v1_11 != 0) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v0_16 = ((v0_14 + v1_12) * 31);
        String v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_16 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v2 = this.name;
        String v3 = this.model;
        String v4 = this.prompt;
        java.util.List v5 = this.indexIds;
        java.util.List v6 = this.knowledgeList;
        String v7 = this.description;
        String v8 = this.createTime;
        String v11_3 = this.updateTime;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("ALDigitalEmployee(id=");
        v9_0.append(v0_0);
        v9_0.append(", name=");
        v9_0.append(v2);
        v9_0.append(", model=");
        v9_0.append(v3);
        v9_0.append(", prompt=");
        v9_0.append(v4);
        v9_0.append(", indexIds=");
        v9_0.append(v5);
        v9_0.append(", knowledgeList=");
        v9_0.append(v6);
        v9_0.append(", description=");
        v9_0.append(v7);
        v9_0.append(", createTime=");
        v9_0.append(v8);
        v9_0.append(", updateTime=");
        v9_0.append(v11_3);
        v9_0.append(")");
        return v9_0.toString();
    }
}
