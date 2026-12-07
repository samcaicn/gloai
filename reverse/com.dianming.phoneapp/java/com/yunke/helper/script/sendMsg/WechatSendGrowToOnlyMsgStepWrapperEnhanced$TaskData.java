package com.yunke.helper.script.sendMsg;
public final class WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData {
    public static final int f = 8;
    private final String a;
    private final com.yunke.repository.db.table.AppInstanceModel b;
    private final com.yunke.common.net.entity.TaskEntity c;
    private final int d;
    private String e;

    static WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData()
    {
        return;
    }

    public WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData(String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.common.net.entity.TaskEntity p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "aiDecision");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData(String p7, com.yunke.repository.db.table.AppInstanceModel p8, com.yunke.common.net.entity.TaskEntity p9, int p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            if (p8 == null) {
                p10 = 0;
            } else {
                p10 = p8.getIndex();
            }
        }
        if ((p12 & 16) != 0) {
            p11 = "";
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData g(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.common.net.entity.TaskEntity p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.c;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.d;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.e;
        }
        return p0.f(p1, p2, p3, p4, p5);
    }

    public final String a()
    {
        return this.a;
    }

    public final com.yunke.repository.db.table.AppInstanceModel b()
    {
        return this.b;
    }

    public final com.yunke.common.net.entity.TaskEntity c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.d;
    }

    public final String e()
    {
        return this.e;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p5).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p5).c)) {
                            if (this.d == ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p5).d) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData) p5).e)) {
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
            return 1;
        }
    }

    public final com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData f(String p8, com.yunke.repository.db.table.AppInstanceModel p9, com.yunke.common.net.entity.TaskEntity p10, int p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "aiDecision");
        return new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsgStepWrapperEnhanced$TaskData(p8, p9, p10, p11, p12);
    }

    public final String h()
    {
        return this.e;
    }

    public int hashCode()
    {
        int v1_7;
        int v0_8 = (this.a.hashCode() * 31);
        int v1_6 = this.b;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        return (((((((v0_8 + v1_7) * 31) + this.c.hashCode()) * 31) + Integer.hashCode(this.d)) * 31) + this.e.hashCode());
    }

    public final int i()
    {
        return this.d;
    }

    public final com.yunke.repository.db.table.AppInstanceModel j()
    {
        return this.b;
    }

    public final com.yunke.common.net.entity.TaskEntity k()
    {
        return this.c;
    }

    public final String l()
    {
        return this.a;
    }

    public final void m(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.a;
        com.yunke.repository.db.table.AppInstanceModel v1 = this.b;
        com.yunke.common.net.entity.TaskEntity v2 = this.c;
        int v3 = this.d;
        String v4 = this.e;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("TaskData(taskConfig=");
        v5_1.append(v0_0);
        v5_1.append(", appModel=");
        v5_1.append(v1);
        v5_1.append(", model=");
        v5_1.append(v2);
        v5_1.append(", appIndex=");
        v5_1.append(v3);
        v5_1.append(", aiDecision=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
