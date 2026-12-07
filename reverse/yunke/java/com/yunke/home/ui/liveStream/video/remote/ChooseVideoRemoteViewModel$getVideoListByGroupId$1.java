package com.yunke.home.ui.liveStream.video.remote;
final class ChooseVideoRemoteViewModel$getVideoListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $pageNum;
    final synthetic java.util.List $selectedList;
    int label;
    final synthetic com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel this$0;

    public ChooseVideoRemoteViewModel$getVideoListByGroupId$1(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel p1, String p2, int p3, java.util.List p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$pageNum = p3;
        this.$selectedList = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel$getVideoListByGroupId$1(this.this$0, this.$groupId, this.$pageNum, this.$selectedList, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel$getVideoListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p14);
                java.util.ArrayList v1_1;
                androidx.lifecycle.MutableLiveData v14_12 = com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel.a(this.this$0);
                java.util.ArrayList v1_5 = this.$groupId;
                if (v1_5 == null) {
                    v1_1 = 0;
                } else {
                    if (v1_5.length() != 0) {
                        v1_1 = this.$groupId;
                    } else {
                    }
                }
                java.util.Iterator v3_2 = this.$pageNum;
                this.label = 1;
                p14 = v14_12.c0(v1_1, v3_2, 20, this);
                if (p14 != v0_0) {
                    androidx.lifecycle.MutableLiveData v14_5 = ((com.yunke.home.model.response.PageData) p14).getList();
                    if ((v14_5 == null) || ((v14_5.isEmpty() ^ int v2) != 1)) {
                        com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.android.lib.base.data.Resource v0_7 = this.$selectedList;
                        java.util.ArrayList v1_4 = new java.util.ArrayList(kotlin.collections.p.t(v14_5, 10));
                        androidx.lifecycle.MutableLiveData v14_8 = v14_5.iterator();
                        while (v14_8.hasNext()) {
                            java.util.Iterator v10;
                            int v9;
                            com.yunke.home.model.response.VideoLibrary v6_1 = ((com.yunke.home.model.response.VideoLibrary) v14_8.next());
                            java.util.Iterator v3_7 = v6_1.getUrl();
                            int v5 = 0;
                            if (v3_7.length() != 0) {
                                boolean v4_14;
                                java.util.Iterator v3_9 = w.b.a(new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v3_7)));
                                if (v3_9 != null) {
                                    v4_14 = 1;
                                } else {
                                    if (!com.yunke.api.live.LiveConfig.a.y()) {
                                        v4_14 = 0;
                                    } else {
                                    }
                                }
                                v10 = v3_9;
                                v9 = v4_14;
                            } else {
                                v9 = 0;
                                v10 = 0;
                            }
                            v6_1.setDuration((v6_1.getDuration() * ((long) 1000)));
                            if ((v0_7 == null) || (!v0_7.isEmpty())) {
                                java.util.Iterator v3_1 = v0_7.iterator();
                                while (v3_1.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.ChooseVideoLibraryVO) v3_1.next()).getVideo().getId(), v6_1.getId())) {
                                        v5 = 1;
                                        break;
                                    }
                                }
                            } else {
                            }
                            v1_4.add(new com.yunke.home.model.vo.ChooseVideoLibraryVO(v5, v6_1, 0, 0, v9, v10, 12, 0));
                        }
                        com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v1_4));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v13_4 = new IllegalStateException;
                    v13_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_4;
                } else {
                    kotlin.e.b(p14);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_1) {
            com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_1));
        }
        return kotlin.l.a;
    }
}
