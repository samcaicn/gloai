package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$3 INSTANCE;

    static BaseDigitalPersonListFragment$subscribe$3()
    {
        com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$3.INSTANCE = new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$3();
        return;
    }

    public BaseDigitalPersonListFragment$subscribe$3()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1));
        return kotlin.l.a;
    }

    public final void invoke(Boolean p3)
    {
        Object[] v0_1 = new StringBuilder();
        v0_1.append("Has more data: ");
        v0_1.append(p3);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v0_3);
        return;
    }
}
