package com.yunke.home.ui.liveStream.video.cloud;
final class ChooseCloudVideoSequenceSettingDialogFragment$onCreate$4$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceSettingDialogFragment this$0;

    public ChooseCloudVideoSequenceSettingDialogFragment$onCreate$4$1(com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceSettingDialogFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceSettingDialogFragment$onCreate$4$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceSettingDialogFragment$onCreate$4$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_4 = new IllegalStateException;
            v2_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_4;
        } else {
            kotlin.e.b(p3);
            String v3_1 = com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceSettingDialogFragment.R(this.this$0);
            if (v3_1.size() > 1) {
                kotlin.collections.s.w(v3_1, new com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceSettingDialogFragment$onCreate$4$1$a());
            }
            com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceSettingDialogFragment.Q(this.this$0).notifyDataSetChanged();
            return kotlin.l.a;
        }
    }
}
