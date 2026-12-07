package com.yunke.aioutbound.view.script;
public final class ScriptDetailViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public dt2 k;
    public com.yunke.module_db.bean.ScriptGroupDbBean l;
    public com.yunke.module_db.bean.ScriptListDbBean m;
    public long n;
    public int o;

    public ScriptDetailViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = new androidx.lifecycle.MutableLiveData();
        this.o = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final kotlin.Unit b(com.yunke.aioutbound.view.script.ScriptDetailViewModel p3)
    {
        Boolean v0_3;
        Boolean v0_0 = p3.m;
        if (v0_0 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_0.getId();
        }
        com.yunke.module_db.manage.ScriptTagDbManage.INSTANCE.deleteScript(v0_3);
        com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE.deleteFormScript(v0_3);
        com.yunke.module_db.manage.ScriptListDbManage.INSTANCE.delete(v0_3);
        p3.h.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
        return kotlin.Unit.INSTANCE;
    }

    public static final Object c(com.yunke.aioutbound.view.script.ScriptDetailViewModel p11, o p12, boolean p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        tz3 v0_1;
        p11.getClass();
        if (!(p14 instanceof com.yunke.aioutbound.view.script.a)) {
            v0_1 = new com.yunke.aioutbound.view.script.a(p11, p14);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.script.a) p14);
            Object v1_2 = ((com.yunke.aioutbound.view.script.a) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.script.a) p14).label = (v1_2 - -2147483648);
            }
        }
        dt2 v14_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_1.label;
        String v3_0 = 0;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v0_1.L$0 = p12;
            v0_1.Z$0 = p13;
            v0_1.label = 1;
            v14_1 = p11.g(v0_1);
            if (v14_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p13 = v0_1.Z$0;
                p12 = ((o) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v14_1);
            }
        }
        if (((Boolean) v14_1).booleanValue()) {
            dt2 v14_4 = p11.k;
            if (v14_4 != null) {
                v14_4.c(p12.f());
                v14_4.e = new tz3(p11, p12, p13);
            }
            return kotlin.Unit.INSTANCE;
        } else {
            p11.getDismissLoading().postValue(0);
            androidx.lifecycle.MutableLiveData v12_3 = p11.getTipMsgLd();
            kotlin.Unit v11_3 = p11.getContext();
            if (v11_3 != null) {
                v3_0 = v11_3.getString(com.yunke.lib_common.R$string.voice_clone_asr_failed_retry);
            }
            v12_3.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v3_0, 0, 0, 13, 0));
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final Object d(com.yunke.aioutbound.view.script.ScriptDetailViewModel p16, String p17, String p18, kotlin.coroutines.jvm.internal.ContinuationImpl p19)
    {
        com.yunke.module_db.manage.ScriptListDbManage v2_3;
        p16.getClass();
        if (!(p19 instanceof com.yunke.aioutbound.view.script.b)) {
            v2_3 = new com.yunke.aioutbound.view.script.b(p16, p19);
        } else {
            v2_3 = ((com.yunke.aioutbound.view.script.b) p19);
            int v3_8 = ((com.yunke.aioutbound.view.script.b) p19).label;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.script.b) p19).label = (v3_8 - -2147483648);
            }
        }
        Object v1_3 = v2_3.result;
        int v3_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.module_api.service.ApiService v4_0 = v2_3.label;
        long v6 = 0;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_3);
            if ((p17.length() != 0) && (p18.length() != 0)) {
                com.yunke.module_api.service.ApiService v4_2;
                Object v1_6 = qe.a;
                com.yunke.module_api.service.ApiService v4_1 = p16.m;
                if (v4_1 == null) {
                    v4_2 = 0;
                } else {
                    v4_2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(v4_1.getServerId());
                }
                String v9_3;
                String v9_2 = p16.l;
                if (v9_2 == null) {
                    v9_3 = 0;
                } else {
                    v9_3 = v9_2.getServerId();
                }
                v2_3.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p17);
                v2_3.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p18);
                v2_3.label = 1;
                java.util.HashMap v5_1 = ee.t(v1_6);
                if ((v4_2 != null) && (v4_2.longValue() > 0)) {
                    v5_1.put("id", v4_2);
                }
                v5_1.put("groupId", kotlin.coroutines.jvm.internal.Boxing.boxLong(v9_3));
                v5_1.put("question", p17);
                v5_1.put("answer", p18);
                v1_3 = qe.t().faqEdit(v1_6.getResponseBody(v5_1), v2_3);
                if (v1_3 == v3_7) {
                    return v3_7;
                }
            } else {
                p16.getDismissLoading().postValue(0);
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                com.yunke.module_db.manage.ScriptListDbManage v2 = ((String) v2_3.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
            }
        }
        Object v1_8 = ((com.yunke.lib_http.bean.ResultBean) v1_3);
        if (!v1_8.getSuccess()) {
            p16.getTipMsgLd().postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v1_8.getMessage(), 0, 0, 13, 0));
        } else {
            com.yunke.module_db.manage.ScriptListDbManage v2_0 = p16.m;
            if (v2_0 != null) {
                int v3_2;
                int v3_1 = ((com.yunke.module_api.bean.GroupApiBean) v1_8.getData());
                if (v3_1 == 0) {
                    v3_2 = 0;
                } else {
                    v3_2 = v3_1.getId();
                }
                v2_0.setServerId(v3_2);
            }
            int v3_4;
            int v3_3 = p16.m;
            if (v3_3 == 0) {
                v3_4 = 0;
            } else {
                v3_4 = kotlin.coroutines.jvm.internal.Boxing.boxLong(v3_3.getId());
            }
            Object v1_2 = ((com.yunke.module_api.bean.GroupApiBean) v1_8.getData());
            if (v1_2 != null) {
                v6 = v1_2.getId();
            }
            com.yunke.module_db.manage.ScriptListDbManage.INSTANCE.updateServerId(v3_4, v6);
        }
        p16.getDismissLoading().postValue(0);
        return kotlin.Unit.INSTANCE;
    }

    public static final StringBuilder e(com.yunke.aioutbound.view.script.ScriptDetailViewModel p4)
    {
        p4.getClass();
        StringBuilder v0_1 = new StringBuilder();
        java.util.Iterator v4_2 = com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE.queryByScript(p4.n);
        if (v4_2 != null) {
            java.util.Iterator v4_3 = ((Iterable) v4_2);
            java.util.ArrayList v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_3));
            java.util.Iterator v4_1 = v4_3.iterator();
            while (v4_1.hasNext()) {
                v0_1.append(((com.yunke.module_db.bean.ScriptRecordDbBean) v4_1.next()).getTextContent());
                v0_1.append("\n");
                v1_0.add(v0_1);
            }
        }
        return v0_1;
    }

    public static final StringBuilder f(com.yunke.aioutbound.view.script.ScriptDetailViewModel p4)
    {
        p4.getClass();
        StringBuilder v0_1 = new StringBuilder();
        java.util.Iterator v4_2 = com.yunke.module_db.manage.ScriptTagDbManage.INSTANCE.query(p4.n);
        if (v4_2 != null) {
            java.util.Iterator v4_3 = ((Iterable) v4_2);
            java.util.ArrayList v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_3));
            java.util.Iterator v4_1 = v4_3.iterator();
            while (v4_1.hasNext()) {
                v0_1.append(((com.yunke.module_db.bean.ScriptTagDbBean) v4_1.next()).getName());
                v0_1.append("\n");
                v1_0.add(v0_1);
            }
        }
        return v0_1;
    }

    public final Object g(kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        com.yunke.aioutbound.view.script.c v0_2;
        if (!(p5 instanceof com.yunke.aioutbound.view.script.c)) {
            v0_2 = new com.yunke.aioutbound.view.script.c(this, p5);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.script.c) p5);
            Object v1_2 = ((com.yunke.aioutbound.view.script.c) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.script.c) p5).label = (v1_2 - -2147483648);
            }
        }
        Boolean v4_1;
        Object v5_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            if (this.k == null) {
                this.k = new dt2();
            }
            Object v5_5 = this.k;
            if (v5_5 == null) {
                v4_1 = 0;
            } else {
                Boolean v4_2 = this.getContext();
                v4_2.getClass();
                v0_2.label = 1;
                v5_1 = v5_5.b(v4_2, v0_2);
                if (v5_1 != v1_1) {
                    v4_1 = ((Boolean) v5_1).booleanValue();
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_1);
    }

    public final void loadData(android.content.Context p7)
    {
        p7.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new vz3(this, 0), 2, 0);
        return;
    }
}
