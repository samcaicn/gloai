package com.yunke.helper.ui.newMain;
public final class HomeFunctionRouter {
    public static final com.yunke.helper.ui.newMain.HomeFunctionRouter a = None;
    private static final String b = "HomeFunctionRouter";
    private static final com.yunke.helper.ui.newMain.repository.FunctionSettingRepository c;
    public static final int d;

    static HomeFunctionRouter()
    {
        com.yunke.helper.ui.newMain.HomeFunctionRouter.a = new com.yunke.helper.ui.newMain.HomeFunctionRouter();
        com.yunke.helper.ui.newMain.HomeFunctionRouter.c = new com.yunke.helper.ui.newMain.repository.FunctionSettingRepository();
        return;
    }

    private HomeFunctionRouter()
    {
        return;
    }

    private final String a()
    {
        String v0_5 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
        if (v0_5 == null) {
            v0_5 = "";
        }
        if (v0_5.length() <= 0) {
            return "";
        } else {
            String v0_1 = new com.google.gson.Gson().fromJson(v0_5, new com.yunke.helper.ui.newMain.HomeFunctionRouter$getConfig$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(string, type)");
            String v0_4 = ((String) ((java.util.HashMap) v0_1).get("config"));
            if (v0_4 != null) {
                return v0_4;
            } else {
                return "";
            }
        }
    }

    private final boolean b()
    {
        int v0_3 = com.yunke.common.utils.b0.h("key_vip_info", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "vipJson");
        try {
            if (v0_3.length() > 0) {
                int v0_2 = ((com.yunke.common.net.entity.VipInfoEntity) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.entity.VipInfoEntity));
                if (kotlin.jvm.internal.Intrinsics.areEqual("1", v0_2.getIsVip())) {
                    int v1_5 = v0_2.getVipType();
                    if (v1_5 != 0) {
                        if (v1_5.length() != 0) {
                            int v0_4 = v0_2.getMemberType();
                            if ((v0_4 == 0) || (v0_4.getType() != 2)) {
                                return 0;
                            } else {
                                return 1;
                            }
                        } else {
                        }
                    }
                    return 1;
                }
            }
        } catch (Exception) {
        }
        return 0;
    }

    private final void e(androidx.fragment.app.Fragment p5, int p6)
    {
        com.lxj.xpopup.XPopup$Builder v0_1 = new com.lxj.xpopup.XPopup$Builder(p5.requireContext());
        android.content.Context v2 = p5.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "fragment.requireContext()");
        v0_1.r(new com.yunke.helper.dialog.AiPointReminderDialog(v2, p6).a0(new com.yunke.helper.ui.newMain.HomeFunctionRouter$showAiDialog$1(p5))).P();
        return;
    }

    public final void c(androidx.fragment.app.Fragment p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fragment");
        String v0_3 = com.yunke.helper.ui.newMain.HomeFunctionRouter.c.h(p4);
        if (v0_3 != null) {
            this.d(p3, v0_3);
            return;
        } else {
            String v0_5 = new StringBuilder();
            v0_5.append("route: taskId=");
            v0_5.append(p4);
            v0_5.append(" 无对应功能配置，不路由");
            com.yunke.util.j.c("HomeFunctionRouter", v0_5.toString());
            com.yunke.common.util.a.b(p3.requireContext(), "功能暂不可用，请稍后重试");
            return;
        }
    }

    public final void d(androidx.fragment.app.Fragment p4, com.yunke.repository.model.HomeFunctionItem p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fragment");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "function");
        if ((!p5.isCheckVip()) || (com.yunke.common.utils.b0.n())) {
            if ((!p5.isCheckSVip()) || (this.b())) {
                if ((p5.isCheckQY() <= 0) || ((android.text.TextUtils.isEmpty(com.yunke.login.l0.D().getCompanyCode())) || (!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.a())))) {
                    if ((!p5.getIstoNewPage()) || (p5.getClassName().length() <= 0)) {
                        android.content.Intent v0_19 = kotlin.text.StringsKt.toIntOrNull(p5.getId());
                        if ((v0_19 == null) || (v0_19.intValue() != 94)) {
                            if ((v0_19 == null) || (v0_19.intValue() != 191)) {
                                if ((v0_19 == null) || (v0_19.intValue() != 81)) {
                                    String v5_12 = com.yunke.helper.utils.FunctionConfigHelper.a.a(kotlin.text.StringsKt.toIntOrNull(p5.getId()));
                                    if (v5_12.i() == null) {
                                        com.yunke.common.util.a.b(p4.requireContext(), "陆续开放，敬请期待");
                                        return;
                                    } else {
                                        p4.startActivity(new android.content.Intent(p4.requireContext(), v5_12.i()));
                                        return;
                                    }
                                } else {
                                    com.yunke.common.util.a.b(p4.requireContext(), "功能适配中，敬请期待");
                                    return;
                                }
                            } else {
                                p4.startActivity(new android.content.Intent(p4.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                return;
                            }
                        } else {
                            p4.startActivity(new android.content.Intent(p4.requireActivity(), com.yunke.helper.ui.web.ProbeWebActivity));
                            return;
                        }
                    } else {
                        android.content.Intent v0_2 = new android.content.Intent();
                        v0_2.putExtra("functionItem", p5);
                        v0_2.setClass(p4.requireActivity(), com.yunke.helper.ui.function.FunctionActivity);
                        p4.startActivity(v0_2);
                        return;
                    }
                } else {
                    String v5_3 = new com.lxj.xpopup.XPopup$Builder(p4.getContext());
                    android.content.Context v4_1 = p4.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "fragment.requireContext()");
                    v5_3.r(new com.yunke.helper.dialog.EnterpriseVipDialog(v4_1, 7)).P();
                    return;
                }
            } else {
                this.e(p4, 6);
                return;
            }
        } else {
            this.e(p4, 7);
            return;
        }
    }
}
