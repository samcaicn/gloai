package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoSendGroupSyncViewModel$getAutoSendGroup$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel a;

    AutoSendGroupSyncViewModel$getAutoSendGroup$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.entity.YunkeDataEntity p0, com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel$getAutoSendGroup$1.c(p0, p1);
        return;
    }

    private static final void c(com.yunke.entity.YunkeDataEntity p5, com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        java.util.Iterator v5_4 = ((com.yunke.entity.YunkePageDefaultListCountEntity) p5.getData()).getPageList().iterator();
        while (v5_4.hasNext()) {
            com.yunke.common.net.entity.AutoReplyEntity v0_3 = ((com.yunke.common.net.entity.AutoReplyEntity) v5_4.next());
            String v2_1 = com.yunke.util.GsonUtils.a.d(v0_3);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("----- xxxxx onSuccess  ");
            v3_1.append(v2_1);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "item");
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel.b(p6, v0_3);
        }
        return;
    }

    public void b(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("获取失败请重新获取！");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.util.f.a("网络错误，请重新获取！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        if ((p5 != null) && (p5.getData() != null)) {
            this.a.l(((com.yunke.entity.YunkePageDefaultListCountEntity) p5.getData()).getCount());
            if ((((com.yunke.entity.YunkePageDefaultListCountEntity) p5.getData()).getPageList() != null) && (((com.yunke.entity.YunkePageDefaultListCountEntity) p5.getData()).getPageList().size() > 0)) {
                com.yunke.repository.db.AppDB.Companion.get(this.a.getApplication()).runInTransaction(new com.yunke.helper.ui.materialHome.aiWork.viewModel.a(p5, this.a));
                Integer v0_10 = this.a;
                v0_10.m((v0_10.h() + ((com.yunke.entity.YunkePageDefaultListCountEntity) p5.getData()).getPageList().size()));
                this.a.i().setValue(Integer.valueOf(this.a.h()));
                Integer v0_15 = this.a.h();
                StringBuilder v2_9 = new StringBuilder();
                v2_9.append("---AutoSendGroupSyncViewModel---progress:");
                v2_9.append(v0_15);
                com.yunke.util.j.c("wxz", v2_9.toString());
            }
            if (((com.yunke.entity.YunkePageDefaultListCountEntity) p5.getData()).getPageList().size() == 0) {
                com.yunke.util.j.c("wxz", "---AutoSendGroupSyncViewModel---body.data.pageList.size == 0");
                this.a.i().setValue(Integer.valueOf(0));
            }
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel.a(this.a);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
