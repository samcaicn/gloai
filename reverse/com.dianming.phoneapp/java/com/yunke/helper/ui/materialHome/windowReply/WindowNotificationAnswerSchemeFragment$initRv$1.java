package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationAnswerSchemeFragment$initRv$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment a;

    WindowNotificationAnswerSchemeFragment$initRv$1(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(int p10, boolean p11)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$7 v0_5 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.r(this.a);
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v1_3 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        com.lxj.xpopup.core.BasePopupView v10_2 = ((com.yunke.common.net.entity.AutoReplyEntity) v0_5.getData().get(p10));
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$7 v0_4 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.q(this.a);
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$5 v2_9 = com.yunke.util.LogUtils.a;
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$6 v3_5 = v10_2.getName();
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v4_4 = new StringBuilder();
        v4_4.append("----onclick--111--status--");
        v4_4.append(p11);
        v4_4.append("---");
        v4_4.append(v3_5);
        v2_9.c(v4_4.toString());
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$6 v3_7 = v10_2.getId();
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v4_9 = ((com.yunke.common.net.entity.AutoReplyEntity) com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).a().getValue());
        if (v4_9 != null) {
            v1_3 = v4_9.getId();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_7, v1_3)) {
            v2_9.c("----onclick--333--");
            if (!p11) {
                v2_9.c("----onclick--777--");
                com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v1_7 = this.a;
                com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.o(v1_7, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$8(v1_7), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$9(this.a, v0_4), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$10(this.a, v10_2, p11));
                return;
            } else {
                v2_9.c("----onclick--444--");
                if (com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).a().getValue() != null) {
                    com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v1_17 = ((com.yunke.common.net.entity.AutoReplyEntity) com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.s(this.a).a().getValue());
                    if ((v1_17 == null) || (v1_17.getStatus() != 0)) {
                        v2_9.c("----onclick--666--");
                        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v1_20 = this.a;
                        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.o(v1_20, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$5(v1_20, v10_2), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$6(this.a, v0_4), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$7(this.a, v10_2, p11));
                        return;
                    }
                }
                v2_9.c("----onclick--555--");
                com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v1_0 = new com.lxj.xpopup.XPopup$Builder(this.a.requireActivity());
                com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v4_0 = this.a.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "requireActivity()");
                com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$5 v2_4 = v10_2.getName();
                String v5_1 = new StringBuilder();
                v5_1.append("启用");
                v5_1.append(v2_4);
                v1_0.r(new com.yunke.helper.dialog.AiDefaultDialog(v4_0, v5_1.toString(), "关键词无命中情况下\n是否启用默认应答方案回复？", "不启用", "启用").a0(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$4(this.a, v10_2, v0_4, p11))).P();
                return;
            }
        } else {
            v2_9.c("----onclick--222--");
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$7 v0_3 = this.a;
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.o(v0_3, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$1(v0_3, p11), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$2(this.a, p11), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1$3(this.a, v10_2, p11));
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Number) p1).intValue(), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
