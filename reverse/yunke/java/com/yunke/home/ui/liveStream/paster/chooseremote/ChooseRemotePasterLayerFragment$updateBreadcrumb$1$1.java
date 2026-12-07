package com.yunke.home.ui.liveStream.paster.chooseremote;
final class ChooseRemotePasterLayerFragment$updateBreadcrumb$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$updateBreadcrumb$1$1 INSTANCE;

    static ChooseRemotePasterLayerFragment$updateBreadcrumb$1$1()
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$updateBreadcrumb$1$1.INSTANCE = new com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment$updateBreadcrumb$1$1();
        return;
    }

    public ChooseRemotePasterLayerFragment$updateBreadcrumb$1$1()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(com.yunke.home.model.vo.TreeGroupVO p1)
    {
        if (p1 != null) {
            String v0_0 = p1.getName();
            if (v0_0 != null) {
                return v0_0;
            }
        }
        return "全部";
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.home.model.vo.TreeGroupVO) p1));
    }
}
