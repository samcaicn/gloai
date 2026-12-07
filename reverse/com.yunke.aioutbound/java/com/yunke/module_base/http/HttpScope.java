package com.yunke.module_base.http;
public final class HttpScope {
    public static final com.yunke.module_base.http.HttpScope INSTANCE;

    static HttpScope()
    {
        com.yunke.module_base.http.HttpScope.INSTANCE = new com.yunke.module_base.http.HttpScope();
        return;
    }

    private HttpScope()
    {
        return;
    }

    public static synthetic kotlin.Unit a(com.yunke.lib_http.bean.ApiException p0)
    {
        return com.yunke.module_base.http.HttpScope.httpRequest$lambda$0(p0);
    }

    public static synthetic void httpRequest$default(com.yunke.module_base.http.HttpScope p10, kotlin.jvm.functions.Function2 p11, kotlin.jvm.functions.Function1 p12, kotlin.jvm.functions.Function1 p13, boolean p14, String p15, androidx.lifecycle.MutableLiveData p16, androidx.lifecycle.MutableLiveData p17, androidx.lifecycle.MutableLiveData p18, int p19, Object p20)
    {
        if ((p19 & 4) != 0) {
            p13 = new q81(9);
        }
        if ((p19 & 8) != 0) {
            p14 = 0;
        }
        String v6;
        if ((p19 & 16) == 0) {
            v6 = p15;
        } else {
            v6 = "正在请求...";
        }
        p10.httpRequest(p11, p12, p13, p14, v6, p16, p17, p18);
        return;
    }

    private static final kotlin.Unit httpRequest$lambda$0(com.yunke.lib_http.bean.ApiException p0)
    {
        p0.getClass();
        return kotlin.Unit.INSTANCE;
    }

    public final void cancel()
    {
        return;
    }

    public final Object executeResponse(com.yunke.lib_http.bean.ResultBean p2, kotlin.jvm.functions.Function3 p3, kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v1_0 = new com.yunke.module_base.http.HttpScope$executeResponse$2;
        v1_0(p2, p3, 0);
        kotlin.Unit v1_1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(v1_0, p4);
        if (v1_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v1_1;
        }
    }

    public final Object executeResponseResultBean2(com.yunke.lib_http.bean.ResultBean p2, kotlin.jvm.functions.Function3 p3, kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v1_0 = new com.yunke.module_base.http.HttpScope$executeResponseResultBean2$2;
        v1_0(p2, p3, 0);
        kotlin.Unit v1_1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(v1_0, p4);
        if (v1_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v1_1;
        }
    }

    public final void httpRequest(kotlin.jvm.functions.Function2 p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function1 p14, boolean p15, String p16, androidx.lifecycle.MutableLiveData p17, androidx.lifecycle.MutableLiveData p18, androidx.lifecycle.MutableLiveData p19)
    {
        p12.getClass();
        p13.getClass();
        p14.getClass();
        p16.getClass();
        p17.getClass();
        p18.getClass();
        p19.getClass();
        kotlinx.coroutines.CoroutineScope v9 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO());
        kotlinx.coroutines.BuildersKt.launch$default(v9, 0, 0, new com.yunke.module_base.http.HttpScope$httpRequest$2(p15, p17, p16, p12, p18, p13, p14, p19, v9, 0), 3, 0);
        return;
    }
}
