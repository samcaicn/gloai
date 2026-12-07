package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeAiHistoryViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private int a;
    private int b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private int e;

    static HomeAiHistoryViewModel()
    {
        return;
    }

    public HomeAiHistoryViewModel()
    {
        this.b = 10;
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.common.net.entity.AiHistoryEntity a(com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel p0, com.yunke.common.net.entity.AiHistoryTwoEntity p1)
    {
        return p0.b(p1);
    }

    private final com.yunke.common.net.entity.AiHistoryEntity b(com.yunke.common.net.entity.AiHistoryTwoEntity p11)
    {
        com.yunke.common.net.entity.AiHistoryEntity v2_1 = new com.yunke.common.net.entity.AiHistoryEntity();
        String v4_6 = p11.getId();
        if (v4_6 != null) {
            if (v4_6.length() != 0) {
                String v4_1;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "idStr");
                String v4_0 = kotlin.text.StringsKt.toIntOrNull(v4_6);
                if (v4_0 == null) {
                    v4_1 = 0;
                } else {
                    v4_1 = v4_0.intValue();
                }
                v2_1.setId(v4_1);
                StringBuilder v3_3 = p11.getAgentName();
                String v4_3 = "";
                if (v3_3 == null) {
                    v3_3 = p11.getBusinessName();
                    if (v3_3 == null) {
                        v3_3 = "";
                    }
                }
                v2_1.setBusinessName(v3_3);
                StringBuilder v3_5 = p11.getTotalConsumption();
                if (v3_5 != null) {
                    if (v3_5.length() != 0) {
                        long v7_3;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "consumptionStr");
                        StringBuilder v3_6 = kotlin.text.StringsKt.toDoubleOrNull(v3_5);
                        if (v3_6 == null) {
                            v7_3 = 0;
                        } else {
                            v7_3 = v3_6.doubleValue();
                        }
                        v2_1.setPoint(v7_3);
                        v2_1.setCreateTime(this.c(p11.getCreatedAt()));
                        long v0_8 = new StringBuilder();
                        String v1_23 = p11.getModelName();
                        if ((v1_23 != null) && (v1_23.length() != 0)) {
                            String v1_25 = p11.getModelName();
                            StringBuilder v3_10 = new StringBuilder();
                            v3_10.append("模型: ");
                            v3_10.append(v1_25);
                            v0_8.append(v3_10.toString());
                        }
                        if (p11.getTotalTokens() > 0) {
                            if (v0_8.length() > 0) {
                                v0_8.append(" | ");
                            }
                            String v1_4 = p11.getTotalTokens();
                            String v5_2 = new StringBuilder();
                            v5_2.append("总Token: ");
                            v5_2.append(v1_4);
                            v0_8.append(v5_2.toString());
                        }
                        if (p11.getPromptTokens() > 0) {
                            if (v0_8.length() > 0) {
                                v0_8.append(" | ");
                            }
                            String v1_8 = p11.getPromptTokens();
                            String v5_4 = new StringBuilder();
                            v5_4.append("提示Token: ");
                            v5_4.append(v1_8);
                            v0_8.append(v5_4.toString());
                        }
                        if (p11.getCompletionTokens() > 0) {
                            if (v0_8.length() > 0) {
                                v0_8.append(" | ");
                            }
                            String v1_12 = p11.getCompletionTokens();
                            String v5_6 = new StringBuilder();
                            v5_6.append("完成Token: ");
                            v5_6.append(v1_12);
                            v0_8.append(v5_6.toString());
                        }
                        if (p11.getOutputReasoning() > 0) {
                            if (v0_8.length() > 0) {
                                v0_8.append(" | ");
                            }
                            String v1_16 = p11.getOutputReasoning();
                            String v5_8 = new StringBuilder();
                            v5_8.append("推理Token: ");
                            v5_8.append(v1_16);
                            v0_8.append(v5_8.toString());
                        }
                        String v1_18 = p11.getNode();
                        if ((v1_18 != null) && (v1_18.length() != 0)) {
                            if (v0_8.length() > 0) {
                                v0_8.append(" | ");
                            }
                            String v1_21 = p11.getNode();
                            StringBuilder v3_2 = new StringBuilder();
                            v3_2.append("节点: ");
                            v3_2.append(v1_21);
                            v0_8.append(v3_2.toString());
                        }
                        v2_1.setDetail(v0_8.toString());
                        v2_1.setCompanyCode("");
                        v2_1.setCompanyName("");
                        v2_1.setUserId("");
                        v2_1.setUserName("");
                        int v11_1 = p11.getConversationId();
                        if (v11_1 != 0) {
                            v4_3 = v11_1;
                        }
                        v2_1.setBid(v4_3);
                        v2_1.setRateType(1);
                        v2_1.setConsume(v2_1.getPoint());
                        v2_1.setBalance(-4511741180261695488);
                        return v2_1;
                    } else {
                    }
                }
                v2_1.setPoint(0);
            } else {
            }
        }
        v2_1.setId(0);
    }

    private final String c(String p9)
    {
        if ((p9 != null) && (p9.length() != 0)) {
            try {
                java.util.Locale v4 = "yyyy-MM-dd\'T\'HH:mm:ssXXX";
                String v6 = "yyyy-MM-dd\'T\'HH:mm:ss.SSS";
                String v0_2 = kotlin.collections.CollectionsKt.listOf(new String[] {"yyyy-MM-dd\'T\'HH:mm:ss.SSSSSSXXX", "yyyy-MM-dd\'T\'HH:mm:ss"})).iterator();
                String v2_0 = 0;
            } catch (String v0_10) {
                String v0_11 = v0_10.getMessage();
                String v2_5 = new StringBuilder();
                v2_5.append("时间格式化失败: ");
                v2_5.append(p9);
                v2_5.append(", 错误: ");
                v2_5.append(v0_11);
                com.yunke.util.j.c("formatDateTime", v2_5.toString());
                return p9;
            }
            while (v0_2.hasNext()) {
                java.util.Locale v4_1 = new java.text.SimpleDateFormat(((String) v0_2.next()), java.util.Locale.getDefault());
                v4_1.setLenient(0);
                v2_0 = v4_1.parse(p9);
                if (v2_0 != null) {
                    break;
                }
            }
            if (v2_0 == null) {
                String v0_5 = new StringBuilder();
                v0_5.append("无法解析时间格式: ");
                v0_5.append(p9);
                com.yunke.util.j.c("formatDateTime", v0_5.toString());
                return p9;
            } else {
                String v0_9 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v2_0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "outputFormat.format(parsedDate)");
                return v0_9;
            }
        } else {
            return "";
        }
    }

    public static synthetic void h(com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.g(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.c;
    }

    public final void e()
    {
        if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            com.yunke.common.net.d.F().a().enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel$getAiReminder$2(this));
            return;
        } else {
            com.yunke.common.net.d.A().f("WXZ").enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel$getAiReminder$1(this));
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.d;
    }

    public final void g(boolean p11)
    {
        if (p11 == null) {
            this.a = (this.a + 1);
            this.e = (this.e + 10);
        } else {
            this.a = 0;
            this.e = 0;
        }
        if ((!com.yunke.common.net.PrivateDomainAddress.a.a()) && (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a())) {
            com.yunke.common.net.d.H().e("WXZ", new com.yunke.common.net.request.PagingBody().pageNum(this.a).pageSize(this.b)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel$getData$3(this));
            return;
        } else {
            if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
                com.yunke.common.net.d.F().e("WXZ", new com.yunke.common.net.request.PagingBody().pageNum(this.a).pageSize(this.b)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel$getData$2(this));
                return;
            } else {
                retrofit2.Call v11_18 = com.yunke.helper.jq.JQAiUtils.a.b();
                if (!android.text.TextUtils.isEmpty(v11_18)) {
                    com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel$getData$1 v0_14 = com.yunke.common.i.d().getUserCompanyId();
                    if (android.text.TextUtils.isEmpty(v0_14)) {
                        v0_14 = "personal";
                    }
                    com.yunke.common.net.o v1_9 = com.yunke.common.net.d.z();
                    retrofit2.Call v11_20 = String.valueOf(v11_18);
                    kotlin.Pair v4 = kotlin.TuplesKt.to("business_name", "微小助");
                    kotlin.TuplesKt.to("company_code", v0_14);
                    kotlin.TuplesKt.to("limit", Integer.valueOf(this.b));
                    kotlin.TuplesKt.to("user_name", com.yunke.common.i.d().getName());
                    kotlin.TuplesKt.to("user_phone", com.yunke.common.i.d().getPhone());
                    v1_9.m(v11_20, kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v4, kotlin.TuplesKt.to("offset", Integer.valueOf(this.e))}))).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeAiHistoryViewModel$getData$1(this));
                    return;
                } else {
                    com.yunke.util.j.a("LogInterceptor===", "getCompanyDatasetsList--key为空");
                    return;
                }
            }
        }
    }

    public final int getPageNum()
    {
        return this.a;
    }

    public final int getPageSize()
    {
        return this.b;
    }

    public final int i()
    {
        return this.e;
    }

    public final void j(int p1)
    {
        this.e = p1;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.a = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.b = p1;
        return;
    }
}
