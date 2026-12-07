package com.yunke.helper.utils;
public final class AiQuotaGateHelper {
    public static final com.yunke.helper.utils.AiQuotaGateHelper a = None;
    private static final String b = "AiQuotaGateHelper";
    private static final String c = "wechat_asst";
    private static boolean d;
    private static com.yunke.helper.utils.AiQuotaGateHelper$QuotaState e;
    private static boolean f;
    private static final java.util.List g;
    public static final int h;

    static AiQuotaGateHelper()
    {
        com.yunke.helper.utils.AiQuotaGateHelper.a = new com.yunke.helper.utils.AiQuotaGateHelper();
        com.yunke.helper.utils.AiQuotaGateHelper.g = new java.util.ArrayList();
        com.yunke.helper.utils.AiQuotaGateHelper.h = 8;
        return;
    }

    private AiQuotaGateHelper()
    {
        return;
    }

    public static final synthetic void a(com.yunke.helper.utils.AiQuotaGateHelper p0, android.app.Activity p1, com.yunke.helper.utils.AiQuotaGateHelper$QuotaState p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4)
    {
        p0.j(p1, p2, p3, p4);
        return;
    }

    public static final synthetic java.util.List b()
    {
        return com.yunke.helper.utils.AiQuotaGateHelper.g;
    }

    public static final synthetic com.yunke.helper.utils.AiQuotaGateHelper$QuotaState c(com.yunke.helper.utils.AiQuotaGateHelper p0, com.yunke.entity.YunkeDataEntity p1)
    {
        return p0.l(p1);
    }

    public static final synthetic void d(boolean p0)
    {
        com.yunke.helper.utils.AiQuotaGateHelper.d = p0;
        return;
    }

    public static final synthetic void e(com.yunke.helper.utils.AiQuotaGateHelper$QuotaState p0)
    {
        com.yunke.helper.utils.AiQuotaGateHelper.e = p0;
        return;
    }

    public static final synthetic void f(boolean p0)
    {
        com.yunke.helper.utils.AiQuotaGateHelper.f = p0;
        return;
    }

    public static synthetic void h(com.yunke.helper.utils.AiQuotaGateHelper p0, android.app.Activity p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.g(p1, p2, p3);
        return;
    }

    private final void j(android.app.Activity p3, com.yunke.helper.utils.AiQuotaGateHelper$QuotaState p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6)
    {
        boolean v0_1 = new StringBuilder();
        v0_1.append("点数门卫分派结果：");
        v0_1.append(p4);
        com.yunke.util.j.a("AiQuotaGateHelper", v0_1.toString());
        if ((!p3.isFinishing()) && (!p3.isDestroyed())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$HasBalance.b)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NotOpened.b)) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NoBalance.b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(p4, com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$Error.b)) {
                            this.o(p3, 12);
                            if (p6 != null) {
                                p6.invoke();
                            }
                        }
                    } else {
                        this.o(p3, 11);
                        if (p6 != null) {
                            p6.invoke();
                            return;
                        }
                    }
                } else {
                    this.o(p3, 10);
                    if (p6 != null) {
                        p6.invoke();
                        return;
                    }
                }
                return;
            } else {
                p5.invoke();
                return;
            }
        } else {
            com.yunke.util.j.a("AiQuotaGateHelper", "页面已退出，跳过分派");
            return;
        }
    }

    static synthetic void k(com.yunke.helper.utils.AiQuotaGateHelper p0, android.app.Activity p1, com.yunke.helper.utils.AiQuotaGateHelper$QuotaState p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.j(p1, p2, p3, p4);
        return;
    }

    private final com.yunke.helper.utils.AiQuotaGateHelper$QuotaState l(com.yunke.entity.YunkeDataEntity p6)
    {
        com.yunke.common.net.entity.CompanyBusinessPointsEntity v0_3 = com.yunke.util.GsonUtils.a.d(p6);
        boolean v1_5 = new StringBuilder();
        v1_5.append("查询公司剩余点数响应===");
        v1_5.append(v0_3);
        com.yunke.util.j.a("AiQuotaGateHelper", v1_5.toString());
        if ((p6 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual("200", p6.getCode())) && (p6.getData() != null))) {
            com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NoBalance v6_4 = ((com.yunke.common.net.entity.CompanyRemainingQuotaDataEntity) p6.getData()).getItems();
            if ((v6_4 != null) && (!v6_4.isEmpty())) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "items");
                com.yunke.common.net.entity.CompanyBusinessPointsEntity v0_7 = v6_4.iterator();
                do {
                    boolean v1_4;
                    String v2_0 = 0;
                    if (!v0_7.hasNext()) {
                        v1_4 = 0;
                        break;
                    } else {
                        v1_4 = v0_7.next();
                    }
                } while(!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.CompanyRemainingQuotaEntity) v1_4).getCompanyCode(), com.yunke.common.i.d().getUserCompanyId()));
                boolean v1_6 = ((com.yunke.common.net.entity.CompanyRemainingQuotaEntity) v1_4);
                if (!v1_6) {
                    v1_6 = ((com.yunke.common.net.entity.CompanyRemainingQuotaEntity) kotlin.collections.CollectionsKt.first(v6_4));
                }
                com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NoBalance v6_6 = v1_6.getBusinessPoints();
                if (v6_6 != null) {
                    com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NoBalance v6_7 = v6_6.iterator();
                    while (v6_7.hasNext()) {
                        com.yunke.common.net.entity.CompanyBusinessPointsEntity v0_9 = v6_7.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.CompanyBusinessPointsEntity) v0_9).getBusinessShortCode(), "wechat_asst")) {
                        }
                        com.yunke.common.net.entity.CompanyBusinessPointsEntity v0_10 = ((com.yunke.common.net.entity.CompanyBusinessPointsEntity) v0_9);
                        if (v0_10 != null) {
                            v2_0 = v0_10.getRemainingPoints();
                        }
                    }
                    v0_9 = 0;
                }
                if (v2_0 != null) {
                    com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NoBalance v6_8 = kotlin.text.StringsKt.toDoubleOrNull(v2_0);
                    if (v6_8 == null) {
                        return com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$Error.b;
                    } else {
                        if (v6_8.doubleValue() <= 0) {
                            return com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NoBalance.b;
                        } else {
                            return com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$HasBalance.b;
                        }
                    }
                } else {
                    return com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NotOpened.b;
                }
            } else {
                return com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NotOpened.b;
            }
        } else {
            return com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$Error.b;
        }
    }

    private final void n(kotlin.jvm.functions.Function1 p13)
    {
        retrofit2.Call v0_1 = com.yunke.helper.jq.JQAiUtils.a.b();
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.helper.utils.AiQuotaGateHelper$query$1 v1_4;
            com.yunke.repository.model.ListCompanyDatasetsBodyModel v3_0 = new com.yunke.repository.model.ListCompanyDatasetsBodyModel(0, 0, 0, 0, 0, 0, 63, 0);
            if (!android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                v1_4 = com.yunke.common.i.d().getUserCompanyId();
            } else {
                v1_4 = "";
            }
            v3_0.setCompany_code(v1_4);
            com.yunke.helper.utils.AiQuotaGateHelper$query$1 v1_5 = v3_0.getCompany_code();
            String v4_2 = kotlin.text.StringsKt.take(v0_1, 12);
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("查询公司剩余点数请求：company_code=");
            v5_2.append(v1_5);
            v5_2.append("，key=");
            v5_2.append(v4_2);
            v5_2.append("***");
            com.yunke.util.j.a("AiQuotaGateHelper", v5_2.toString());
            com.yunke.common.net.d.z().k(String.valueOf(v0_1), v3_0).enqueue(new com.yunke.helper.utils.AiQuotaGateHelper$query$1(p13));
            return;
        } else {
            com.yunke.util.j.c("AiQuotaGateHelper", "鉴权key为空，视为未开通云小智");
            p13.invoke(com.yunke.helper.utils.AiQuotaGateHelper$QuotaState$NotOpened.b);
            return;
        }
    }

    private final void o(android.app.Activity p3, int p4)
    {
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.EnterpriseVipDialog(p3, p4)).P();
        return;
    }

    public final void g(android.app.Activity p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onAllowed");
        if (com.yunke.login.l0.A().x()) {
            if (!com.yunke.helper.utils.AiQuotaGateHelper.d) {
                com.yunke.helper.utils.AiQuotaGateHelper.d = 1;
                com.lxj.xpopup.impl.LoadingPopupView v0_4 = new com.lxj.xpopup.XPopup$Builder(p3).B("正在加载中");
                v0_4.P();
                this.n(new com.yunke.helper.utils.AiQuotaGateHelper$a(v0_4, p3, p4, p5));
                return;
            } else {
                return;
            }
        } else {
            p4.invoke();
            return;
        }
    }

    public final void i(android.app.Activity p8, kotlin.jvm.functions.Function0 p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onAllowed");
        if (com.yunke.login.l0.A().x()) {
            kotlin.jvm.functions.Function0 v2_1 = com.yunke.helper.utils.AiQuotaGateHelper.e;
            if (v2_1 == null) {
                if (com.yunke.helper.utils.AiQuotaGateHelper.f) {
                    com.yunke.helper.utils.AiQuotaGateHelper.g.add(new com.yunke.helper.utils.AiQuotaGateHelper$b(p8, p9));
                    return;
                } else {
                    com.yunke.helper.utils.AiQuotaGateHelper.h(this, p8, p9, 0, 4, 0);
                    return;
                }
            } else {
                com.yunke.helper.utils.AiQuotaGateHelper.k(this, p8, v2_1, p9, 0, 8, 0);
                return;
            }
        } else {
            p9.invoke();
            return;
        }
    }

    public final void m()
    {
        if (com.yunke.login.l0.A().x()) {
            com.yunke.helper.utils.AiQuotaGateHelper.e = 0;
            com.yunke.helper.utils.AiQuotaGateHelper.f = 1;
            this.n(com.yunke.helper.utils.AiQuotaGateHelper$c.a);
            return;
        } else {
            return;
        }
    }
}
