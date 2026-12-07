package com.yunke.auxiliary.model;
public final class CallingViewModel {
    public static final com.yunke.auxiliary.model.CallingViewModel$Companion Companion;
    private static final com.google.gson.Gson gson;
    private final String DONE;
    private final String TAG;
    private final java.util.List analysisChatList;
    private java.util.List asrList;
    private final androidx.lifecycle.MutableLiveData chatEndLd;
    private final androidx.lifecycle.MutableLiveData chatLd;
    private final androidx.lifecycle.MutableLiveData customerLd;
    private final androidx.lifecycle.MutableLiveData errorLd;
    private String mApiKey;
    private final androidx.lifecycle.MutableLiveData metadataLd;
    private okhttp3.Call ongoingSseCall;
    private final androidx.lifecycle.MutableLiveData resultLd;
    private long startAsrTime;
    private final androidx.lifecycle.MutableLiveData tokenLd;
    private final kotlinx.coroutines.CoroutineScope viewScope;

    static CallingViewModel()
    {
        com.yunke.auxiliary.model.CallingViewModel.Companion = new com.yunke.auxiliary.model.CallingViewModel$Companion(0);
        com.yunke.auxiliary.model.CallingViewModel.gson = new com.google.gson.Gson();
        return;
    }

    public CallingViewModel()
    {
        this.TAG = "CallingViewModel";
        this.viewScope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(((kotlin.coroutines.CoroutineContext) kotlinx.coroutines.Dispatchers.getIO())));
        this.DONE = "[DONE]";
        this.errorLd = new androidx.lifecycle.MutableLiveData();
        this.chatLd = new androidx.lifecycle.MutableLiveData();
        this.tokenLd = new androidx.lifecycle.MutableLiveData();
        this.chatEndLd = new androidx.lifecycle.MutableLiveData();
        this.resultLd = new androidx.lifecycle.MutableLiveData();
        this.customerLd = new androidx.lifecycle.MutableLiveData();
        this.metadataLd = new androidx.lifecycle.MutableLiveData();
        this.mApiKey = "";
        this.asrList = ((java.util.List) new java.util.ArrayList());
        this.analysisChatList = ((java.util.List) new java.util.ArrayList());
        return;
    }

    public static final synthetic void access$addAIAsrBean(com.yunke.auxiliary.model.CallingViewModel p0, String p1)
    {
        p0.addAIAsrBean(p1);
        return;
    }

    public static final synthetic java.util.List access$getAsrList$p(com.yunke.auxiliary.model.CallingViewModel p0)
    {
        return p0.asrList;
    }

    public static final synthetic String access$getDONE$p(com.yunke.auxiliary.model.CallingViewModel p0)
    {
        return p0.DONE;
    }

    public static final synthetic com.google.gson.Gson access$getGson$cp()
    {
        return com.yunke.auxiliary.model.CallingViewModel.gson;
    }

    public static final synthetic String access$getMApiKey$p(com.yunke.auxiliary.model.CallingViewModel p0)
    {
        return p0.mApiKey;
    }

    public static final synthetic String access$getTAG$p(com.yunke.auxiliary.model.CallingViewModel p0)
    {
        return p0.TAG;
    }

    public static final synthetic void access$setMApiKey$p(com.yunke.auxiliary.model.CallingViewModel p0, String p1)
    {
        p0.mApiKey = p1;
        return;
    }

    public static final synthetic void access$setOngoingSseCall$p(com.yunke.auxiliary.model.CallingViewModel p0, okhttp3.Call p1)
    {
        p0.ongoingSseCall = p1;
        return;
    }

    private final void addAIAsrBean(String p12)
    {
        if (this.startAsrTime != 0) {
            this.addAsrBean(new com.yunke.auxiliary.bean.AIAsrBean(this.startAsrTime, System.currentTimeMillis(), 0, p12));
            this.startAsrTime = 0;
        }
        return;
    }

    public final void addAnalysisChat(com.yunke.auxiliary.bean.ChatBean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "bean");
        this.analysisChatList.add(p2);
        return;
    }

    public final void addAsrBean(com.yunke.auxiliary.bean.AIAsrBean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "bean");
        java.util.List v0_2 = this.TAG;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "TAG");
        com.yunke.auxiliary.util.LogUtil.w(v0_2, new StringBuilder("asr=").append(p4).toString());
        this.asrList.add(p4);
        return;
    }

    public final void analysis(java.util.List p9)
    {
        if (com.yunke.auxiliary.AuxiliaryUtil.isAutoSummaryEnabled()) {
            if ((((java.util.Collection) p9) != null) && (!((java.util.Collection) p9).isEmpty())) {
                kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, ((kotlin.coroutines.CoroutineContext) kotlinx.coroutines.Dispatchers.getIO()), 0, ((kotlin.jvm.functions.Function2) new com.yunke.auxiliary.model.CallingViewModel$analysis$1(p9, this, 0)), 2, 0);
                return;
            } else {
                String v9_1 = this.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "TAG");
                com.yunke.auxiliary.util.LogUtil.w(v9_1, "analysis, chatList is null, return");
                return;
            }
        } else {
            String v9_2 = this.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "TAG");
            com.yunke.auxiliary.util.LogUtil.w(v9_2, "analysis, isAutoSummaryEnabled is false, return");
            return;
        }
    }

    public final void clearAsrList()
    {
        this.asrList.clear();
        this.analysisChatList.clear();
        return;
    }

    public final void getAiAuxiliaryApiKey()
    {
        kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, ((kotlin.coroutines.CoroutineContext) kotlinx.coroutines.Dispatchers.getIO()), 0, ((kotlin.jvm.functions.Function2) new com.yunke.auxiliary.model.CallingViewModel$getAiAuxiliaryApiKey$1(this, 0)), 2, 0);
        return;
    }

    public final java.util.List getAnalysisChatList()
    {
        return ((java.util.List) new java.util.ArrayList(((java.util.Collection) this.analysisChatList)));
    }

    public final String getApiKey()
    {
        return this.mApiKey;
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

    public final androidx.lifecycle.MutableLiveData getMetadataLd()
    {
        return this.metadataLd;
    }

    public final void getPlanCustomer(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "phone");
        kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, ((kotlin.coroutines.CoroutineContext) kotlinx.coroutines.Dispatchers.getIO()), 0, ((kotlin.jvm.functions.Function2) new com.yunke.auxiliary.model.CallingViewModel$getPlanCustomer$1(p8, this, 0)), 2, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData getResultLd()
    {
        return this.resultLd;
    }

    public final androidx.lifecycle.MutableLiveData getTokenLd()
    {
        return this.tokenLd;
    }

    public final void saveAIAsr(String p8)
    {
        if ((p8 == null) || (((CharSequence) p8).length() <= 0)) {
            this.asrList.clear();
            return;
        } else {
            try {
                kotlinx.coroutines.BuildersKt.launch$default(this.viewScope, ((kotlin.coroutines.CoroutineContext) kotlinx.coroutines.Dispatchers.getIO()), 0, ((kotlin.jvm.functions.Function2) new com.yunke.auxiliary.model.CallingViewModel$saveAIAsr$1(p8, this, 0)), 2, 0);
                return;
            } catch (Exception v0_5) {
                v0_5.printStackTrace();
                return;
            }
        }
    }

    public final void sendMessage(String p6, String p7, String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userName");
        try {
            String v1_5 = this.ongoingSseCall;
        } catch (Exception) {
            if (!android.text.TextUtils.isEmpty(((CharSequence) this.mApiKey))) {
                this.startAsrTime = System.currentTimeMillis();
                String v1_4 = com.yunke.auxiliary.AuxiliaryUtil.getAiAgentId();
                java.util.Map v3_2 = ((CharSequence) v1_4);
                if (v3_2 != null) {
                    if (v3_2.length() != 0) {
                        java.util.Map v3_6 = ((java.util.Map) new java.util.LinkedHashMap());
                        v3_6.put("message", p6);
                        v3_6.put("stream", Boolean.valueOf(1));
                        v3_6.put("user_id", p7);
                        v3_6.put("user_phone", p8);
                        v3_6.put("user_name", p9);
                        v3_6.put("comment", "实时沟通辅助");
                        v3_6.put("metadata", kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("reply_style", com.yunke.auxiliary.AuxiliaryUtil.getReplyRefineLevelString())));
                        if (((CharSequence) p10) != null) {
                            if (((CharSequence) p10).length() != 0) {
                                v3_6.put("conversation_id", p10);
                            }
                        }
                        String v7_13 = this.TAG;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_13, "TAG");
                        com.yunke.auxiliary.util.LogUtil.w(v7_13, new StringBuilder("sendMessage params=").append(v3_6).toString());
                        String v7_15 = new kotlin.jvm.internal.Ref$ObjectRef();
                        v7_15.element = new StringBuffer();
                        this.ongoingSseCall = new com.yunke.auxiliary.http.SSEClient().createSSERequest(new StringBuilder("https://middleware.yunke.ai/api/v1/agents/").append(v1_4).append("/chat?type=3").toString(), this.mApiKey, v3_6, ((com.yunke.auxiliary.http.SSEClient$SSEListener) new com.yunke.auxiliary.model.CallingViewModel$sendMessage$1(this, v7_15, p6)));
                        return;
                    }
                }
                okhttp3.Call v6_2 = this.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "TAG");
                com.yunke.auxiliary.util.LogUtil.w(v6_2, "sendMessage: agent_id 为空，无法请求智能体对话");
                return;
            } else {
                okhttp3.Call v6_3 = this.TAG;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "TAG");
                com.yunke.auxiliary.util.LogUtil.w(v6_3, "智能体请求失败，ApiKey为空");
                return;
            }
        }
        if (v1_5 != null) {
            v1_5.cancel();
        }
        this.chatEndLd.postValue(Boolean.valueOf(1));
    }
}
