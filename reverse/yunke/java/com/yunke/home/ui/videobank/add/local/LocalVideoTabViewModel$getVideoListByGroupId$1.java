package com.yunke.home.ui.videobank.add.local;
final class LocalVideoTabViewModel$getVideoListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel this$0;

    public LocalVideoTabViewModel$getVideoListByGroupId$1(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$getVideoListByGroupId$1(this.this$0, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$getVideoListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p13);
                androidx.lifecycle.MutableLiveData v13_8 = com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel.b(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_10 = this.$groupId;
                this.label = 1;
                p13 = v13_8.e(v1_10, this);
                if (p13 != v0_0) {
                    com.android.lib.base.data.Resource v0_2 = new java.util.ArrayList(kotlin.collections.p.t(((Iterable) p13), 10));
                    androidx.lifecycle.MutableLiveData v13_3 = ((Iterable) p13).iterator();
                    while (v13_3.hasNext()) {
                        int v9_1;
                        com.android.lib.base.data.Resource$Companion v1_9 = ((com.yunke.home.model.db.table.VideoMaterialEntity) v13_3.next());
                        com.yunke.home.model.response.VideoLibrary v4_1 = String.valueOf(v1_9.getId());
                        int v5_0 = v1_9.getFileAliasing();
                        int v6_0 = v1_9.getFilePath();
                        int v7_0 = v1_9.getVideoDuration();
                        int v9_0 = v1_9.getCreateTime();
                        if (v9_0 == 0) {
                            v9_1 = 0;
                        } else {
                            v9_1 = a3.k.e(v9_0);
                        }
                        v0_2.add(new com.yunke.home.model.vo.ChooseVideoLibraryVO(0, new com.yunke.home.model.response.VideoLibrary(v4_1, v5_0, v6_0, v7_0, 1920, 1080, v9_1), v1_9.getOrder(), 0, 0, 0, 57, 0));
                    }
                    com.android.lib.base.data.Resource$Companion v1_5 = new StringBuilder();
                    v1_5.append("getVideoLibraryList: ");
                    v1_5.append(v0_2);
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.a(v1_5.toString(), v2_3);
                    com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_2));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_4) {
            com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_4));
        }
        return kotlin.l.a;
    }
}
