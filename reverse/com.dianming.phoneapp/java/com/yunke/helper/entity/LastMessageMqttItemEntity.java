package com.yunke.helper.entity;
public final class LastMessageMqttItemEntity {
    public static final int $stable = 8;
    private String answer;
    private String answer_type;
    private String delay_seconds;
    private boolean edit;
    private String file_url;
    private String replyer;

    static LastMessageMqttItemEntity()
    {
        return;
    }

    public LastMessageMqttItemEntity()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public LastMessageMqttItemEntity(String p2, String p3, String p4, String p5, String p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "answer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "answer_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "file_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "replyer");
        this.answer = p2;
        this.answer_type = p3;
        this.delay_seconds = p4;
        this.file_url = p5;
        this.replyer = p6;
        this.edit = p7;
        return;
    }

    public synthetic LastMessageMqttItemEntity(String p2, String p3, String p4, String p5, String p6, boolean p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = "";
        }
        if ((p8 & 32) != 0) {
            p7 = 1;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.helper.entity.LastMessageMqttItemEntity copy$default(com.yunke.helper.entity.LastMessageMqttItemEntity p0, String p1, String p2, String p3, String p4, String p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.answer;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.answer_type;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.delay_seconds;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.file_url;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.replyer;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.edit;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.answer;
    }

    public final String component2()
    {
        return this.answer_type;
    }

    public final String component3()
    {
        return this.delay_seconds;
    }

    public final String component4()
    {
        return this.file_url;
    }

    public final String component5()
    {
        return this.replyer;
    }

    public final boolean component6()
    {
        return this.edit;
    }

    public final com.yunke.helper.entity.LastMessageMqttItemEntity copy(String p9, String p10, String p11, String p12, String p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "answer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "answer_type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "file_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "replyer");
        return new com.yunke.helper.entity.LastMessageMqttItemEntity(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.entity.LastMessageMqttItemEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p5).answer)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.answer_type, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p5).answer_type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.delay_seconds, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p5).delay_seconds)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.file_url, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p5).file_url)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyer, ((com.yunke.helper.entity.LastMessageMqttItemEntity) p5).replyer)) {
                                    if (this.edit == ((com.yunke.helper.entity.LastMessageMqttItemEntity) p5).edit) {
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
            return 1;
        }
    }

    public final String getAnswer()
    {
        return this.answer;
    }

    public final String getAnswer_type()
    {
        return this.answer_type;
    }

    public final String getDelay_seconds()
    {
        return this.delay_seconds;
    }

    public final boolean getEdit()
    {
        return this.edit;
    }

    public final String getFile_url()
    {
        return this.file_url;
    }

    public final String getReplyer()
    {
        return this.replyer;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_11 = (((this.answer.hashCode() * 31) + this.answer_type.hashCode()) * 31);
        int v1_8 = this.delay_seconds;
        if (v1_8 != 0) {
            v1_0 = v1_8.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_6 = (((((v0_11 + v1_0) * 31) + this.file_url.hashCode()) * 31) + this.replyer.hashCode());
        int v1_5 = this.edit;
        if (v1_5 != 0) {
            v1_5 = 1;
        }
        return ((v0_6 * 31) + v1_5);
    }

    public final void setAnswer(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.answer = p2;
        return;
    }

    public final void setAnswer_type(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.answer_type = p2;
        return;
    }

    public final void setDelay_seconds(String p1)
    {
        this.delay_seconds = p1;
        return;
    }

    public final void setEdit(boolean p1)
    {
        this.edit = p1;
        return;
    }

    public final void setFile_url(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.file_url = p2;
        return;
    }

    public final void setReplyer(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.replyer = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.answer;
        String v1 = this.answer_type;
        String v2 = this.delay_seconds;
        String v3 = this.file_url;
        String v4 = this.replyer;
        boolean v5 = this.edit;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("LastMessageMqttItemEntity(answer=");
        v6_1.append(v0_0);
        v6_1.append(", answer_type=");
        v6_1.append(v1);
        v6_1.append(", delay_seconds=");
        v6_1.append(v2);
        v6_1.append(", file_url=");
        v6_1.append(v3);
        v6_1.append(", replyer=");
        v6_1.append(v4);
        v6_1.append(", edit=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
