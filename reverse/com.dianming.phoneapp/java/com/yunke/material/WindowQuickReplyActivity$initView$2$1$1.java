package com.yunke.material;
public final class WindowQuickReplyActivity$initView$2$1$1 extends com.yunke.net.a {
    final synthetic com.yunke.material.WindowQuickReplyActivity a;
    final synthetic com.yunke.common.net.entity.material.MaterialEntity b;

    WindowQuickReplyActivity$initView$2$1$1(com.yunke.material.WindowQuickReplyActivity p1, com.yunke.common.net.entity.material.MaterialEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.util.f.a("素材异常，请稍后重试！");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if ((p3 != null) && (p3.getData() != null)) {
            if (((com.yunke.common.net.entity.material.MaterialEntity) p3.getData()).getIsDel() != null) {
                com.yunke.material.WindowQuickReplyActivity v3_3 = ((com.yunke.common.net.entity.material.MaterialEntity) p3.getData()).getIsDel();
                if ((v3_3 == null) || (v3_3.intValue() != 1)) {
                    com.yunke.helper.util.f.a("素材已被删除！");
                    this.a.refresh();
                    return;
                }
            }
            com.yunke.material.WindowQuickStartTaskUtils.a.a(this.a, this.b);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
