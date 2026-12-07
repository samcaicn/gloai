package com.yunke.module_auxiliary.model;
final class CallingViewModel$analysis$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List $chatList;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.module_auxiliary.model.CallingViewModel this$0;

    public CallingViewModel$analysis$1(java.util.List p1, com.yunke.module_auxiliary.model.CallingViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.$chatList = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.module_auxiliary.model.CallingViewModel$analysis$1(this.$chatList, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_auxiliary.model.CallingViewModel$analysis$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_2;
        androidx.lifecycle.MutableLiveData v0_8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_16 = this.label;
        String v5_0 = 1;
        try {
            if (v2_16 == null) {
                kotlin.ResultKt.throwOnFailure(p18);
                com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_13 = new StringBuffer(g.B(com.yunke.module_auxiliary.util.DateUtil.timeStampToDate(kotlin.coroutines.jvm.internal.Boxing.boxLong(System.currentTimeMillis()), new String[] {"yyyy-MM-dd"})), " "));
                String v6_9 = this.$chatList;
                if (v6_9 != null) {
                    String v6_11 = ((Iterable) v6_9);
                    StringBuilder v8_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.g(v6_11));
                    String v6_12 = v6_11.iterator();
                    while (v6_12.hasNext()) {
                        String v10_1;
                        String v9_1 = ((com.yunke.module_auxiliary.bean.ChatBean) v6_12.next());
                        if (v9_1.getType() != com.yunke.module_auxiliary.bean.ChatEnum.ME) {
                            v10_1 = "客户";
                        } else {
                            v10_1 = "客服";
                        }
                        v2_13.append(v10_1);
                        v2_13.append(":");
                        v2_13.append(v9_1.getContent());
                        v8_3.add(v2_13);
                    }
                }
                StringBuilder v8_5;
                String v6_14 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_14, "access$getTAG$p(...)");
                StringBuilder v8_4 = this.$chatList;
                if (v8_4 == null) {
                    v8_5 = 0;
                } else {
                    v8_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v8_4.size());
                }
                String v6_17;
                String v9_7 = new StringBuilder("对话内容 :chatList=");
                v9_7.append(v8_5);
                v9_7.append(" ");
                v9_7.append(v2_13);
                com.yunke.module_auxiliary.util.LogUtil.w(v6_14, v9_7.toString());
                String v6_15 = v2_13.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_15, "toString(...)");
                if (v6_15.length() != 0) {
                    v6_17 = 0;
                } else {
                    v6_17 = 1;
                }
                if (v6_17 == null) {
                    String v6_19 = new java.util.ArrayList();
                    String v9_8 = v2_13.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "toString(...)");
                    v6_19.add(new com.yunke.module_auxiliary.http.bean.MessageBean(v9_8, "user"));
                    String v7_9 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "access$getTAG$p(...)");
                    StringBuilder v8_10 = new StringBuilder("messages=");
                    v8_10.append(v6_19);
                    com.yunke.module_auxiliary.util.LogUtil.w(v7_9, v8_10.toString());
                    StringBuilder v8_13 = com.yunke.module_auxiliary.model.CallingViewModel.access$getAuthorization(this.this$0);
                    int v15_0 = new com.yunke.module_auxiliary.http.bean.MetadataBean;
                    String v4_16 = v15_0;
                    v15_0("voyah_lead_followup", "uwdnn8", 0, 0, 12, 0);
                    this.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_13);
                    this.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_19);
                    this.label = 1;
                    v2_2 = com.yunke.module_auxiliary.http.api.ApiServiceImpl.INSTANCE.analysis(v8_13, v6_19, v4_16, this);
                    if (v2_2 != v0_8) {
                        String v4_5;
                        androidx.lifecycle.MutableLiveData v0_7 = this.this$0;
                        com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_5 = ((com.yunke.module_auxiliary.http.bean.AnalysisBean) v2_2);
                        String v4_0 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(v0_7);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "access$getTAG$p(...)");
                        String v6_3 = new StringBuilder();
                        v6_3.append("分析结果  result=");
                        v6_3.append(v2_5);
                        com.yunke.module_auxiliary.util.LogUtil.w(v4_0, v6_3.toString());
                        String v4_1 = v2_5.getChoices();
                        if ((v4_1 == null) || ((((java.util.Collection) v4_1).isEmpty() ^ 1) != 1)) {
                            v4_5 = 0;
                        } else {
                            v4_5 = 1;
                        }
                        if (v4_5 != null) {
                            String v4_9 = ((com.yunke.module_auxiliary.http.bean.ChoicesList) v2_5.getChoices().get(0)).getMessage();
                            if (v4_9 == null) {
                                v5_0 = 0;
                            } else {
                                String v4_10 = v4_9.getContent();
                                if (v4_10 == null) {
                                } else {
                                    String v6_7;
                                    if (v4_10.length() <= 0) {
                                        v6_7 = 0;
                                    } else {
                                        v6_7 = 1;
                                    }
                                    if (v6_7 != 1) {
                                    } else {
                                    }
                                }
                            }
                            if (v5_0 != null) {
                                com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_10;
                                String v4_13 = new com.google.gson.Gson();
                                com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_9 = ((com.yunke.module_auxiliary.http.bean.ChoicesList) v2_5.getChoices().get(0)).getMessage();
                                if (v2_9 == null) {
                                    v2_10 = 0;
                                } else {
                                    v2_10 = v2_9.getContent();
                                }
                                com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_15 = ((com.yunke.module_auxiliary.http.bean.AnalysisResultBean) v4_13.fromJson(v2_10, com.yunke.module_auxiliary.http.bean.AnalysisResultBean));
                                String v4_15 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(v0_7);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_15, "access$getTAG$p(...)");
                                String v5_3 = v2_15.getLead_nickname();
                                String v6_10 = v2_15.getNext_follow_up_time();
                                String v7_4 = v2_15.getNext_follow_up_plan();
                                StringBuilder v8_1 = new StringBuilder();
                                v8_1.append("lead_nickname=");
                                v8_1.append(v5_3);
                                v8_1.append("  next_follow_up_time=");
                                v8_1.append(v6_10);
                                v8_1.append("  next_follow_up_plan=");
                                v8_1.append(v7_4);
                                com.yunke.module_auxiliary.util.LogUtil.w(v4_15, v8_1.toString());
                                v0_7.getResultLd().postValue(v2_15);
                            }
                        }
                    } else {
                        return v0_8;
                    }
                } else {
                    androidx.lifecycle.MutableLiveData v0_1 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "access$getTAG$p(...)");
                    com.yunke.module_auxiliary.util.LogUtil.w(v0_1, "对话内容是null 的，不调用分析");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v2_16 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    androidx.lifecycle.MutableLiveData v0 = ((StringBuffer) this.L$0);
                    kotlin.ResultKt.throwOnFailure(p18);
                    v2_2 = p18;
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v0_9) {
            v0_9.printStackTrace();
            com.yunke.module_auxiliary.http.bean.AnalysisResultBean v2_12 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "access$getTAG$p(...)");
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.getMessage();
            StringBuilder v3_1 = new StringBuilder("AI分析数据解析异常： ");
            v3_1.append(v0_10);
            com.yunke.module_auxiliary.util.LogUtil.w(v2_12, v3_1.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
