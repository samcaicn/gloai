package com.yunke.auxiliary.http.api;
public final class ApiServiceImpl extends com.yunke.auxiliary.http.api.BaseApiService {
    public static final com.yunke.auxiliary.http.api.ApiServiceImpl INSTANCE;
    private static volatile com.yunke.auxiliary.http.api.ApiService cachedApiService;
    private static volatile String cachedBaseUrl;

    static ApiServiceImpl()
    {
        com.yunke.auxiliary.http.api.ApiServiceImpl.INSTANCE = new com.yunke.auxiliary.http.api.ApiServiceImpl();
        return;
    }

    private ApiServiceImpl()
    {
        return;
    }

    private final com.yunke.auxiliary.http.api.ApiService apiService()
    {
        try {
            Throwable v0_2 = kotlin.Result.constructor-impl(com.yunke.auxiliary.util.AccountUtil.getDomainUrl());
        } catch (Throwable v0_7) {
            v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        }
        if (kotlin.Result.isFailure-impl(v0_2)) {
            v0_2 = 0;
        }
        Throwable v0_4 = this.normalizeBaseUrl(((String) v0_2));
        com.yunke.auxiliary.http.api.ApiService v1_1 = com.yunke.auxiliary.http.api.ApiServiceImpl.cachedApiService;
        if ((v1_1 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.auxiliary.http.api.ApiServiceImpl.cachedBaseUrl, v0_4))) {
            try {
                com.yunke.auxiliary.http.api.ApiService v1_2 = com.yunke.auxiliary.http.api.ApiServiceImpl.cachedApiService;
            } catch (Throwable v0_5) {
                throw v0_5;
            }
            if ((v1_2 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.auxiliary.http.api.ApiServiceImpl.cachedBaseUrl, v0_4))) {
                v1_2 = ((com.yunke.auxiliary.http.api.ApiService) com.yunke.auxiliary.http.HttpClient.INSTANCE.create(com.yunke.auxiliary.http.api.ApiService, v0_4));
                com.yunke.auxiliary.http.api.ApiServiceImpl.cachedBaseUrl = v0_4;
                com.yunke.auxiliary.http.api.ApiServiceImpl.cachedApiService = v1_2;
            } else {
            }
            return v1_2;
        } else {
            return v1_1;
        }
    }

    private final String normalizeBaseUrl(String p5)
    {
        String v5_1;
        if (p5 == null) {
            v5_1 = "https://ykphone.yunkecn.com/";
        } else {
            v5_1 = kotlin.text.StringsKt.trim(((CharSequence) p5)).toString();
            if (v5_1 == null) {
            } else {
                if ((((CharSequence) v5_1).length() <= 0) || (kotlin.text.StringsKt.equals(v5_1, "null", 1))) {
                    v5_1 = 0;
                }
                if (v5_1 == null) {
                }
            }
        }
        if (!kotlin.text.StringsKt.endsWith$default(v5_1, "/", 0, 2, 0)) {
            return new StringBuilder().append(v5_1).append("/").toString();
        } else {
            return v5_1;
        }
    }

    public final Object aiAnalysisChat(String p3, String p4, java.util.List p5, com.yunke.auxiliary.http.bean.BusinessMetadataBean p6, kotlin.coroutines.Continuation p7)
    {
        java.util.Map v0_2 = ((java.util.Map) new java.util.HashMap());
        v0_2.put("model", p4);
        v0_2.put("messages", p5);
        v0_2.put("stream", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
        v0_2.put("metadata", p6);
        v0_2.put("comment", "实时沟通辅助-挂机弹屏");
        return this.apiService().aiAnalysis(new StringBuilder("Bearer ").append(p3).toString(), this.getResponseBody(v0_2), p7);
    }

    public final retrofit2.Call checkAiRealtimeAssist()
    {
        return this.apiService().checkAiRealtimeAssist(this.getResponseBody("{}"));
    }

    public final Object getApiKey(kotlin.coroutines.Continuation p7)
    {
        com.yunke.auxiliary.http.api.ApiService v0_1 = new java.util.HashMap();
        okhttp3.RequestBody v1_1 = ((java.util.Map) v0_1);
        v1_1.put("company_code", com.yunke.auxiliary.util.AccountUtil.getCompany());
        v1_1.put("captcha", com.yunke.auxiliary.util.AccountUtil.getToken());
        v1_1.put("user_id", com.yunke.auxiliary.util.AccountUtil.getUserId());
        v1_1.put("source", kotlin.coroutines.jvm.internal.Boxing.boxInt(3));
        v1_1.put("url", com.yunke.auxiliary.util.AccountUtil.getBaseDomain());
        com.yunke.auxiliary.util.LogUtil.w("ApiServiceImpl", new StringBuilder("getApiKey请求参数: company_code=").append(v0_1.get("company_code")).append(", url=").append(v0_1.get("url")).append(", source=").append(v0_1.get("source")).toString());
        return this.apiService().getApiKey(this.getResponseBody(v1_1), p7);
    }

    public final Object getPlanCustomer(String p3, kotlin.coroutines.Continuation p4)
    {
        okhttp3.RequestBody v0_3 = ((java.util.Map) new java.util.HashMap());
        v0_3.put("cellPhone", p3);
        v0_3.put("companyCode", com.yunke.auxiliary.util.AccountUtil.getCompany());
        return this.apiService().getPlanCustomer(this.getResponseBody(v0_3), p4);
    }

    public final Object saveAIAsr(String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        java.util.Map v0_2 = ((java.util.Map) new java.util.HashMap());
        v0_2.put("callActionId", p3);
        v0_2.put("aiAsr", p4);
        return this.apiService().saveAIAsr(this.getResponseBody(v0_2), p5);
    }
}
