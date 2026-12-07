package com.yunke.helper.autoTask;
final class NotifyFriendRequestSession$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;

    NotifyFriendRequestSession$a(String p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        return Boolean.valueOf(com.yunke.helper.autoTask.NotifyFriendRequestSession.a.i(p3, this.a));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((String) p1));
    }
}
