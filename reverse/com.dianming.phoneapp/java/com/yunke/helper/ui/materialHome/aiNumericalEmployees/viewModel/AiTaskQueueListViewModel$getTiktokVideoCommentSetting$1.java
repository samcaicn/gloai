package com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel;
public final class AiTaskQueueListViewModel$getTiktokVideoCommentSetting$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel a;

    AiTaskQueueListViewModel$getTiktokVideoCommentSetting$1(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        String v2_1;
        String v0_3 = this.a.a();
        String v1_1 = 0;
        if (p4 == null) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.repository.model.WechatVideoCommentTaskModel) p4.getData());
        }
        v0_3.setValue(v2_1);
        if (p4 != null) {
            v1_1 = ((com.yunke.repository.model.WechatVideoCommentTaskModel) p4.getData());
        }
        if (v1_1 != null) {
            String v0_2 = com.yunke.util.GsonUtils.a;
            com.yunke.common.utils.b0.s("key_auto_tiktok_video_comment_setting", v0_2.d(p4.getData()));
            com.yunke.util.j.a("获取抖音评论配置", String.valueOf(v0_2.d(p4.getData())));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
