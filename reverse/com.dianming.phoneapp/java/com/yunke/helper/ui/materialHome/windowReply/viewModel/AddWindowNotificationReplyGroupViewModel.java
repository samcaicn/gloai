package com.yunke.helper.ui.materialHome.windowReply.viewModel;
public final class AddWindowNotificationReplyGroupViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int g = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;

    static AddWindowNotificationReplyGroupViewModel()
    {
        return;
    }

    public AddWindowNotificationReplyGroupViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.yunke.common.net.d.witchNewWxz().o2(new com.yunke.common.net.request.IdBody().id(p3)).enqueue(new com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$deleteAutoReply$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.e;
    }

    public final String c()
    {
        int v0_2 = ((com.yunke.common.net.entity.AutoReplyEntity) this.e.getValue());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.getId();
        }
    }

    public final int d()
    {
        int v0_2 = ((com.yunke.common.net.entity.AutoReplyEntity) this.e.getValue());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.getStatus();
        }
    }

    public final java.util.List e(java.util.List p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "accurateList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "fuzzlist");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        if (!p4.isEmpty()) {
            int v1_0 = new com.yunke.common.net.request.AutoReplyKeys();
            v1_0.setMatchMode(2);
            v1_0.setKeyword(p4.toString());
            v0_3.add(v1_0);
        }
        if (!p5.isEmpty()) {
            com.yunke.common.net.request.AutoReplyKeys v4_4 = new com.yunke.common.net.request.AutoReplyKeys();
            v4_4.setMatchMode(1);
            v4_4.setKeyword(p5.toString());
            v0_3.add(v4_4);
        }
        return v0_3;
    }

    public void extras(android.os.Bundle p4)
    {
        super.extras(p4);
        if (p4 != null) {
            this.c.setValue(p4.getString("type", "1"));
            this.f.setValue(Boolean.valueOf(p4.getBoolean("enterprise", 0)));
            this.e.setValue(((com.yunke.common.net.entity.AutoReplyEntity) p4.getSerializable("data")));
            String v0_3 = this.f.getValue();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("--isEnterprise.value--");
            v1_4.append(v0_3);
            com.yunke.util.LogUtils.a.c(v1_4.toString());
        }
        return;
    }

    public final java.util.List f(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        p2.remove("添加关键词");
        return p2;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.c;
    }

    public final java.util.List j(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "materialData");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            boolean v3_2;
            String v1_1 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_1.next());
            com.yunke.common.net.entity.AutoReplyMsgsEntity v2_1 = new com.yunke.common.net.entity.AutoReplyMsgsEntity();
            boolean v3_0 = v1_1.getType();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "it.type");
            boolean v3_1 = kotlin.text.StringsKt.toIntOrNull(v3_0);
            if (!v3_1) {
                v3_2 = 1;
            } else {
                v3_2 = v3_1.intValue();
            }
            v2_1.setType(v3_2);
            v2_1.setContent(v1_1.getContent());
            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getType(), "5")) {
                v2_1.setDesc(v1_1.getFileName());
            }
            v0_2.add(v2_1);
        }
        return v0_2;
    }

    public final androidx.lifecycle.MutableLiveData k()
    {
        return this.d;
    }

    public final void l()
    {
        androidx.lifecycle.MutableLiveData v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.ArrayList v2_8 = ((com.yunke.common.net.entity.AutoReplyEntity) this.e.getValue());
        if (v2_8 != null) {
            java.util.ArrayList v2_0 = v2_8.getKeywords();
            if (v2_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "keywords");
                java.util.Iterator v3_2 = new java.util.ArrayList();
                java.util.List v4_0 = v2_0.iterator();
                while (v4_0.hasNext()) {
                    int v5_8 = v4_0.next();
                    if (((com.yunke.common.net.entity.KeywordsReplyEntity) v5_8).getMatchMode() == 2) {
                        v3_2.add(v5_8);
                    }
                }
                java.util.List v4_2 = new java.util.ArrayList();
                java.util.Iterator v3_3 = v3_2.iterator();
                while(true) {
                    java.util.List v6_0 = 0;
                    if (!v3_3.hasNext()) {
                        break;
                    }
                    int v5_7 = ((com.yunke.common.net.entity.KeywordsReplyEntity) v3_3.next()).getKeyword();
                    if (v5_7 != 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "keyword");
                        v6_0 = this.p(v5_7);
                    }
                    if (v6_0 == null) {
                        v6_0 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    kotlin.collections.CollectionsKt.addAll(v4_2, v6_0);
                }
                v0_1.addAll(v4_2);
                java.util.Iterator v3_5 = new java.util.ArrayList();
                java.util.ArrayList v2_1 = v2_0.iterator();
                while (v2_1.hasNext()) {
                    java.util.List v4_9 = v2_1.next();
                    if (((com.yunke.common.net.entity.KeywordsReplyEntity) v4_9).getMatchMode() == 1) {
                        v3_5.add(v4_9);
                    }
                }
                java.util.ArrayList v2_3 = new java.util.ArrayList();
                java.util.Iterator v3_6 = v3_5.iterator();
                while (v3_6.hasNext()) {
                    java.util.List v4_8;
                    java.util.List v4_7 = ((com.yunke.common.net.entity.KeywordsReplyEntity) v3_6.next()).getKeyword();
                    if (v4_7 == null) {
                        v4_8 = 0;
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "keyword");
                        v4_8 = this.p(v4_7);
                    }
                    if (v4_8 == null) {
                        v4_8 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    kotlin.collections.CollectionsKt.addAll(v2_3, v4_8);
                }
                v1_1.addAll(v2_3);
            }
        }
        v0_1.add("添加关键词");
        v1_1.add("添加关键词");
        this.b.setValue(v0_1);
        this.a.setValue(v1_1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData m()
    {
        return this.f;
    }

    public final boolean n(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "materialData");
        int v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            boolean v0_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_1.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getType(), "6"))))) {
                boolean v0_3 = v0_2.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "datum.content");
                if (!kotlin.text.StringsKt.contains$default(v0_3, "http", 0, 2, 0)) {
                    return 0;
                }
            }
        }
        return 1;
    }

    public final java.util.List o(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "msgs");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            String v1_1 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v6_1.next());
            com.yunke.common.net.entity.MaterialMsgsEntity v2_1 = new com.yunke.common.net.entity.MaterialMsgsEntity();
            v2_1.setType(String.valueOf(v1_1.getType()));
            v2_1.setDesc(v1_1.getDesc());
            v2_1.setContent(v1_1.getContent());
            if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1.getType(), "5")) {
                v2_1.setFileName(v1_1.getDesc());
            }
            v0_2.add(v2_1);
        }
        return v0_2;
    }

    public final java.util.List p(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "raw");
        String v1 = kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removePrefix(kotlin.text.StringsKt.trim(p8).toString(), "["), "]");
        char[] v2 = new char[1];
        v2[0] = 44;
        return kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.map(kotlin.text.StringsKt.splitToSequence$default(v1, v2, 0, 0, 6, 0), com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$parseListString$1.a), com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$parseListString$2.a));
    }

    public final void q(String p14, String p15, String p16, int p17, java.util.List p18, java.util.List p19, long p20, long p22, int p24)
    {
        String v4_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "suffix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "msgs");
        String v12 = "00:00:00";
        if (p20 != 0) {
            v4_0 = com.yunke.common.utils.e.N(p20, "HH:mm:ss");
        } else {
            v4_0 = "00:00:00";
        }
        if (p22 != 0) {
            v12 = com.yunke.common.utils.e.N(p22, "HH:mm:ss");
        }
        com.yunke.common.net.request.AutoSendGroupBody v5_2 = new com.yunke.common.net.request.AutoSendGroupBody();
        v5_2.setName(p15);
        v5_2.setSuffix(p16);
        v5_2.setRange(1);
        v5_2.setLabels("");
        v5_2.setLibrary(0);
        v5_2.setLargeLanguageModel(0);
        v5_2.setIntervalTime(p17);
        v5_2.setStartTime(v4_0);
        v5_2.setEndTime(v12);
        v5_2.setKeywords(p18);
        v5_2.setMsgs(p19);
        v5_2.setSource("4");
        v5_2.setStatus(p24);
        if (p14 != null) {
            v5_2.setId(p14);
        }
        retrofit2.Call v14_2 = com.yunke.util.GsonUtils.a.d(v5_2);
        com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$pushAutoSendGroup$1 v0_7 = new StringBuilder();
        v0_7.append("--上传智能回复分组---");
        v0_7.append(v14_2);
        com.yunke.util.j.d(v0_7.toString());
        com.yunke.common.net.d.witchNewWxz().J1(v5_2).enqueue(new com.yunke.helper.ui.materialHome.windowReply.viewModel.AddWindowNotificationReplyGroupViewModel$pushAutoSendGroup$1(this));
        return;
    }
}
