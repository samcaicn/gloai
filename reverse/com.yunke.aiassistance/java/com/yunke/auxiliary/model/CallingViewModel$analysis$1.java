package com.yunke.auxiliary.model;
final class CallingViewModel$analysis$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic java.util.List $chatList;
    int label;
    final synthetic com.yunke.auxiliary.model.CallingViewModel this$0;

    CallingViewModel$analysis$1(java.util.List p1, com.yunke.auxiliary.model.CallingViewModel p2, kotlin.coroutines.Continuation p3)
    {
        this.$chatList = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return ((kotlin.coroutines.Continuation) new com.yunke.auxiliary.model.CallingViewModel$analysis$1(this.$chatList, this.this$0, p4));
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.auxiliary.model.CallingViewModel$analysis$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        com.yunke.auxiliary.http.bean.AnalysisResultBean v2_5;
        androidx.lifecycle.MutableLiveData v0_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.auxiliary.http.bean.AnalysisResultBean v2_19 = this.label;
        String v3_0 = 0;
        try {
            if (v2_19 == null) {
                kotlin.ResultKt.throwOnFailure(p18);
                java.util.ArrayList v7_1 = kotlin.coroutines.jvm.internal.Boxing.boxLong(System.currentTimeMillis());
                String v8_3 = new String[1];
                v8_3[0] = "yyyy-MM-dd";
                com.yunke.auxiliary.http.bean.AnalysisResultBean v2_18 = new StringBuffer(new StringBuilder().append(com.yunke.auxiliary.util.DateUtil.timeStampToDate(v7_1, v8_3)).append(" ").toString());
                java.util.ArrayList v7_12 = ((Iterable) this.$chatList);
                String v9_6 = ((java.util.Collection) new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_12, 10)));
                java.util.ArrayList v7_13 = v7_12.iterator();
                while (v7_13.hasNext()) {
                    com.yunke.auxiliary.http.api.ApiServiceImpl v11_2;
                    String v10_2 = ((com.yunke.auxiliary.bean.ChatBean) v7_13.next());
                    if (v10_2.getType() != com.yunke.auxiliary.bean.ChatEnum.ME) {
                        v11_2 = "客户";
                    } else {
                        v11_2 = "销售顾问";
                    }
                    v9_6.add(v2_18.append(v11_2).append(":").append(v10_2.getContent()));
                }
                String v9_8;
                java.util.ArrayList v7_15 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_15, "access$getTAG$p(...)");
                String v9_7 = this.$chatList;
                if (v9_7 == null) {
                    v9_8 = 0;
                } else {
                    v9_8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v9_7.size());
                }
                com.yunke.auxiliary.util.LogUtil.w(v7_15, new StringBuilder("对话内容 :chatList=").append(v9_8).append(" ").append(v2_18).toString());
                java.util.ArrayList v7_16 = v2_18.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_16, "toString(...)");
                if (((CharSequence) v7_16).length() != 0) {
                    java.util.ArrayList v7_20 = new java.util.ArrayList();
                    com.yunke.auxiliary.http.bean.AnalysisResultBean v2_20 = v2_18.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_20, "toString(...)");
                    v7_20.add(new com.yunke.auxiliary.http.bean.MessageBean(kotlin.text.StringsKt.trim(((CharSequence) v2_20)).toString(), "user"));
                    com.yunke.auxiliary.http.bean.AnalysisResultBean v2_25 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_25, "access$getTAG$p(...)");
                    com.yunke.auxiliary.util.LogUtil.w(v2_25, new StringBuilder("messages=").append(v7_20).toString());
                    com.yunke.auxiliary.http.bean.AnalysisResultBean v2_2 = ((CharSequence) com.yunke.auxiliary.util.AccountUtil.getQuarkusDomain());
                    if (v2_2.length() == 0) {
                        v2_2 = com.yunke.auxiliary.util.AccountUtil.getBaseDomain();
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "ifEmpty(...)");
                    com.yunke.auxiliary.http.bean.AnalysisResultBean v2_3 = ((String) v2_2);
                    String v8_2 = com.yunke.auxiliary.util.AccountUtil.getCompany();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "getCompany(...)");
                    com.yunke.auxiliary.http.bean.BusinessMetadataBean v15_1 = new com.yunke.auxiliary.http.bean.BusinessMetadataBean(v2_3, v8_2, "d2b62fe1-06be-4976-8023-237c648481b2", "yunke_lead_followup");
                    String v12_0 = com.yunke.auxiliary.model.CallingViewModel.access$getMApiKey$p(this.this$0);
                    java.util.List v14_1 = ((java.util.List) v7_20);
                    this.label = 1;
                    v2_5 = com.yunke.auxiliary.http.api.ApiServiceImpl.INSTANCE.aiAnalysisChat(v12_0, "yunke-lead-followup", v14_1, v15_1, ((kotlin.coroutines.Continuation) this));
                    if (v2_5 != v0_6) {
                        androidx.lifecycle.MutableLiveData v0_5 = this.this$0;
                        com.yunke.auxiliary.http.bean.AnalysisResultBean v2_8 = ((com.yunke.auxiliary.http.bean.AnalysisBean) v2_5);
                        java.util.ArrayList v7_2 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(v0_5);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "access$getTAG$p(...)");
                        com.yunke.auxiliary.util.LogUtil.w(v7_2, new StringBuilder().append("分析结果  result=").append(v2_8).toString());
                        java.util.ArrayList v7_3 = v2_8.getChoices();
                        if ((v7_3 != null) && ((((java.util.Collection) v7_3).isEmpty() ^ 1) == 1)) {
                            com.google.gson.Gson v6_3 = ((com.yunke.auxiliary.http.bean.ChoicesList) v2_8.getChoices().get(0)).getMessage();
                            if (v6_3 != null) {
                                com.google.gson.Gson v6_4 = v6_3.getContent();
                                if ((v6_4 != null) && (((CharSequence) v6_4).length() > 0)) {
                                    com.google.gson.Gson v6_7 = com.yunke.auxiliary.model.CallingViewModel.access$getGson$cp();
                                    com.yunke.auxiliary.http.bean.AnalysisResultBean v2_12 = ((com.yunke.auxiliary.http.bean.ChoicesList) v2_8.getChoices().get(0)).getMessage();
                                    if (v2_12 != null) {
                                        v3_0 = v2_12.getContent();
                                    }
                                    v0_5.getResultLd().postValue(((com.yunke.auxiliary.http.bean.AnalysisResultBean) v6_7.fromJson(v3_0, com.yunke.auxiliary.http.bean.AnalysisResultBean)));
                                }
                            }
                        }
                    } else {
                        return v0_6;
                    }
                } else {
                    androidx.lifecycle.MutableLiveData v0_1 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "access$getTAG$p(...)");
                    com.yunke.auxiliary.util.LogUtil.w(v0_1, "对话内容是null 的，不调用分析");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v2_19 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p18);
                    v2_5 = p18;
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v0_7) {
            v0_7.printStackTrace();
            com.yunke.auxiliary.http.bean.AnalysisResultBean v2_14 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_14, "access$getTAG$p(...)");
            com.yunke.auxiliary.util.LogUtil.w(v2_14, new StringBuilder("AI分析数据解析异常： e=").append(v0_7.getMessage()).toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
