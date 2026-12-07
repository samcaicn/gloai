package com.yunke.aioutbound.view.knowledge;
public final class KnowledgeViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final java.util.ArrayList g;
    public int h;
    public int i;
    public kotlinx.coroutines.Job j;
    public String k;

    public KnowledgeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new java.util.ArrayList();
        this.k = "";
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.knowledge.KnowledgeViewModel p11, kotlin.coroutines.jvm.internal.ContinuationImpl p12)
    {
        String v2_1;
        String v0_0 = p11.d;
        String v1_0 = p11.g;
        if (!(p12 instanceof com.yunke.aioutbound.view.knowledge.a)) {
            v2_1 = new com.yunke.aioutbound.view.knowledge.a(p11, p12);
        } else {
            v2_1 = ((com.yunke.aioutbound.view.knowledge.a) p12);
            kotlin.Unit v3_2 = ((com.yunke.aioutbound.view.knowledge.a) p12).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.knowledge.a) p12).label = (v3_2 - -2147483648);
            }
        }
        kotlin.Triple v4_3;
        kotlin.Pair v12_5 = v2_1.result;
        kotlin.Unit v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Triple v4_0 = v2_1.label;
        String v5_0 = 0;
        try {
            if (v4_0 == null) {
                kotlin.ResultKt.throwOnFailure(v12_5);
                if (p11.h >= v1_0.size()) {
                    kotlin.Pair v12_22 = p11.getToastLd();
                    String v0_3 = p11.getContext();
                    if (v0_3 != null) {
                        v5_0 = v0_3.getString(com.yunke.lib_common.R$string.upload_all_success, new Object[] {kotlin.coroutines.jvm.internal.Boxing.boxInt(p11.i)}));
                    }
                    v12_22.postValue(v5_0);
                    p11.d(1);
                    v3_1 = kotlin.Unit.INSTANCE;
                } else {
                    kotlin.Pair v12_24 = v1_0.get(p11.h);
                    v12_24.getClass();
                    v4_3 = ((java.io.File) v12_24);
                    v0_0.postValue(new kotlin.Triple(kotlin.coroutines.jvm.internal.Boxing.boxInt(p11.h), kotlin.coroutines.jvm.internal.Boxing.boxInt(p11.i), v4_3.getName()));
                    kotlin.Pair v12_2 = qe.a;
                    v2_1.L$0 = v4_3;
                    v2_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p11);
                    v2_1.I$0 = 0;
                    v2_1.label = 1;
                    v12_2.getClass();
                    v12_5 = qe.t().addDocument(okhttp3.MultipartBody$Part.Companion.createFormData("documentFile", v4_3.getName(), v12_2.getResponseBody(v4_3)), v2_1);
                    if (v12_5 == v3_1) {
                    } else {
                        kotlin.Pair v12_8 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v12_5));
                        Integer v7_4;
                        if (!kotlin.Result.isFailure-impl(v12_8)) {
                            v7_4 = v12_8;
                        } else {
                            v7_4 = 0;
                        }
                        Integer v7_5 = ((com.yunke.lib_http.bean.ResultBean) v7_4);
                        if ((v7_5 != null) && (v7_5.getSuccess())) {
                            try {
                                kotlin.Result.constructor-impl(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_3.delete()));
                            } catch (kotlin.Pair v12_16) {
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v12_16));
                            }
                            kotlin.Pair v12_19 = (p11.h + 1);
                            p11.h = v12_19;
                            v0_0.postValue(new kotlin.Triple(kotlin.coroutines.jvm.internal.Boxing.boxInt(v12_19), kotlin.coroutines.jvm.internal.Boxing.boxInt(p11.i), ""));
                        } else {
                            if (v7_5 == null) {
                                kotlin.Pair v12_9 = kotlin.Result.exceptionOrNull-impl(v12_8);
                                if (v12_9 != null) {
                                    v5_0 = v12_9.getLocalizedMessage();
                                }
                            } else {
                                String v0_1 = v7_5.getMessage();
                                if (v0_1 != null) {
                                    v5_0 = v0_1;
                                }
                            }
                            kotlin.Pair v12_10 = p11.getTAG();
                            v12_10.getClass();
                            s12.v("上传失败 ", v4_3.getName(), ": ", v5_0, v12_10);
                            kotlin.Pair v12_11 = v4_3.getName();
                            v12_11.getClass();
                            p11.e.postValue(kotlin.TuplesKt.to(v12_11, v5_0));
                            v3_1 = kotlin.Unit.INSTANCE;
                        }
                    }
                }
            } else {
                if (v4_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v4_3 = ((java.io.File) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v12_5);
                }
            }
        } catch (kotlin.Pair v12_6) {
            v12_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v12_6));
        }
        return v3_1;
    }

    public final void c()
    {
        java.util.ArrayList v4_1 = this.g;
        int v0 = v4_1.size();
        int v1 = 0;
        while (v1 < v0) {
            Object v2_5 = v4_1.get(v1);
            v1++;
            try {
                kotlin.Result.constructor-impl(Boolean.valueOf(((java.io.File) v2_5).delete()));
            } catch (Object v2_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_3));
            }
        }
        v4_1.clear();
        return;
    }

    public final void d(boolean p12)
    {
        int v2 = this.h;
        int v4 = this.i;
        this.c();
        this.h = 0;
        this.i = 0;
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new n32(p12, v2, this, v4, 0), 2, 0);
        return;
    }

    public final void e(boolean p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new o32(p7, this, 0), 2, 0);
        return;
    }

    public final void f(java.util.List p9)
    {
        p9.getClass();
        if (!p9.isEmpty()) {
            String v1_2 = 0;
            if (p9.size() <= 100) {
                this.c();
                this.h = 0;
                this.i = p9.size();
                this.j = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new q32(this, p9, 0), 2, 0);
                return;
            } else {
                kotlinx.coroutines.Job v9_2 = this.getToastLd();
                android.content.Context v8_1 = this.getContext();
                if (v8_1 != null) {
                    v1_2 = v8_1.getString(com.yunke.lib_common.R$string.upload_max_batch_tips, new Object[] {Integer.valueOf(100)}));
                }
                v9_2.postValue(v1_2);
                return;
            }
        } else {
            return;
        }
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.e(1);
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.e(1);
        return;
    }
}
