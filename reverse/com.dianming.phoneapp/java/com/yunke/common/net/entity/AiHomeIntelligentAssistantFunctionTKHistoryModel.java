package com.yunke.common.net.entity;
public final class AiHomeIntelligentAssistantFunctionTKHistoryModel {
    private java.util.ArrayList avatars;
    private int num;

    public AiHomeIntelligentAssistantFunctionTKHistoryModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public AiHomeIntelligentAssistantFunctionTKHistoryModel(int p2, java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "avatars");
        this.num = p2;
        this.avatars = p3;
        return;
    }

    public synthetic AiHomeIntelligentAssistantFunctionTKHistoryModel(int p1, java.util.ArrayList p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel copy$default(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel p0, int p1, java.util.ArrayList p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.num;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.avatars;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.num;
    }

    public final java.util.ArrayList component2()
    {
        return this.avatars;
    }

    public final com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel copy(int p2, java.util.ArrayList p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "avatars");
        return new com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel)) {
                if (this.num == ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel) p5).num) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatars, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel) p5).avatars)) {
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
            return 1;
        }
    }

    public final java.util.ArrayList getAvatars()
    {
        return this.avatars;
    }

    public final int getNum()
    {
        return this.num;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.num) * 31) + this.avatars.hashCode());
    }

    public final void setAvatars(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.avatars = p2;
        return;
    }

    public final void setNum(int p1)
    {
        this.num = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AiHomeIntelligentAssistantFunctionTKHistoryModel(num=");
        v0_1.append(this.num);
        v0_1.append(", avatars=");
        v0_1.append(this.avatars);
        v0_1.append(41);
        return v0_1.toString();
    }
}
