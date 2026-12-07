package com.yunke.home.ui.voicebank.add.remote;
final class RemoteAudioTabViewModel$getVideoListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $pageNum;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel this$0;

    public RemoteAudioTabViewModel$getVideoListByGroupId$1(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$pageNum = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$getVideoListByGroupId$1(this.this$0, this.$groupId, this.$pageNum, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel$getVideoListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        com.android.lib.base.data.Resource v2_2;
        com.yunke.home.model.vo.ChooseAudioLibraryVO v4_1;
        java.util.Iterator v5_7;
        com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel v7_2;
        com.android.lib.base.data.Resource v2_9;
        com.android.lib.base.data.Resource v6_0;
        androidx.lifecycle.MutableLiveData v0_3 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource v2_5 = this.label;
        try {
            if (v2_5 == null) {
                kotlin.e.b(p18);
                java.util.Iterator v5_2;
                com.android.lib.base.data.Resource v2_0 = com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel.b(this.this$0);
                java.util.Iterator v5_0 = this.$groupId;
                if (v5_0 == null) {
                    v5_2 = 0;
                } else {
                    if (v5_0.length() != 0) {
                        v5_2 = this.$groupId;
                    } else {
                    }
                }
                com.android.lib.base.data.Resource v6_1 = this.$pageNum;
                this.label = 1;
                v2_2 = v2_0.q(v5_2, v6_1, 20, this);
                if (v2_2 != v0_3) {
                    com.android.lib.base.data.Resource v2_4 = ((com.yunke.home.model.response.PageData) v2_2).getList();
                    if ((v2_4 == null) || ((v2_4.isEmpty() ^ com.yunke.home.model.vo.ChooseAudioLibraryVO v4_3) != 1)) {
                        com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        v5_7 = v2_4.iterator();
                        v2_9 = new java.util.ArrayList(kotlin.collections.p.t(v2_4, 10));
                        v7_2 = this.this$0;
                        if (!v5_7.hasNext()) {
                            com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) v2_9)));
                        } else {
                            com.yunke.home.model.response.AudioLibrary v10_1 = ((com.yunke.home.model.response.AudioLibrary) v5_7.next());
                            v10_1.setDuration((v10_1.getDuration() * ((long) 1000)));
                            com.yunke.home.model.vo.ChooseAudioLibraryVO v8_0 = new com.yunke.home.model.vo.ChooseAudioLibraryVO(0, v10_1, 0, 0, 0, 0, 61, 0);
                            this.L$0 = v7_2;
                            this.L$1 = v2_9;
                            this.L$2 = v5_7;
                            this.L$3 = v8_0;
                            this.L$4 = v2_9;
                            this.label = 2;
                            if (com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel.a(v7_2, v8_0, v10_1, this) != v0_3) {
                                v6_0 = v2_9;
                                v4_1 = v8_0;
                                v2_9.add(v4_1);
                                v2_9 = v6_0;
                            } else {
                                return v0_3;
                            }
                        }
                    }
                } else {
                    return v0_3;
                }
            } else {
                if (v2_5 == 1) {
                    kotlin.e.b(p18);
                    v2_2 = p18;
                } else {
                    if (v2_5 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_9 = ((java.util.Collection) this.L$4);
                        v4_1 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) this.L$3);
                        v5_7 = ((java.util.Iterator) this.L$2);
                        v6_0 = ((java.util.Collection) this.L$1);
                        v7_2 = ((com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel) this.L$0);
                        kotlin.e.b(p18);
                    }
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v0_0) {
            com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_0));
        }
        return kotlin.l.a;
    }
}
