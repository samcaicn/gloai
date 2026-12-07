package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int q = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final com.yunke.helper.utils.MutableLiveDataStatus g;
    private final androidx.lifecycle.MutableLiveData h;
    private final androidx.lifecycle.MutableLiveData i;
    private final kotlin.Lazy j;
    private final kotlin.Lazy k;
    private int l;
    private int m;
    private String n;
    private final java.util.List o;
    private final java.util.Set p;

    static ScriptLibraryViewModel()
    {
        return;
    }

    public ScriptLibraryViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = kotlin.LazyKt.lazy(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$userType$2.a);
        this.k = kotlin.LazyKt.lazy(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$userId$2.a);
        this.l = 1;
        this.m = 10;
        this.n = "";
        this.o = new java.util.ArrayList();
        this.p = new java.util.LinkedHashSet();
        this.l = 1;
        this.m = 10;
        this.x().setValue(com.yunke.login.l0.C().type);
        this.w().setValue(com.yunke.login.l0.C().userId);
        return;
    }

    private final void A(java.util.List p11)
    {
        if (!p11.isEmpty()) {
            String v0_4 = ((String) this.w().getValue());
            android.app.Application v2 = com.yunke.helper.UiApp.mContext;
            if ((v0_4 != null) && (v2 != null)) {
                String v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p11, 10));
                kotlinx.coroutines.CoroutineScope v4_2 = p11.iterator();
                while (v4_2.hasNext()) {
                    v3_1.add(((com.yunke.common.net.entity.ScriptLibraryEntity) v4_2.next()).getId());
                }
                kotlinx.coroutines.CoroutineScope v4_3 = p11.size();
                kotlinx.coroutines.CoroutineDispatcher v5_2 = new StringBuilder();
                v5_2.append("---persistNetworkEntitiesToLocal--START--size=");
                v5_2.append(v4_3);
                v5_2.append("--ids=");
                v5_2.append(v3_1);
                com.yunke.util.j.c("ScriptLibrary", v5_2.toString());
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$persistNetworkEntitiesToLocal$1(v2, p11, v0_4, 0), 2, 0);
                return;
            } else {
                String v11_2 = new StringBuilder();
                v11_2.append("---persistNetworkEntitiesToLocal--userId或appContext为空，跳过--userId=");
                v11_2.append(v0_4);
                v11_2.append("--appContext=");
                v11_2.append(v2);
                com.yunke.util.j.c("ScriptLibrary", v11_2.toString());
                return;
            }
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---persistNetworkEntitiesToLocal--entities为空，跳过");
            return;
        }
    }

    public static final synthetic Object a(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p0, com.yunke.common.net.request.ScriptLibraryBody p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i(p1, p2);
    }

    public static final synthetic java.util.List b(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p0)
    {
        return p0.o;
    }

    public static final synthetic java.util.Set c(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p0)
    {
        return p0.p;
    }

    public static final synthetic Object d(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y(p1);
    }

    public static final synthetic Object e(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.z(p1, p2);
    }

    public static final synthetic void f(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p0, java.util.List p1)
    {
        p0.A(p1);
        return;
    }

    private final Object i(com.yunke.common.net.request.ScriptLibraryBody p4, kotlin.coroutines.Continuation p5)
    {
        Object v0_2 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p5), 1);
        v0_2.initCancellability();
        com.yunke.common.net.d.witchNewWxz().h2(p4).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$fetchScriptListSync$2$1(v0_2));
        Object v4_1 = v0_2.getResult();
        if (v4_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p5);
        }
        return v4_1;
    }

    public static synthetic void t(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.s(p1);
        return;
    }

    private final Object y(kotlin.coroutines.Continuation p8)
    {
        void v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performKeywordOnlySearch$1)) {
            v0_2 = new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performKeywordOnlySearch$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performKeywordOnlySearch$1) p8);
            String v1_10 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performKeywordOnlySearch$1) p8).d;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performKeywordOnlySearch$1) p8).d = (v1_10 - -2147483648);
            }
        }
        void v0_3;
        kotlin.Unit v8_1 = v0_2.b;
        String v1_9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_8 = v0_2.d;
        if (v2_8 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            kotlin.Unit v8_5 = ((String) this.c.getValue());
            if (v8_5 == null) {
                v8_5 = "0";
            }
            String v2_9 = this.n;
            String v5_5 = new StringBuilder();
            v5_5.append("---performKeywordOnlySearch--START--keyword=");
            v5_5.append(v2_9);
            v5_5.append("--groupId=");
            v5_5.append(v8_5);
            com.yunke.util.j.c("ScriptLibrary", v5_5.toString());
            kotlin.Unit v8_7 = new com.yunke.common.net.request.ScriptLibraryBody().setPageNum(1).setPageSize(this.m).setGroupId(v8_5).setKeyword(this.n);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "ScriptLibraryBody()\n    …etKeyword(currentKeyword)");
            v0_2.a = this;
            v0_2.d = 1;
            v8_1 = this.i(v8_7, v0_2);
            if (v8_1 != v1_9) {
                v0_3 = this;
            } else {
                return v1_9;
            }
        } else {
            if (v2_8 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_3 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        kotlin.Unit v8_13;
        kotlin.Unit v8_10 = ((com.yunke.entity.DataEntity) v8_1);
        if (v8_10 == null) {
            v8_13 = 0;
        } else {
            kotlin.Unit v8_12 = ((com.yunke.entity.YunkePageListCountEntity) v8_10.getData());
            if (v8_12 == null) {
            } else {
                v8_13 = v8_12.getPageList();
            }
        }
        if (v8_13 == null) {
            v8_13 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v1_11 = v8_13.size();
        String v2_20 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_13, 10));
        java.util.Set v4_5 = v8_13.iterator();
        while (v4_5.hasNext()) {
            v2_20.add(((com.yunke.common.net.entity.ScriptLibraryEntity) v4_5.next()).getId());
        }
        java.util.Set v4_7 = new StringBuilder();
        v4_7.append("---performKeywordOnlySearch--returned=");
        v4_7.append(v1_11);
        v4_7.append("--ids=");
        v4_7.append(v2_20);
        com.yunke.util.j.c("ScriptLibrary", v4_7.toString());
        if (!v8_13.isEmpty()) {
            v0_3.o.addAll(v8_13);
            String v1_4 = v8_13.iterator();
            while (v1_4.hasNext()) {
                java.util.Set v4_1 = v0_3.p;
                String v2_7 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v1_4.next()).getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "it.id");
                v4_1.add(v2_7);
            }
        }
        v0_3.h.setValue(kotlin.collections.CollectionsKt.toList(v0_3.o));
        String v1_7 = v0_3.o.size();
        String v2_4 = new StringBuilder();
        v2_4.append("---performKeywordOnlySearch--通知UI--size=");
        v2_4.append(v1_7);
        com.yunke.util.j.c("ScriptLibrary", v2_4.toString());
        v0_3.A(v8_13);
        return kotlin.Unit.INSTANCE;
    }

    private final Object z(java.util.List p18, kotlin.coroutines.Continuation p19)
    {
        StringBuilder v2_1;
        if (!(p19 instanceof com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$1)) {
            v2_1 = new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$1(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$1) p19);
            String v3_18 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$1) p19).e;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$1) p19).e = (v3_18 - -2147483648);
            }
        }
        String v8_9;
        StringBuilder v2_2;
        java.util.Set v4_14;
        String v1_5 = v2_1.c;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Set v4_0 = v2_1.e;
        java.util.List v9 = 0;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_5);
            String v1_25 = ((String) this.c.getValue());
            if (v1_25 == null) {
                v1_25 = "0";
            }
            java.util.Set v4_6 = p18.size();
            StringBuilder v11_12 = this.n;
            String v12_3 = new StringBuilder();
            v12_3.append("---performMergedSearch--START--ids=");
            v12_3.append(v4_6);
            v12_3.append("--keyword=");
            v12_3.append(v11_12);
            v12_3.append("--groupId=");
            v12_3.append(v1_25);
            com.yunke.util.j.c("ScriptLibrary", v12_3.toString());
            java.util.Set v4_11 = kotlinx.coroutines.BuildersKt.async$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$idsDeferred$1(this, v1_25, p18, 0), 3, 0);
            String v1_26 = kotlinx.coroutines.BuildersKt.async$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$performMergedSearch$keywordDeferred$1(this, v1_25, 0), 3, 0);
            v2_1.a = this;
            v2_1.b = v1_26;
            v2_1.e = 1;
            java.util.Set v4_13 = v4_11.await(v2_1);
            if (v4_13 != v3_1) {
                v4_14 = v1_26;
                v1_5 = v4_13;
                v8_9 = this;
                String v1_30;
                String v1_27 = ((com.yunke.entity.DataEntity) v1_5);
                if (v1_27 == null) {
                    v1_30 = 0;
                } else {
                    String v1_29 = ((com.yunke.entity.YunkePageListCountEntity) v1_27.getData());
                    if (v1_29 == null) {
                    } else {
                        v1_30 = v1_29.getPageList();
                    }
                }
                if (v1_30 == null) {
                    v1_30 = kotlin.collections.CollectionsKt.emptyList();
                }
                StringBuilder v11_15 = v1_30.size();
                String v12_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_30, 10));
                StringBuilder v13_0 = v1_30.iterator();
                while (v13_0.hasNext()) {
                    v12_6.add(((com.yunke.common.net.entity.ScriptLibraryEntity) v13_0.next()).getId());
                }
                StringBuilder v13_2 = new StringBuilder();
                v13_2.append("---performMergedSearch--idsResult--returned=");
                v13_2.append(v11_15);
                v13_2.append("--ids=");
                v13_2.append(v12_6);
                com.yunke.util.j.c("ScriptLibrary", v13_2.toString());
                if (!v1_30.isEmpty()) {
                    v8_9.o.addAll(v1_30);
                    String v1_1 = v1_30.iterator();
                    while (v1_1.hasNext()) {
                        String v12_1 = v8_9.p;
                        StringBuilder v11_11 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v1_1.next()).getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_11, "it.id");
                        v12_1.add(v11_11);
                    }
                    v8_9.h.setValue(kotlin.collections.CollectionsKt.toList(v8_9.o));
                    String v1_4 = v8_9.o.size();
                    StringBuilder v11_8 = new StringBuilder();
                    v11_8.append("---performMergedSearch--通知UI#1(本地ids)--size=");
                    v11_8.append(v1_4);
                    com.yunke.util.j.c("ScriptLibrary", v11_8.toString());
                }
                v2_1.a = v8_9;
                v2_1.b = 0;
                v2_1.e = 2;
                v1_5 = v4_14.await(v2_1);
                if (v1_5 != v3_1) {
                    v2_2 = v8_9;
                } else {
                    return v3_1;
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_14 = ((kotlinx.coroutines.Deferred) v2_1.b);
                v8_9 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_5);
                }
            }
        }
        String v1_9 = ((com.yunke.entity.DataEntity) v1_5);
        if (v1_9 != null) {
            String v1_11 = ((com.yunke.entity.YunkePageListCountEntity) v1_9.getData());
            if (v1_11 != null) {
                v9 = v1_11.getPageList();
            }
        }
        if (v9 == null) {
            v9 = kotlin.collections.CollectionsKt.emptyList();
        }
        String v1_13 = new java.util.ArrayList();
        String v3_2 = v9.iterator();
        while (v3_2.hasNext()) {
            java.util.Set v4_5 = v3_2.next();
            boolean v7_4 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v4_5);
            if ((v7_4.getId() != null) && (!v2_2.p.contains(v7_4.getId()))) {
                v1_13.add(v4_5);
            }
        }
        String v3_3 = v9.size();
        java.util.Set v4_2 = v1_13.size();
        boolean v7_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9, 10));
        StringBuilder v6_2 = v9.iterator();
        while (v6_2.hasNext()) {
            v7_1.add(((com.yunke.common.net.entity.ScriptLibraryEntity) v6_2.next()).getId());
        }
        StringBuilder v6_4 = new StringBuilder();
        v6_4.append("---performMergedSearch--keywordResult--returned=");
        v6_4.append(v3_3);
        v6_4.append("--newToAdd=");
        v6_4.append(v4_2);
        v6_4.append("--keywordIds=");
        v6_4.append(v7_1);
        com.yunke.util.j.c("ScriptLibrary", v6_4.toString());
        if (!v1_13.isEmpty()) {
            v2_2.o.addAll(v1_13);
            String v1_14 = v1_13.iterator();
            while (v1_14.hasNext()) {
                java.util.Set v4_4 = v2_2.p;
                String v3_17 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v1_14.next()).getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "it.id");
                v4_4.add(v3_17);
            }
        }
        v2_2.h.setValue(kotlin.collections.CollectionsKt.toList(v2_2.o));
        String v1_17 = v2_2.o.size();
        String v3_13 = new StringBuilder();
        v3_13.append("---performMergedSearch--通知UI#2(合并后)--size=");
        v3_13.append(v1_17);
        com.yunke.util.j.c("ScriptLibrary", v3_13.toString());
        String v1_20 = v2_2.A(v9).o.size();
        StringBuilder v2_8 = new StringBuilder();
        v2_8.append("---performMergedSearch--END--merged=");
        v2_8.append(v1_20);
        com.yunke.util.j.c("ScriptLibrary", v2_8.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final void B(java.util.List p9)
    {
        java.util.List v0_4;
        this.l = 1;
        this.i.setValue(Boolean.TRUE);
        this.o.clear();
        this.p.clear();
        if (p9 == 0) {
            v0_4 = kotlin.collections.CollectionsKt.emptyList();
        } else {
            java.util.List v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p9, 10));
            String v1_2 = p9.iterator();
            while (v1_2.hasNext()) {
                v0_2.add(((com.yunke.repository.entity.ScriptLibraryRawResult) v1_2.next()).getGroupId());
            }
            v0_4 = kotlin.collections.CollectionsKt.distinct(v0_2);
            if (v0_4 == null) {
            }
        }
        int v9_1;
        this.b.setValue(v0_4);
        this.n = kotlin.text.StringsKt.trim(this.n).toString();
        String v1_9 = this.w().getValue();
        kotlinx.coroutines.CoroutineScope v2_1 = this.n;
        int v3_1 = this.c.getValue();
        if (p9 == 0) {
            v9_1 = 0;
        } else {
            v9_1 = p9.size();
        }
        int v4_0 = v0_4.size();
        com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$searchKeys$1 v5_1 = new StringBuilder();
        v5_1.append("---searchKeys--START--userId=");
        v5_1.append(v1_9);
        v5_1.append("--keyword=");
        v5_1.append(v2_1);
        v5_1.append("--groupId=");
        v5_1.append(v3_1);
        v5_1.append("--localHit=");
        v5_1.append(v9_1);
        v5_1.append("--localIds=");
        v5_1.append(v4_0);
        v5_1.append("--localIdsDetail=");
        v5_1.append(v0_4);
        com.yunke.util.j.c("ScriptLibrary", v5_1.toString());
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$searchKeys$1(v0_4, this, 0), 3, 0);
        return;
    }

    public final void C(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.n = p2;
        return;
    }

    public final void D(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.c.setValue(p2);
        return;
    }

    public final void E(com.yunke.common.net.request.MaterialLabelSettingBody p6)
    {
        if (p6 != null) {
            com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$updateGroup$1 v0_2 = p6.getHideGroups();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "body.hideGroups");
            com.yunke.common.net.request.ScriptGroupSettingBody v1_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
            com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$updateGroup$1 v0_0 = v0_2.iterator();
            while (v0_0.hasNext()) {
                com.yunke.common.net.request.ScriptGroupUpdateBody v3_2 = ((com.yunke.common.net.request.MaterialGroupIdBody) v0_0.next());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "it");
                v1_3.add(this.g(v3_2));
            }
            retrofit2.Call v6_1 = p6.getAuGroups();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "body.auGroups");
            com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$updateGroup$1 v0_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_1, 10));
            retrofit2.Call v6_2 = v6_1.iterator();
            while (v6_2.hasNext()) {
                com.yunke.common.net.request.ScriptGroupSettingBody v2_5 = ((com.yunke.common.net.request.MaterialGroupIdBody) v6_2.next());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "it");
                v0_4.add(this.g(v2_5));
            }
            com.yunke.common.net.d.witchNewWxz().A(new com.yunke.common.net.request.ScriptGroupSettingBody().setHideGroups(v1_3).setVisibleGroups(v0_4)).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$updateGroup$1(this));
            return;
        } else {
            return;
        }
    }

    public void extras(android.os.Bundle p5)
    {
        int v2_1;
        super.extras(p5);
        androidx.lifecycle.MutableLiveData v0_0 = this.d;
        Integer v1_1 = 0;
        if (p5 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = p5.getString("type", "0");
        }
        v0_0.setValue(v2_1);
        androidx.lifecycle.MutableLiveData v0_1 = this.e;
        if (p5 != 0) {
            v1_1 = Integer.valueOf(p5.getInt("platform", 0));
        }
        v0_1.setValue(v1_1);
        return;
    }

    public final com.yunke.common.net.request.ScriptGroupUpdateBody g(com.yunke.common.net.request.MaterialGroupIdBody p4)
    {
        Integer v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "group");
        com.yunke.common.net.request.ScriptGroupUpdateBody v0_2 = new com.yunke.common.net.request.ScriptGroupUpdateBody();
        Integer v1_3 = p4.getId();
        if ((v1_3 != null) && (v1_3.length() != 0)) {
            Integer v1_0 = p4.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "group.id");
            v1_2 = Integer.valueOf(Integer.parseInt(v1_0));
        } else {
            v1_2 = 0;
        }
        v0_2.setId(v1_2);
        v0_2.setName(p4.getName());
        return v0_2;
    }

    public final int getPageNum()
    {
        return this.l;
    }

    public final int getPageSize()
    {
        return this.m;
    }

    public final void h(com.yunke.common.net.entity.ScriptLibraryEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        if (!android.text.TextUtils.isEmpty(p2.getId())) {
            this.g.setValue(p2);
            com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$deleteScript$1 v0_1 = new com.yunke.common.net.entity.StringIdEntity();
            v0_1.setId(p2.getId());
            com.yunke.common.net.d.witchNewWxz().j2(v0_1).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$deleteScript$1(this));
            return;
        } else {
            return;
        }
    }

    public final void j()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        retrofit2.Call v1_3 = new com.yunke.common.net.entity.ScriptGroupEntity();
        v1_3.setId(0);
        v1_3.setName("全部");
        v1_3.setAdd(Boolean.TRUE);
        v0_1.add(v1_3);
        com.yunke.common.net.d.witchNewWxz().p().enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$getAllGroup$1(v0_1, this));
        return;
    }

    public final String k()
    {
        return this.n;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus l()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData m()
    {
        return this.f;
    }

    public final androidx.lifecycle.MutableLiveData n()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData o()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData p()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData q()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData r()
    {
        return this.a;
    }

    public final void s(boolean p7)
    {
        if ((p7 == 0) && (kotlin.jvm.internal.Intrinsics.areEqual(this.i.getValue(), Boolean.TRUE))) {
            if (this.n.length() != 0) {
                this.l = (this.l + 1);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel$getScriptList$1(this, 0), 3, 0);
            } else {
                return;
            }
        }
        return;
    }

    public final void setPageNum(int p1)
    {
        this.l = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.m = p1;
        return;
    }

    public final androidx.lifecycle.MutableLiveData u()
    {
        return this.h;
    }

    public final androidx.lifecycle.MutableLiveData v()
    {
        return this.i;
    }

    public final androidx.lifecycle.MutableLiveData w()
    {
        return ((androidx.lifecycle.MutableLiveData) this.k.getValue());
    }

    public final androidx.lifecycle.MutableLiveData x()
    {
        return ((androidx.lifecycle.MutableLiveData) this.j.getValue());
    }
}
