package com.yunke.helper.ui.materialHome.aiWork.utils;
public final enum class FriendVerificationTaskManager$TaskType extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType a;
    public static final enum com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType b;
    public static final enum com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType c;
    public static final enum com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType d;
    private static final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType[] e;

    static FriendVerificationTaskManager$TaskType()
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.a = new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType("PASSIVE_ONLY", 0);
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.b = new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType("ACTIVE_ONLY", 1);
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.c = new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType("BOTH", 2);
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.d = new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType("NO_DATA", 3);
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.e = com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.a();
        return;
    }

    private FriendVerificationTaskManager$TaskType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType[] a()
    {
        return new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType[] {com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.a, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.b, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.c, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.d});
    }

    public static com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType valueOf(String p1)
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType) Enum.valueOf(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType, p1));
    }

    public static com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType[] values()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType[]) com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$TaskType.e.clone());
    }
}
