package com.yunke.home.ui.liveStream.audio.remote;
final class ChooseAudioRemoteViewModel$getAudioListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $pageNum;
    final synthetic java.util.List $selectedList;
    int label;
    final synthetic com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel this$0;

    public ChooseAudioRemoteViewModel$getAudioListByGroupId$1(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p1, String p2, int p3, java.util.List p4, kotlin.coroutines.c p5)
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
        return new com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getAudioListByGroupId$1(this.this$0, this.$groupId, this.$pageNum, this.$selectedList, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getAudioListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p15);
                java.util.List v1_1;
                androidx.lifecycle.MutableLiveData v15_12 = com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.a(this.this$0);
                java.util.List v1_4 = this.$groupId;
                if (v1_4 == null) {
                    v1_1 = 0;
                } else {
                    if (v1_4.length() != 0) {
                        v1_1 = this.$groupId;
                    } else {
                    }
                }
                java.util.ArrayList v3_0 = this.$pageNum;
                this.label = 1;
                p15 = v15_12.q(v1_1, v3_0, 20, this);
                if (p15 != v0_0) {
                    androidx.lifecycle.MutableLiveData v15_5 = ((com.yunke.home.model.response.PageData) p15).getList();
                    if ((v15_5 == null) || ((v15_5.isEmpty() ^ int v2) != 1)) {
                        com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.android.lib.base.data.Resource v0_7 = this.this$0;
                        java.util.List v1_3 = this.$selectedList;
                        java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.p.t(v15_5, 10));
                        androidx.lifecycle.MutableLiveData v15_8 = v15_5.iterator();
                        while (v15_8.hasNext()) {
                            java.util.Iterator v11;
                            int v10;
                            com.yunke.home.model.response.AudioLibrary v7_1 = ((com.yunke.home.model.response.AudioLibrary) v15_8.next());
                            java.util.Iterator v4_7 = v7_1.getUrl();
                            int v6 = 0;
                            if (v4_7.length() != 0) {
                                boolean v5_12;
                                java.util.Iterator v4_9 = w.b.a(new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v4_7)));
                                if (v4_9 != null) {
                                    v5_12 = 1;
                                } else {
                                    if (!com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.b(v0_7)) {
                                        v5_12 = 0;
                                    } else {
                                    }
                                }
                                v11 = v4_9;
                                v10 = v5_12;
                            } else {
                                v10 = 0;
                                v11 = 0;
                            }
                            v7_1.setDuration((v7_1.getDuration() * ((long) 1000)));
                            if ((v1_3 == null) || (!v1_3.isEmpty())) {
                                java.util.Iterator v4_1 = v1_3.iterator();
                                while (v4_1.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.ChooseAudioLibraryVO) v4_1.next()).getVideo().getId(), v7_1.getId())) {
                                        v6 = 1;
                                        break;
                                    }
                                }
                            } else {
                            }
                            v3_2.add(new com.yunke.home.model.vo.ChooseAudioLibraryVO(v6, v7_1, 0, 0, v10, v11, 12, 0));
                        }
                        com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v3_2));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v14_4 = new IllegalStateException;
                    v14_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v14_4;
                } else {
                    kotlin.e.b(p15);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_1) {
            com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_1));
        }
        return kotlin.l.a;
    }
}
