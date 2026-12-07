package com.yunke.home.ui.group.paster;
final class RemotePasterGroupViewModel$homeApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$homeApi$2 INSTANCE;

    static RemotePasterGroupViewModel$homeApi$2()
    {
        com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$homeApi$2.INSTANCE = new com.yunke.home.ui.group.paster.RemotePasterGroupViewModel$homeApi$2();
        return;
    }

    public RemotePasterGroupViewModel$homeApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.f invoke()
    {
        return ((com.yunke.home.data.f) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.f));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
