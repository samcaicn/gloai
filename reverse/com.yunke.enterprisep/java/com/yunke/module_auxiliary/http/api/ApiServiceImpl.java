package com.yunke.module_auxiliary.http.api;
public final class ApiServiceImpl extends com.yunke.module_auxiliary.http.api.BaseApiService {
    public static final com.yunke.module_auxiliary.http.api.ApiServiceImpl INSTANCE = None;
    private static final String OPENING_MESSAGE = "开场白";
    private static final kotlin.Lazy mApiService$delegate;

    public static ApiServiceImpl()
    {
        com.yunke.module_auxiliary.http.api.ApiServiceImpl.INSTANCE = new com.yunke.module_auxiliary.http.api.ApiServiceImpl();
        com.yunke.module_auxiliary.http.api.ApiServiceImpl.mApiService$delegate = kotlin.LazyKt.lazy(new x.a(11));
        return;
    }

    private ApiServiceImpl()
    {
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.api.ApiService a()
    {
        return com.yunke.module_auxiliary.http.api.ApiServiceImpl.mApiService_delegate$lambda$0();
    }

    private final com.yunke.module_auxiliary.http.api.ApiService getMApiService()
    {
        return ((com.yunke.module_auxiliary.http.api.ApiService) com.yunke.module_auxiliary.http.api.ApiServiceImpl.mApiService$delegate.getValue());
    }

    private static final com.yunke.module_auxiliary.http.api.ApiService mApiService_delegate$lambda$0()
    {
        String v1 = com.yunke.module_auxiliary.util.AccountUtil.getDomainUrl();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "getDomainUrl(...)");
        return ((com.yunke.module_auxiliary.http.api.ApiService) com.yunke.module_auxiliary.http.HttpClient.INSTANCE.create(com.yunke.module_auxiliary.http.api.ApiService, v1));
    }

    public final Object analysis(String p4, java.util.List p5, com.yunke.module_auxiliary.http.bean.MetadataBean p6, kotlin.coroutines.Continuation p7)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("stream", kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
        v0_1.put("model", "salescopilot-voyah");
        v0_1.put("messages", p5);
        v0_1.put("metadata", p6);
        return this.getMApiService().analysis(g.j("Bearer ", p4), this.getResponseBody(v0_1), p7);
    }

    public final Object check(kotlin.coroutines.Continuation p2)
    {
        return this.getMApiService().check(p2);
    }

    public final Object getPlanCustomer(String p3, kotlin.coroutines.Continuation p4)
    {
        okhttp3.RequestBody v0_1 = new java.util.HashMap();
        v0_1.put("cellPhone", p3);
        v0_1.put("companyCode", com.yunke.module_auxiliary.util.AccountUtil.getCompany());
        return this.getMApiService().getPlanCustomer(this.getResponseBody(v0_1), p4);
    }

    public final Object getToken(kotlin.coroutines.Continuation p2)
    {
        return this.getMApiService().getToken(p2);
    }

    public final Object incomingCall(String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("phone", p3);
        v0_1.put("customerId", p4);
        return this.getMApiService().incomingCall(this.getResponseBody(v0_1), p5);
    }

    public final Object openAnalysis(String p15, String p16, String p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest v6 = new com.yunke.module_auxiliary.http.bean.VoyahOpeningRequest;
        com.yunke.module_auxiliary.http.api.ApiServiceImpl v2_1 = kotlin.collections.CollectionsKt.listOf(new com.yunke.module_auxiliary.http.bean.MessageBean("开场白", "user"));
        okhttp3.RequestBody v3_2 = new com.yunke.module_auxiliary.http.bean.VoyahOpeningMetadata;
        v3_2(p16, p17, 0, 0, 12, 0);
        v6(0, v2_1, v3_2, 1, 0);
        return this.getMApiService().openingOnly(g.j("Bearer ", p15), this.getResponseBody(v6), p18);
    }

    public final Object saveAIAsr(String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        v0_1.put("callActionId", p3);
        v0_1.put("aiAsr", p4);
        return this.getMApiService().saveAIAsr(this.getResponseBody(v0_1), p5);
    }
}
