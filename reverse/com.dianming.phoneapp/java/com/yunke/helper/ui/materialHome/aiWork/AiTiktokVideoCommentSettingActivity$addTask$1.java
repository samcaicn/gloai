package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokVideoCommentSettingActivity$addTask$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity a;

    AiTiktokVideoCommentSettingActivity$addTask$1(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        String v3_1;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p3.getMessage();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1, "操作成功")) {
            com.yunke.helper.util.f.a("创建失败!");
            return;
        } else {
            com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("success", Boolean.TRUE)}));
            return;
        }
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("success", Boolean.TRUE)}));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.util.f.a("网络异常!");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
