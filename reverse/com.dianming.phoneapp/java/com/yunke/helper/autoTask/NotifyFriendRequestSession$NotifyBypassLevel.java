package com.yunke.helper.autoTask;
public final enum class NotifyFriendRequestSession$NotifyBypassLevel extends java.lang.Enum {
    public static final enum com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel a;
    public static final enum com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel b;
    private static final synthetic com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel[] c;

    static NotifyFriendRequestSession$NotifyBypassLevel()
    {
        com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.a = new com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel("NONE", 0);
        com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.b = new com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel("ALL", 1);
        com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.c = com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.a();
        return;
    }

    private NotifyFriendRequestSession$NotifyBypassLevel(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel[] a()
    {
        return new com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel[] {com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.a, com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.b});
    }

    public static com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel valueOf(String p1)
    {
        return ((com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel) Enum.valueOf(com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel, p1));
    }

    public static com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel[] values()
    {
        return ((com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel[]) com.yunke.helper.autoTask.NotifyFriendRequestSession$NotifyBypassLevel.c.clone());
    }
}
