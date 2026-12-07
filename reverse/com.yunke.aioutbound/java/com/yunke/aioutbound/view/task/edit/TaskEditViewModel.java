package com.yunke.aioutbound.view.task.edit;
public final class TaskEditViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public boolean g;
    public java.util.List h;
    public java.util.List i;
    public long j;
    public long k;
    public boolean l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;
    public final java.util.ArrayList q;
    public final java.util.ArrayList r;
    public final java.util.ArrayList s;
    public final java.util.ArrayList t;
    public final java.util.ArrayList u;
    public final java.util.ArrayList v;
    public java.util.List w;
    public String x;
    public String y;
    public java.util.List z;

    public TaskEditViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.h = kotlin.collections.CollectionsKt.emptyList();
        this.i = kotlin.collections.CollectionsKt.emptyList();
        this.q = new java.util.ArrayList();
        this.r = new java.util.ArrayList();
        this.s = new java.util.ArrayList();
        this.t = new java.util.ArrayList();
        this.u = new java.util.ArrayList();
        this.v = new java.util.ArrayList();
        this.w = kotlin.collections.CollectionsKt.emptyList();
        this.x = "";
        this.y = "";
        this.z = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.task.edit.TaskEditViewModel p6, Long p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        kotlin.jvm.internal.Ref$ObjectRef v0_1;
        p6.getClass();
        if (!(p8 instanceof com.yunke.aioutbound.view.task.edit.a)) {
            v0_1 = new com.yunke.aioutbound.view.task.edit.a(p6, p8);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.task.edit.a) p8);
            boolean v1_3 = ((com.yunke.aioutbound.view.task.edit.a) p8).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.task.edit.a) p8).label = (v1_3 - -2147483648);
            }
        }
        kotlin.jvm.internal.Ref$ObjectRef v0_4;
        kotlin.jvm.internal.Ref$ObjectRef v7_1;
        java.util.Iterator v8_1 = v0_1.result;
        boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v2_0 = v0_1.label;
        String v3_0 = 0;
        if (v2_0 == null) {
            java.util.Iterator v8_2 = s12.p(v8_1);
            v8_2.element = "";
            v0_1.L$0 = p7;
            v0_1.L$1 = v8_2;
            v0_1.label = 1;
            kotlin.jvm.internal.Ref$ObjectRef v0_3 = qe.N(qe.a, 2, v0_1);
            if (v0_3 != v1_1) {
                v0_4 = p7;
                v7_1 = v8_2;
                v8_1 = v0_3;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_1.L$1);
                v0_4 = ((Long) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        java.util.Iterator v8_3 = ((com.yunke.lib_http.bean.ResultBean) v8_1);
        if (v8_3.getSuccess()) {
            boolean v1_6;
            boolean v1_5 = ((com.yunke.lib_http.bean.ListPageBean) v8_3.getData());
            if (!v1_5) {
                java.util.Iterator v8_5 = ((com.yunke.lib_http.bean.ListPageBean) v8_3.getData());
                if (v8_5 != null) {
                    v3_0 = v8_5.getData();
                }
                if (v3_0 != null) {
                    v1_6 = v3_0;
                } else {
                    v1_6 = kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                v1_6 = v1_5.getList();
                if (!v1_6) {
                }
            }
            java.util.Iterator v8_7 = ((Iterable) v1_6);
            java.util.ArrayList v2_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v8_7));
            java.util.Iterator v8_8 = v8_7.iterator();
            while (v8_8.hasNext()) {
                String v3_5 = ((com.yunke.module_api.bean.TagTemplateBean) v8_8.next());
                v3_5.setSelect(kotlin.jvm.internal.Intrinsics.areEqual(v0_4, v3_5.getId()));
                if (v3_5.isSelect()) {
                    String v3_6 = v3_5.getName();
                    if (v3_6 == null) {
                        v3_6 = ((String) v7_1.element);
                    }
                    v7_1.element = v3_6;
                }
                v2_5.add(kotlin.Unit.INSTANCE);
            }
            p6.f.postValue(v1_6);
        }
        return v7_1.element;
    }

    public static final Object c(com.yunke.aioutbound.view.task.edit.TaskEditViewModel p6, Long p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        kotlin.jvm.internal.Ref$ObjectRef v0_1;
        p6.getClass();
        if (!(p8 instanceof com.yunke.aioutbound.view.task.edit.b)) {
            v0_1 = new com.yunke.aioutbound.view.task.edit.b(p6, p8);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.task.edit.b) p8);
            boolean v1_3 = ((com.yunke.aioutbound.view.task.edit.b) p8).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.task.edit.b) p8).label = (v1_3 - -2147483648);
            }
        }
        kotlin.jvm.internal.Ref$ObjectRef v7_1;
        kotlin.jvm.internal.Ref$ObjectRef v0_4;
        java.util.Iterator v8_1 = v0_1.result;
        boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v2_0 = v0_1.label;
        String v3_0 = 0;
        if (v2_0 == null) {
            java.util.Iterator v8_2 = s12.p(v8_1);
            v8_2.element = "";
            v0_1.L$0 = p7;
            v0_1.L$1 = v8_2;
            v0_1.label = 1;
            kotlin.jvm.internal.Ref$ObjectRef v0_2 = qe.N(qe.a, 1, v0_1);
            if (v0_2 != v1_1) {
                v0_4 = p7;
                v7_1 = v8_2;
                v8_1 = v0_2;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_1.L$1);
                v0_4 = ((Long) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        java.util.Iterator v8_3 = ((com.yunke.lib_http.bean.ResultBean) v8_1);
        if (v8_3.getSuccess()) {
            boolean v1_6;
            boolean v1_5 = ((com.yunke.lib_http.bean.ListPageBean) v8_3.getData());
            if (!v1_5) {
                java.util.Iterator v8_5 = ((com.yunke.lib_http.bean.ListPageBean) v8_3.getData());
                if (v8_5 != null) {
                    v3_0 = v8_5.getData();
                }
                if (v3_0 != null) {
                    v1_6 = v3_0;
                } else {
                    v1_6 = kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                v1_6 = v1_5.getList();
                if (!v1_6) {
                }
            }
            java.util.Iterator v8_7 = ((Iterable) v1_6);
            java.util.ArrayList v2_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v8_7));
            java.util.Iterator v8_8 = v8_7.iterator();
            while (v8_8.hasNext()) {
                String v3_5 = ((com.yunke.module_api.bean.TagTemplateBean) v8_8.next());
                v3_5.setSelect(kotlin.jvm.internal.Intrinsics.areEqual(v0_4, v3_5.getId()));
                if (v3_5.isSelect()) {
                    String v3_6 = v3_5.getName();
                    if (v3_6 == null) {
                        v3_6 = ((String) v7_1.element);
                    }
                    v7_1.element = v3_6;
                }
                v2_5.add(kotlin.Unit.INSTANCE);
            }
            p6.e.postValue(v1_6);
        }
        return v7_1.element;
    }

    public static final Object d(com.yunke.aioutbound.view.task.edit.TaskEditViewModel p8, kotlin.coroutines.jvm.internal.ContinuationImpl p9)
    {
        String v0_1;
        p8.getClass();
        if (!(p9 instanceof com.yunke.aioutbound.view.task.edit.c)) {
            v0_1 = new com.yunke.aioutbound.view.task.edit.c(p8, p9);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.task.edit.c) p9);
            String v1_3 = ((com.yunke.aioutbound.view.task.edit.c) p9).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.task.edit.c) p9).label = (v1_3 - -2147483648);
            }
        }
        String v9_3 = v0_1.result;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_1.label;
        Object v3_0 = 0;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v9_3);
                v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p8);
                v0_1.I$0 = 0;
                v0_1.label = 1;
                qe.a.getClass();
                v9_3 = qe.t().getSeaAuthList(v0_1);
                if (v9_3 != v1_2) {
                    String v9_8 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v9_3));
                } else {
                    return v1_2;
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_3);
                }
            }
        } catch (String v9_6) {
            v9_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_6));
        }
        if (kotlin.Result.isSuccess-impl(v9_8)) {
            String v0_11 = ((java.util.List) ((com.yunke.lib_http.bean.ResultBean) v9_8).getData());
            if (v0_11 == null) {
                v0_11 = kotlin.collections.CollectionsKt.emptyList();
            }
            p8.w = v0_11;
            String v0_13 = ((Iterable) v0_11).iterator();
            while (v0_13.hasNext()) {
                String v1_5 = v0_13.next();
                long v2_6 = ((com.yunke.module_api.bean.SeaAuthBean) v1_5).getId();
                if ((v2_6 != 0) && (v2_6.longValue() == -1)) {
                    v3_0 = v1_5;
                    break;
                }
            }
            Object v3_2 = ((com.yunke.module_api.bean.SeaAuthBean) v3_0);
            if (v3_2 == null) {
                v3_2 = ((com.yunke.module_api.bean.SeaAuthBean) kotlin.collections.CollectionsKt.firstOrNull(p8.w));
            }
            String v1_6;
            String v0_2 = "";
            if (v3_2 == null) {
                v1_6 = "";
            } else {
                v1_6 = String.valueOf(v3_2.getId());
            }
            p8.x = v1_6;
            if (v3_2 != null) {
                String v1_0 = v3_2.getSeaName();
                if (v1_0 != null) {
                    v0_2 = v1_0;
                }
            }
            p8.y = v0_2;
            p8.d.postValue(v3_2);
        }
        String v9_1 = kotlin.Result.exceptionOrNull-impl(v9_8);
        if (v9_1 != null) {
            kotlin.Unit v8_1 = p8.getTAG();
            v8_1.getClass();
            ec4.n("loadSeaAuthList error: ", v9_1.getMessage(), v8_1);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final java.util.ArrayList e(android.content.Context p19)
    {
        p19.getClass();
        this.f();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if (((java.util.Collection) this.z).isEmpty()) {
            String v3_9;
            String v3_6 = p19.getString(com.yunke.lib_common.R$string.oneself);
            v3_6.getClass();
            int v6_1 = p19.getString(com.yunke.lib_common.R$string.high_intention);
            v6_1.getClass();
            java.util.ArrayList v7_8 = com.yunke.aioutbound.bean.ClueTypeEnum.HIGH_INTENTION;
            int v5_1 = new com.yunke.aioutbound.bean.ClueSwitchBean(v6_1, v7_8.getType());
            int v6_2 = com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES;
            v5_1.setSeasType(v6_2.getType());
            v5_1.setText(v3_6);
            v5_1.setNoAllocateAllowed(0);
            v2_1.add(v5_1);
            java.util.ArrayList v8_9 = p19.getString(com.yunke.lib_common.R$string.medium_intention);
            v8_9.getClass();
            String v9_11 = com.yunke.aioutbound.bean.ClueTypeEnum.MEDIUM_INTENTION;
            int v5_8 = new com.yunke.aioutbound.bean.ClueSwitchBean(v8_9, v9_11.getType());
            v5_8.setSeasType(v6_2.getType());
            v5_8.setText(v3_6);
            v5_8.setNoAllocateAllowed(0);
            v2_1.add(v5_8);
            int v5_10 = p19.getString(com.yunke.lib_common.R$string.low_intention);
            v5_10.getClass();
            java.util.ArrayList v8_14 = com.yunke.aioutbound.bean.ClueTypeEnum.LOW_INTENTION;
            String v3_35 = new com.yunke.aioutbound.bean.ClueSwitchBean(v5_10, v8_14.getType());
            int v5_11 = com.yunke.aioutbound.bean.SeasTypeEnum.HIGH_SEAS;
            v3_35.setSeasType(v5_11.getType());
            v3_35.setText(this.y);
            v3_35.setNoAllocateAllowed(1);
            v2_1.add(v3_35);
            int v10_23 = p19.getString(com.yunke.lib_common.R$string.unclear_intention);
            v10_23.getClass();
            int v11_19 = com.yunke.aioutbound.bean.ClueTypeEnum.UNCLEAR_INTENTION;
            String v3_39 = new com.yunke.aioutbound.bean.ClueSwitchBean(v10_23, v11_19.getType());
            int v10_24 = com.yunke.aioutbound.bean.SeasTypeEnum.NO_ALLOCATE;
            v3_39.setSeasType(v10_24.getType());
            com.yunke.aioutbound.bean.ClueSwitchBean v12_16 = p19.getString(com.yunke.lib_common.R$string.no_allocate);
            v12_16.getClass();
            v3_39.setText(v12_16);
            v3_39.setNoAllocateAllowed(1);
            v2_1.add(v3_39);
            com.yunke.aioutbound.bean.ClueSwitchBean v12_19 = p19.getString(com.yunke.lib_common.R$string.no_intention);
            v12_19.getClass();
            int v13_2 = com.yunke.aioutbound.bean.ClueTypeEnum.NO_INTENTIONAL_CLUE;
            String v3_42 = new com.yunke.aioutbound.bean.ClueSwitchBean(v12_19, v13_2.getType());
            v3_42.setSeasType(v10_24.getType());
            com.yunke.aioutbound.bean.ClueSwitchBean v12_1 = p19.getString(com.yunke.lib_common.R$string.no_allocate);
            v12_1.getClass();
            v3_42.setText(v12_1);
            v3_42.setNoAllocateAllowed(1);
            v2_1.add(v3_42);
            com.yunke.aioutbound.bean.ClueSwitchBean v12_4 = p19.getString(com.yunke.lib_common.R$string.other_clue_label);
            v12_4.getClass();
            boolean v14_0 = com.yunke.aioutbound.bean.ClueTypeEnum.OTHER_CLUES;
            String v3_1 = new com.yunke.aioutbound.bean.ClueSwitchBean(v12_4, v14_0.getType());
            v3_1.setSeasType(v10_24.getType());
            int v1_1 = p19.getString(com.yunke.lib_common.R$string.no_allocate);
            v1_1.getClass();
            v3_1.setText(v1_1);
            v3_1.setNoAllocateAllowed(1);
            v2_1.add(v3_1);
            int v1_3 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
            this.g(v7_8.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {v1_3})), v6_2);
            this.g(v9_11.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {v1_3})), v6_2);
            int v1_6 = v8_14.getType();
            if (this.x.length() <= 0) {
                v3_9 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {""}));
            } else {
                v3_9 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {this.x}));
            }
            this.g(v1_6, v3_9, v5_11);
            this.g(v11_19.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {""})), v10_24);
            this.g(v13_2.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {""})), v10_24);
            this.g(v14_0.getType(), kotlin.collections.CollectionsKt.arrayListOf(new String[] {""})), v10_24);
            return v2_1;
        } else {
            String v3_19 = ((Iterable) this.z);
            java.util.ArrayList v7_3 = new java.util.LinkedHashMap();
            String v3_20 = v3_19.iterator();
            while (v3_20.hasNext()) {
                java.util.ArrayList v8_11 = v3_20.next();
                String v9_18 = Integer.valueOf(((com.yunke.module_api.bean.TaskClueBean) v8_11).getClueType());
                int v10_15 = v7_3.get(v9_18);
                if (v10_15 == 0) {
                    v10_15 = new java.util.ArrayList();
                    v7_3.put(v9_18, v10_15);
                }
                ((java.util.List) v10_15).add(v8_11);
            }
            String v3_22 = v7_3.entrySet().iterator();
            while (v3_22.hasNext()) {
                java.util.ArrayList v7_10 = ((java.util.Map$Entry) v3_22.next());
                java.util.ArrayList v8_10 = ((Number) v7_10.getKey()).intValue();
                java.util.ArrayList v7_12 = ((java.util.List) v7_10.getValue());
                String v9_10 = com.yunke.aioutbound.bean.SeasTypeEnum.getEntries().iterator();
                while (v9_10.hasNext()) {
                    int v10_12 = v9_10.next();
                    if (((com.yunke.aioutbound.bean.SeasTypeEnum) v10_12).getType() == ((com.yunke.module_api.bean.TaskClueBean) kotlin.collections.CollectionsKt.first(v7_12)).getSeasType()) {
                    }
                    int v10_13 = ((com.yunke.aioutbound.bean.SeasTypeEnum) v10_12);
                    if (v10_13 != 0) {
                        java.util.ArrayList v7_13 = ((Iterable) v7_12);
                        String v9_13 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v7_13));
                        java.util.ArrayList v7_14 = v7_13.iterator();
                        while (v7_14.hasNext()) {
                            int v11_18 = ((com.yunke.module_api.bean.TaskClueBean) v7_14.next()).getUserId();
                            if (v11_18 == 0) {
                                v11_18 = "";
                            }
                            v9_13.add(v11_18);
                        }
                        if (v9_13.isEmpty()) {
                            v9_13 = kotlin.collections.CollectionsKt.listOf("");
                        }
                        this.g(v8_10, new java.util.ArrayList(((java.util.Collection) v9_13)), v10_13);
                    }
                    String v3_24 = ((Iterable) this.z);
                    java.util.ArrayList v7_6 = new java.util.HashSet();
                    java.util.ArrayList v8_2 = new java.util.ArrayList();
                    String v3_25 = v3_24.iterator();
                    while (v3_25.hasNext()) {
                        String v9_8 = v3_25.next();
                        if (v7_6.add(Integer.valueOf(((com.yunke.module_api.bean.TaskClueBean) v9_8).getClueType()))) {
                            v8_2.add(v9_8);
                        }
                    }
                    String v3_26 = v8_2.size();
                    java.util.ArrayList v7_7 = 0;
                    while (v7_7 < v3_26) {
                        int v11_10;
                        int v10_1;
                        String v9_1 = v8_2.get(v7_7);
                        v7_7++;
                        String v9_2 = ((com.yunke.module_api.bean.TaskClueBean) v9_1);
                        int v10_0 = v9_2.getClueType();
                        if (v10_0 != com.yunke.aioutbound.bean.ClueTypeEnum.HIGH_INTENTION.getType()) {
                            if (v10_0 != com.yunke.aioutbound.bean.ClueTypeEnum.MEDIUM_INTENTION.getType()) {
                                if (v10_0 != com.yunke.aioutbound.bean.ClueTypeEnum.LOW_INTENTION.getType()) {
                                    if (v10_0 != com.yunke.aioutbound.bean.ClueTypeEnum.UNCLEAR_INTENTION.getType()) {
                                        if (v10_0 != com.yunke.aioutbound.bean.ClueTypeEnum.NO_INTENTIONAL_CLUE.getType()) {
                                            v10_1 = com.yunke.lib_common.R$string.other_clue_label;
                                        } else {
                                            v10_1 = com.yunke.lib_common.R$string.no_intention;
                                        }
                                    } else {
                                        v10_1 = com.yunke.lib_common.R$string.unclear_intention;
                                    }
                                } else {
                                    v10_1 = com.yunke.lib_common.R$string.low_intention;
                                }
                                v11_10 = 1;
                            } else {
                                v10_1 = com.yunke.lib_common.R$string.medium_intention;
                                v11_10 = 0;
                            }
                        } else {
                            v10_1 = com.yunke.lib_common.R$string.high_intention;
                        }
                        String v9_7;
                        int v17_0;
                        int v10_2 = p19.getString(v10_1);
                        v10_2.getClass();
                        com.yunke.aioutbound.bean.ClueSwitchBean v12_9 = new com.yunke.aioutbound.bean.ClueSwitchBean(v10_2, v9_2.getClueType());
                        v12_9.setSeasType(v9_2.getSeasType());
                        int v10_4 = v12_9.getClueType();
                        int v13_1 = v12_9.getSeasType();
                        String v9_3 = v9_2.getUserId();
                        if (v13_1 != com.yunke.aioutbound.bean.SeasTypeEnum.NO_ALLOCATE.getType()) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_3, "-1")) {
                                String v9_6 = new StringBuilder();
                                boolean v14_5 = ((Iterable) this.z);
                                java.util.ArrayList v15_2 = new java.util.ArrayList();
                                boolean v14_6 = v14_5.iterator();
                                while (v14_6.hasNext()) {
                                    int v6_6 = v14_6.next();
                                    if (((com.yunke.module_api.bean.TaskClueBean) v6_6).getClueType() == v10_4) {
                                        v15_2.add(v6_6);
                                    }
                                }
                                int v5_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v15_2));
                                int v6_4 = v15_2.size();
                                int v10_5 = 0;
                                while (v10_5 < v6_4) {
                                    boolean v14_7 = v15_2.get(v10_5);
                                    v10_5++;
                                    boolean v14_8 = ((com.yunke.module_api.bean.TaskClueBean) v14_7);
                                    int v17_1 = v3_26;
                                    if (v14_8.getSeasType() == v13_1) {
                                        String v3_30 = v14_8.getUserName();
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_30, com.yunke.lib_http.account.AccountManage.INSTANCE.getUserName())) {
                                            v3_30 = p19.getString(com.yunke.lib_common.R$string.oneself);
                                            v3_30.getClass();
                                        }
                                        v9_6.append(v3_30);
                                        v9_6.append(",");
                                    }
                                    v5_3.add(kotlin.Unit.INSTANCE);
                                    v3_26 = v17_1;
                                }
                                v17_0 = v3_26;
                                if (v9_6.length() <= 0) {
                                    v9_7 = v9_6.toString();
                                } else {
                                    v9_7 = v9_6.toString().substring(0, (v9_6.length() - 1));
                                }
                            } else {
                                v9_7 = this.y;
                                v17_0 = v3_26;
                            }
                        } else {
                            v17_0 = v3_26;
                            v9_7 = "";
                        }
                        v12_9.setText(v9_7);
                        v12_9.setNoAllocateAllowed(v11_10);
                        v2_1.add(v12_9);
                        v3_26 = v17_0;
                    }
                    return v2_1;
                }
                v10_12 = 0;
            }
        }
    }

    public final void f()
    {
        this.q.clear();
        this.r.clear();
        this.s.clear();
        this.t.clear();
        this.u.clear();
        this.v.clear();
        return;
    }

    public final void g(int p6, java.util.ArrayList p7, com.yunke.aioutbound.bean.SeasTypeEnum p8)
    {
        java.util.ArrayList v5_1;
        p7.getClass();
        p8.getClass();
        if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.HIGH_INTENTION.getType()) {
            if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.MEDIUM_INTENTION.getType()) {
                if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.LOW_INTENTION.getType()) {
                    if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.UNCLEAR_INTENTION.getType()) {
                        if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.NO_INTENTIONAL_CLUE.getType()) {
                            if (p6 == com.yunke.aioutbound.bean.ClueTypeEnum.OTHER_CLUES.getType()) {
                                v5_1 = this.v;
                                v5_1.clear();
                                int v0_9 = p7.size();
                                int v1 = 0;
                                while (v1 < v0_9) {
                                    String v2_0 = p7.get(v1);
                                    v1++;
                                    v5_1.add(new com.yunke.module_api.bean.CallTaskClueAllocatesBean(((String) v2_0), p8.getType(), p6));
                                }
                            }
                        } else {
                            v5_1 = this.u;
                        }
                    } else {
                        v5_1 = this.t;
                    }
                } else {
                    v5_1 = this.s;
                }
            } else {
                v5_1 = this.r;
            }
        } else {
            v5_1 = this.q;
        }
        return;
    }
}
