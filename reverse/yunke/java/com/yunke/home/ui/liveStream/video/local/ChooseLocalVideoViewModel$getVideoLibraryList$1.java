package com.yunke.home.ui.liveStream.video.local;
final class ChooseLocalVideoViewModel$getVideoLibraryList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    final synthetic java.util.List $selectedList;
    int label;
    final synthetic com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel this$0;

    public ChooseLocalVideoViewModel$getVideoLibraryList$1(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel p1, int p2, java.util.List p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$selectedList = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$getVideoLibraryList$1(this.this$0, this.$groupId, this.$selectedList, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel$getVideoLibraryList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p15);
                androidx.lifecycle.MutableLiveData v15_10 = com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel.a(this.this$0);
                java.util.ArrayList v1_3 = this.$groupId;
                this.label = 1;
                p15 = v15_10.e(v1_3, this);
                if (p15 != v0_0) {
                    com.android.lib.base.data.Resource v0_3 = this.$selectedList;
                    java.util.ArrayList v1_2 = new java.util.ArrayList(kotlin.collections.p.t(((Iterable) p15), 10));
                    androidx.lifecycle.MutableLiveData v15_5 = ((Iterable) p15).iterator();
                    while (v15_5.hasNext()) {
                        int v11_2;
                        com.yunke.home.model.db.table.VideoMaterialEntity v3_4 = ((com.yunke.home.model.db.table.VideoMaterialEntity) v15_5.next());
                        Object[] v6_1 = String.valueOf(v3_4.getId());
                        boolean v7_1 = v3_4.getFileAliasing();
                        int v8_1 = v3_4.getFilePath();
                        int v9_1 = v3_4.getVideoDuration();
                        int v11_1 = v3_4.getCreateTime();
                        if (v11_1 == 0) {
                            v11_2 = 0;
                        } else {
                            v11_2 = a3.k.e(v11_1);
                        }
                        Object[] v6_4;
                        com.yunke.home.model.vo.ChooseVideoLibraryVO v5_3 = new com.yunke.home.model.response.VideoLibrary(v6_1, v7_1, v8_1, v9_1, 1920, 1080, v11_2);
                        if ((v0_3 == null) || (!v0_3.isEmpty())) {
                            Object[] v6_3 = v0_3.iterator();
                            while (v6_3.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.ChooseVideoLibraryVO) v6_3.next()).getVideo().getId(), String.valueOf(v3_4.getId()))) {
                                    v6_4 = 1;
                                }
                            }
                            v6_4 = 0;
                        }
                        v1_2.add(new com.yunke.home.model.vo.ChooseVideoLibraryVO(v6_4, v5_3, 0, 0, 0, 0, 60, 0));
                    }
                    com.android.lib.base.data.Resource v0_5 = new StringBuilder();
                    v0_5.append("getVideoLibraryList: ");
                    v0_5.append(v1_2);
                    Object[] v2_2 = new Object[0];
                    timber.log.Timber.a.a(v0_5.toString(), v2_2);
                    com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v1_2));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v14_4 = new IllegalStateException;
                    v14_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v14_4;
                } else {
                    kotlin.e.b(p15);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_1) {
            com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_1));
        }
        return kotlin.l.a;
    }
}
