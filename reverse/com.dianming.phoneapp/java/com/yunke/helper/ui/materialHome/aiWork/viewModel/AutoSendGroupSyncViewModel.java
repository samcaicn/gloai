package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoSendGroupSyncViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int g = 8;
    private final androidx.lifecycle.MutableLiveData b;
    private final String c;
    private int d;
    private int e;
    private int f;

    static AutoSendGroupSyncViewModel()
    {
        return;
    }

    public AutoSendGroupSyncViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        int v2_5 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "getNotNullAPPUser().userId");
        super.c = v2_5;
        super.f = 1;
        super.f();
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel p0)
    {
        p0.e();
        return;
    }

    public static final synthetic void b(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel p0, com.yunke.common.net.entity.AutoReplyEntity p1)
    {
        p0.k(p1);
        return;
    }

    private final void c(int p4, java.util.List p5)
    {
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.dao.AutoReplyKeysDao v0_8 = ((com.yunke.common.net.entity.KeywordsReplyEntity) v5_1.next());
            com.yunke.repository.db.table.AutoReplyKeysModel v1_0 = new com.yunke.repository.db.table.AutoReplyKeysModel();
            v1_0.setUserId(this.c);
            v1_0.setGroupId(p4);
            v1_0.setMatchModel(v0_8.getMatchMode());
            com.yunke.repository.db.dao.AutoReplyKeysDao v0_0 = v0_8.getKeyword();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "it.keyword");
            v1_0.setKey(v0_0);
            v1_0.setCreateTime(new java.util.Date());
            com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyKeysDao().autoReplyKeysInsert(v1_0);
        }
        return;
    }

    private final void e()
    {
        String v0_0 = this.e;
        if (v0_0 >= this.d) {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("---AutoSendGroupSyncViewModel---拉去数据完成:progress==");
            v1_2.append(v0_0);
            com.yunke.util.j.c("wxz", v1_2.toString());
            return;
        } else {
            com.yunke.util.j.c("wxz", "---AutoSendGroupSyncViewModel---拉去数据:");
            this.f = (this.f + 1);
            this.f();
            return;
        }
    }

    private final void f()
    {
        com.yunke.common.net.d.witchNewWxz().B1(new com.yunke.common.net.request.SourcePagingBody().pageNum(this.f).pageSize(100).source("1").type(1)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel$getAutoSendGroup$1(this));
        return;
    }

    private final void k(com.yunke.common.net.entity.AutoReplyEntity p7)
    {
        int v0_1 = new java.util.Date();
        String v1_1 = new com.yunke.repository.db.table.AutoReplyGroupModel();
        v1_1.setPid(p7.getId());
        v1_1.setCreateTime(v0_1);
        v1_1.setUpdateTime(v0_1);
        int v0_2 = p7.getName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "item.name");
        v1_1.setGroupName(v0_2);
        int v0_3 = p7.getStartTime();
        String v2_1 = "";
        if (v0_3 == 0) {
            v0_3 = "";
        }
        v1_1.setStartTime(com.yunke.common.utils.e.F(v0_3, "HH:mm:ss"));
        int v0_4 = p7.getEndTime();
        if (v0_4 != 0) {
            v2_1 = v0_4;
        }
        v1_1.setEndTime(com.yunke.common.utils.e.F(v2_1, "HH:mm:ss"));
        int v0_5 = p7.getLabels();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "item.labels");
        v1_1.setWechatLabel(v0_5);
        int v0_6 = p7.getSuffix();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "item.suffix");
        v1_1.setSuffix(v0_6);
        String v2_5 = 1;
        if (p7.getStatus() != 1) {
            v2_5 = 0;
        }
        v1_1.setMessageSwitch(Boolean.valueOf(v2_5));
        v1_1.setUserId(this.c);
        v1_1.setSendTime(Integer.valueOf(p7.getIntervalTime()));
        v1_1.setLibrary(Integer.valueOf(p7.getLibrary()));
        v1_1.setSource(p7.getSource());
        v1_1.setLargeLanguageModel(Integer.valueOf(p7.getLargeLanguageModel()));
        int v0_20 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupInsert(v1_1);
        String v3_2 = new StringBuilder();
        v3_2.append("autoReplyGroupInsert:");
        v3_2.append(v0_20);
        com.yunke.util.LogUtils.a.c(v3_2.toString());
        int v0_21 = ((int) v0_20);
        String v1_2 = p7.getKeywords();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "item.keywords");
        this.c(v0_21, v1_2);
        java.util.List v7_1 = p7.getMsgs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "item.msgs");
        this.d(v0_21, v7_1);
        return;
    }

    public final void d(int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "messageList");
        if (!p5.isEmpty()) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                com.yunke.repository.db.dao.AutoReplyMessageDao v0_2 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v5_1.next());
                com.yunke.repository.db.table.AutoReplyMessageModel v1_1 = new com.yunke.repository.db.table.AutoReplyMessageModel();
                v1_1.setGroupId(p4);
                v1_1.setUserId(this.c);
                v1_1.setCreateTime(new java.util.Date());
                v1_1.setUpdateTime(new java.util.Date());
                com.yunke.repository.db.dao.AutoReplyMessageDao v0_3 = v0_2.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "s.content");
                v1_1.setMessage(v0_3);
                com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyMessageDao().autoReplyGroupInsert(v1_1);
            }
        }
        return;
    }

    public final int g()
    {
        return this.d;
    }

    public final int h()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.c;
    }

    public final void l(int p1)
    {
        this.d = p1;
        return;
    }

    public final void m(int p1)
    {
        this.e = p1;
        return;
    }
}
