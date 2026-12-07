package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeMsgViewModel$Intent$ClickMsg implements com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent {
    public static final int b;
    private final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel a;

    static HomeMsgViewModel$Intent$ClickMsg()
    {
        return;
    }

    public HomeMsgViewModel$Intent$ClickMsg(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        this.a = p2;
        return;
    }

    public static synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg c(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg p0, com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg b(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        return new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg(p2);
    }

    public final com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$ClickMsg) p4).a)) {
                    return 1;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return this.a.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ClickMsg(item=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
