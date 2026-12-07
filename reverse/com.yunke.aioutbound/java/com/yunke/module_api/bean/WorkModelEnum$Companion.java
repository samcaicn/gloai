package com.yunke.module_api.bean;
public final class WorkModelEnum$Companion {

    private WorkModelEnum$Companion()
    {
        return;
    }

    public synthetic WorkModelEnum$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final boolean isDouDou2(String p1)
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode());
    }

    public final boolean isDouDouFamily(String p1)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isXiaoOu2(String p1)
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode());
    }

    public final boolean isXiaoOuFamily(String p1)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean supportsKnowledgeBase(String p2)
    {
        if ((!this.isDouDouFamily(p2)) && ((!this.isXiaoOuFamily(p2)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean supportsKnowledgeBase(String p2, boolean p3)
    {
        if (this.supportsKnowledgeBase(p2)) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) || (p3)) {
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
