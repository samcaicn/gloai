package com.yunke.helper.ui.home;
final class MainActivity$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.home.MainActivity$bindLiveData$2 a;

    static MainActivity$bindLiveData$2()
    {
        com.yunke.helper.ui.home.MainActivity$bindLiveData$2.a = new com.yunke.helper.ui.home.MainActivity$bindLiveData$2();
        return;
    }

    MainActivity$bindLiveData$2()
    {
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.MsgNotReadEntity p4)
    {
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("----------身份=");
        v1_2.append(v4_2);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.MsgNotReadEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
