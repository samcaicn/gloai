package com.yunke.module_auxiliary.model;
public final class CallingViewModel {
    private final String TAG;
    private java.util.List asrList;
    private final java.util.concurrent.atomic.AtomicInteger callScriptRequestId;
    private final androidx.lifecycle.MutableLiveData chatEndLd;
    private final androidx.lifecycle.MutableLiveData chatLd;
    private final androidx.lifecycle.MutableLiveData customerLd;
    private final androidx.lifecycle.MutableLiveData errorLd;
    private final androidx.lifecycle.MutableLiveData labelLd;
    private final androidx.lifecycle.MutableLiveData leadsIdLd;
    private okhttp3.Call ongoingCallScriptCall;
    private final androidx.lifecycle.MutableLiveData openingLd;
    private final androidx.lifecycle.MutableLiveData resultLd;
    private final androidx.lifecycle.MutableLiveData tokenLd;
    private final kotlinx.coroutines.CoroutineScope viewScope;
    private final androidx.lifecycle.MutableLiveData voyahChatEndLd;
    private final androidx.lifecycle.MutableLiveData voyahChatLd;

    public CallingViewModel()
    {
        this.TAG = "CallingViewModel";
        this.viewScope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getIO()));
        this.tokenLd = new androidx.lifecycle.MutableLiveData();
        this.errorLd = new androidx.lifecycle.MutableLiveData();
        this.chatLd = new androidx.lifecycle.MutableLiveData();
        this.chatEndLd = new androidx.lifecycle.MutableLiveData();
        this.resultLd = new androidx.lifecycle.MutableLiveData();
        this.customerLd = new androidx.lifecycle.MutableLiveData();
        this.leadsIdLd = new androidx.lifecycle.MutableLiveData();
        this.labelLd = new androidx.lifecycle.MutableLiveData();
        this.voyahChatLd = new androidx.lifecycle.MutableLiveData();
        this.voyahChatEndLd = new androidx.lifecycle.MutableLiveData();
        this.openingLd = new androidx.lifecycle.MutableLiveData();
        this.callScriptRequestId = new java.util.concurrent.atomic.AtomicInteger(0);
        this.asrList = new java.util.ArrayList();
        return;
    }

    public static final synthetic java.util.List access$getAsrList$p(com.yunke.module_auxiliary.model.CallingViewModel p0)
    {
        return p0.asrList;
    }

    public static final synthetic String access$getAuthorization(com.yunke.module_auxiliary.model.CallingViewModel p0)
    {
        return p0.getAuthorization();
    }

    public static final synthetic java.util.concurrent.atomic.AtomicInteger access$getCallScriptRequestId$p(com.yunke.module_auxiliary.model.CallingViewModel p0)
    {
        return p0.callScriptRequestId;
    }

    public static final synthetic String access$getTAG$p(com.yunke.module_auxiliary.model.CallingViewModel p0)
    {
        return p0.TAG;
    }

    public static final synthetic void access$sendMessageNew$finishAi(com.yunke.module_auxiliary.model.CallingViewModel p0, long p1, String p3)
    {
        com.yunke.module_auxiliary.model.CallingViewModel.sendMessageNew$finishAi(p0, p1, p3);
        return;
    }

    public static final synthetic void access$setOngoingCallScriptCall$p(com.yunke.module_auxiliary.model.CallingViewModel p0, okhttp3.Call p1)
    {
        p0.ongoingCallScriptCall = p1;
        return;
    }

    private final String getAuthorization()
    {
        return "ak_3cba16f38d8b4b8eba981580c0c52c95_379e6acb335e4e6b919d106f50a5b49c";
    }

    private static final void sendMessageNew$finishAi(com.yunke.module_auxiliary.model.CallingViewModel p8, long p9, String p11)
    {
        com.yunke.module_auxiliary.bean.AIAsrBean v0_1;
        if (p11.length() <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if (v0_1 != null) {
            com.yunke.module_auxiliary.bean.AIAsrBean v0_2 = new com.yunke.module_auxiliary.bean.AIAsrBean;
            v0_2(p9, System.currentTimeMillis(), 0, p11);
            p8.addAsrBean(v0_2);
        }
        return;
    }

    public final void addAsrBean(com.yunke.module_auxiliary.bean.AIAsrBean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "bean");
        java.util.List v0_2 = this.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "TAG");
        String v1_3 = new StringBuilder("asr=");
        v1_3.append(p4);
        com.yunke.module_auxiliary.util.LogUtil.w(v0_2, v1_3.toString());
        this.asrList.add(p4);
        return;
    }

    public final void analysis(java.util.List p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.module_auxiliary.model.CallingViewModel$analysis$1(p7, this, 0), 2, 0);
        return;
    }

    public final void clearAsrList()
    {
        this.asrList.clear();
        return;
    }

    public final androidx.lifecycle.MutableLiveData getChatEndLd()
    {
        return this.chatEndLd;
    }

    public final androidx.lifecycle.MutableLiveData getChatLd()
    {
        return this.chatLd;
    }

    public final androidx.lifecycle.MutableLiveData getCustomerLd()
    {
        return this.customerLd;
    }

    public final androidx.lifecycle.MutableLiveData getErrorLd()
    {
        return this.errorLd;
    }

    public final androidx.lifecycle.MutableLiveData getLabelLd()
    {
        return this.labelLd;
    }

    public final androidx.lifecycle.MutableLiveData getLeadsIdLd()
    {
        return this.leadsIdLd;
    }

    public final androidx.lifecycle.MutableLiveData getOpeningLd()
    {
        return this.openingLd;
    }

    public final void getPlanCustomer(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "phone");
        kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.module_auxiliary.model.CallingViewModel$getPlanCustomer$1(p8, this, 0), 2, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData getResultLd()
    {
        return this.resultLd;
    }

    public final void getToken()
    {
        try {
            kotlin.Result.constructor-impl(kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, 0, 0, new com.yunke.module_auxiliary.model.CallingViewModel$getToken$1$1(this, 0), 3, 0));
        } catch (Object v0_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
        }
        return;
    }

    public final androidx.lifecycle.MutableLiveData getTokenLd()
    {
        return this.tokenLd;
    }

    public final androidx.lifecycle.MutableLiveData getVoyahChatEndLd()
    {
        return this.voyahChatEndLd;
    }

    public final androidx.lifecycle.MutableLiveData getVoyahChatLd()
    {
        return this.voyahChatLd;
    }

    public final void incomingCall(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "customerId");
        kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.module_auxiliary.model.CallingViewModel$incomingCall$1(p8, p9, this, 0), 2, 0);
        return;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse openAnalysisNew(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "phone");
        androidx.lifecycle.MutableLiveData v3_2 = 0;
        try {
            androidx.lifecycle.MutableLiveData v8_1 = 1;
            androidx.lifecycle.MutableLiveData v9_2 = ((com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.module_auxiliary.model.CallingViewModel$openAnalysisNew$result$1(this, p8, p9, 0), 1, 0));
            int v4_0 = this.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "TAG");
            String v5_2 = new com.google.gson.Gson().toJson(v9_2);
            StringBuilder v6_1 = new StringBuilder("openAnalysisNew response=");
            v6_1.append(v5_2);
            com.yunke.module_auxiliary.util.LogUtil.w(v4_0, v6_1.toString());
            String v1_2 = v9_2.getOpening_script();
        } catch (androidx.lifecycle.MutableLiveData v8_3) {
            androidx.lifecycle.MutableLiveData v9_3 = this.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "TAG");
            Boolean v0_2 = new StringBuilder("openAnalysisNew error e=");
            v0_2.append(v8_3);
            com.yunke.module_auxiliary.util.LogUtil.w(v9_3, v0_2.toString());
            this.voyahChatEndLd.postValue(Boolean.TRUE);
            return v3_2;
        } catch (androidx.lifecycle.MutableLiveData v8_6) {
            this.voyahChatEndLd.postValue(Boolean.TRUE);
            throw v8_6;
        }
        if (v1_2 != null) {
            if (v1_2.length() != 0) {
                v8_1 = 0;
            } else {
            }
        }
        if (v8_1 == null) {
            this.voyahChatLd.postValue(v1_2);
        }
        this.openingLd.postValue(v9_2);
        this.voyahChatEndLd.postValue(Boolean.TRUE);
        v3_2 = v9_2;
        return v3_2;
    }

    public final void saveAIAsr(String p7)
    {
        int v0_0 = 0;
        if (p7 != null) {
            kotlinx.coroutines.CoroutineDispatcher v1_2;
            if (p7.length() <= 0) {
                v1_2 = 0;
            } else {
                v1_2 = 1;
            }
            if (v1_2 == 1) {
                v0_0 = 1;
            }
        }
        if (v0_0 != 0) {
            try {
                kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.module_auxiliary.model.CallingViewModel$saveAIAsr$1(p7, this, 0), 2, 0);
            } catch (Exception v7_1) {
                v7_1.printStackTrace();
            }
            return;
        } else {
            this.asrList.clear();
            return;
        }
    }

    public final void sendMessageNew(String p17, String p18, String p19, java.util.List p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "scene");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "conversationContext");
        int v8 = this.callScriptRequestId.incrementAndGet();
        long v9 = System.currentTimeMillis();
        try {
            okhttp3.Call v0_4 = this.ongoingCallScriptCall;
        } catch (Exception) {
            com.yunke.module_auxiliary.http.bean.CallScriptRequest v11 = new com.yunke.module_auxiliary.http.bean.CallScriptRequest;
            v11(p17, p18, kotlin.collections.CollectionsKt.p(p20), p19, java.util.UUID.randomUUID().toString());
            okhttp3.Call v0_8 = this.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "TAG");
            String v1_5 = new com.google.gson.Gson().toJson(v11);
            com.yunke.module_auxiliary.model.CallingViewModel v2_4 = new StringBuilder("sendMessageNew params=");
            v2_4.append(v1_5);
            com.yunke.module_auxiliary.util.LogUtil.w(v0_8, v2_4.toString());
            okhttp3.Call v0_10 = com.yunke.module_auxiliary.util.AccountUtil.getDomainUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10);
            String v1_8 = okhttp3.HttpUrl.Companion.parse(v0_10);
            if (v1_8 == null) {
                String v1_13 = new char[1];
                v1_13[0] = 47;
                String v1_12 = g.B(kotlin.text.StringsKt.trimEnd(v0_10, v1_13), "/voyah/app/callScript/generate/stream");
            } else {
                String v1_9 = v1_8.newBuilder();
                if (v1_9 == null) {
                } else {
                    String v1_10 = v1_9.encodedPath("/voyah/app/callScript/generate/stream");
                    if (v1_10 == null) {
                    } else {
                        String v1_11 = v1_10.build();
                        if (v1_11 == null) {
                        } else {
                            v1_12 = v1_11.toString();
                            if (v1_12 == null) {
                            }
                        }
                    }
                }
            }
            okhttp3.HttpUrl$Builder v12 = v1_12;
            okhttp3.Call v0_14 = new kotlin.Pair[3];
            v0_14[0] = kotlin.TuplesKt.to("userId", com.yunke.module_auxiliary.util.AccountUtil.getUserId());
            v0_14[1] = kotlin.TuplesKt.to("token", com.yunke.module_auxiliary.util.AccountUtil.getToken());
            v0_14[2] = kotlin.TuplesKt.to("company", com.yunke.module_auxiliary.util.AccountUtil.getCompany());
            java.util.Map v13 = kotlin.collections.MapsKt.mapOf(v0_14);
            StringBuffer v3_1 = new StringBuffer();
            kotlin.jvm.internal.Ref$BooleanRef v4_1 = new kotlin.jvm.internal.Ref$BooleanRef();
            com.yunke.module_auxiliary.http.CallScriptSseClient v14_1 = new com.yunke.module_auxiliary.http.CallScriptSseClient();
            com.yunke.module_auxiliary.model.CallingViewModel$sendMessageNew$2 v15 = new com.yunke.module_auxiliary.model.CallingViewModel$sendMessageNew$2;
            v15(v8, this, v3_1, v4_1, v9);
            this.ongoingCallScriptCall = v14_1.createRequest(v12, v13, v11, v15);
            return;
        }
        if (v0_4 != null) {
            v0_4.cancel();
        }
        this.ongoingCallScriptCall = 0;
        this.chatEndLd.postValue(Boolean.TRUE);
    }
}
