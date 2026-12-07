package com.yunke.home.ui.videobank.add.cloud;
final class CloudVideoTabViewModel$getAllVideosInGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel this$0;

    public CloudVideoTabViewModel$getAllVideosInGroup$1(com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getAllVideosInGroup$1(this.this$0, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel$getAllVideosInGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_1;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_8 = new java.util.ArrayList();
                Object[] v1_8 = this.this$0;
                String v3_1 = this.$groupId;
                this.L$0 = v5_8;
                this.label = 1;
                if (com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.b(v1_8, v3_1, v5_8, this) != v0_0) {
                    v0_1 = v5_8;
                    com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_1));
                    Object[] v1_4 = this.$groupId;
                    com.android.lib.base.data.Resource$Companion v0_5 = v0_1.size();
                    StringBuilder v2_2 = new StringBuilder();
                    v2_2.append("getAllVideosInGroup: groupId=");
                    v2_2.append(v1_4);
                    v2_2.append(", videos=");
                    v2_2.append(v0_5);
                    Object[] v1_7 = new Object[0];
                    timber.log.Timber.a.a(v2_2.toString(), v1_7);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v4_1 = new IllegalStateException;
                    v4_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_1;
                } else {
                    v0_1 = ((java.util.List) this.L$0);
                    kotlin.e.b(p5);
                }
            }
        } catch (com.android.lib.base.data.Resource v5_2) {
            timber.log.Timber.a.s(v5_2);
            com.yunke.home.ui.videobank.add.cloud.CloudVideoTabViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_2));
        }
        return kotlin.l.a;
    }
}
