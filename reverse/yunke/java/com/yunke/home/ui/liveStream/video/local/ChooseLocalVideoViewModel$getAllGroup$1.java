package com.yunke.home.ui.liveStream.video.local;
final class ChooseLocalVideoViewModel$getAllGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel this$0;

    public ChooseLocalVideoViewModel$getAllGroup$1(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$getAllGroup$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$getAllGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.android.lib.base.data.Resource v0_1;
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p10);
                androidx.lifecycle.MutableLiveData v10_9 = new java.util.ArrayList();
                com.android.lib.base.data.Resource$Companion v1_0 = com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel.a(this.this$0);
                this.L$0 = v10_9;
                this.label = 1;
                com.android.lib.base.data.Resource$Companion v1_1 = v1_0.c(this);
                if (v1_1 != v0_0) {
                    v0_1 = v10_9;
                    p10 = v1_1;
                    androidx.lifecycle.MutableLiveData v10_3 = ((Iterable) p10).iterator();
                    while (v10_3.hasNext()) {
                        com.android.lib.base.data.Resource$Companion v1_6 = ((com.yunke.home.model.db.table.VideoMaterialGroupEntity) v10_3.next());
                        v0_1.add(new com.yunke.home.model.vo.GroupVO(v1_6.getGroupName(), String.valueOf(v1_6.getId()), 0, 4, 0));
                    }
                    com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_1));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v9_1 = new IllegalStateException;
                    v9_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_1;
                } else {
                    v0_1 = ((java.util.List) this.L$0);
                    kotlin.e.b(p10);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_4) {
            com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_4));
        }
        return kotlin.l.a;
    }
}
