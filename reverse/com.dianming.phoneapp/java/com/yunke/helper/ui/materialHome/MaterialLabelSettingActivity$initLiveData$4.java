package com.yunke.helper.ui.materialHome;
final class MaterialLabelSettingActivity$initLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity a;

    MaterialLabelSettingActivity$initLiveData$4(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p3)
    {
        if ((p3 == null) || (p3.intValue() != 1)) {
            if ((p3 == null) || (p3.intValue() != -1)) {
                if ((p3 != null) && (p3.intValue() == -2)) {
                    com.yunke.common.util.a.b(this.a, "删除失败");
                }
                return;
            } else {
                com.yunke.common.util.a.b(this.a, "网络异常");
                return;
            }
        } else {
            this.a.M();
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
