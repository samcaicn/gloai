package com.yunke.helper.ui.materialHome.aiWork.view;
final class ChooseTypeTerraceView$getChooseId$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView$getChooseId$1 a;

    static ChooseTypeTerraceView$getChooseId$1()
    {
        com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView$getChooseId$1.a = new com.yunke.helper.ui.materialHome.aiWork.view.ChooseTypeTerraceView$getChooseId$1();
        return;
    }

    ChooseTypeTerraceView$getChooseId$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(int p2)
    {
        if (p2 == null) {
            return "1";
        } else {
            if (p2 == 1) {
                return "2";
            } else {
                if (p2 == 2) {
                    return "3";
                } else {
                    return "";
                }
            }
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((Number) p1).intValue());
    }
}
