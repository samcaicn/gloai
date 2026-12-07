package com.yunke.helper.ui.task;
public final class TaskDataUtils$saveArticle$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;
    final synthetic android.content.Context c;

    TaskDataUtils$saveArticle$1(String p1, com.yunke.common.net.entity.TaskEntity p2, android.content.Context p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("分享失败");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if (p3 != null) {
            if (p3.getData() != null) {
                com.yunke.common.net.entity.TaskEntity v0_7 = p3.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
                if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.ArticleSaveEntity) v0_7).getShareUrl())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "1")) {
                        com.yunke.helper.ui.task.TaskDataUtils.a.M(this.b);
                        return;
                    } else {
                        com.yunke.common.net.entity.TaskEntity v0_5 = this.b;
                        com.yunke.helper.ui.task.TaskDataUtils v3_3 = p3.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
                        v0_5.setContent(((com.yunke.common.net.entity.ArticleSaveEntity) v3_3).getShareUrl());
                        new com.yunke.material.e1(this.c, this.b).h();
                        return;
                    }
                }
            }
            com.yunke.helper.util.f.a("分享失败");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
