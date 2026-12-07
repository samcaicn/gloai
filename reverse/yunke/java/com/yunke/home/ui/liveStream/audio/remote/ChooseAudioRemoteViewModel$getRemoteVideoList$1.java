package com.yunke.home.ui.liveStream.audio.remote;
final class ChooseAudioRemoteViewModel$getRemoteVideoList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel this$0;

    public ChooseAudioRemoteViewModel$getRemoteVideoList$1(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p1, int p2, int p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$name = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getRemoteVideoList$1(this.this$0, this.$pageNum, this.$pageSize, this.$name, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getRemoteVideoList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.vo.ChooseAudioGroupVO v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p14);
                androidx.lifecycle.MutableLiveData v14_12 = com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.a(this.this$0);
                com.yunke.home.model.vo.ChooseAudioGroupVO v1_6 = this.$pageNum;
                int v3_0 = this.$pageSize;
                int v4_0 = this.$name;
                this.label = 1;
                p14 = v14_12.r(v1_6, v3_0, v4_0, this);
                if (p14 != v0_0) {
                    androidx.lifecycle.MutableLiveData v14_5 = ((com.yunke.home.model.response.PageData) p14).getList();
                    if ((v14_5 == null) || ((v14_5.isEmpty() ^ int v2_0) != 1)) {
                        com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.android.lib.base.data.Resource v0_8 = new java.util.ArrayList();
                        androidx.lifecycle.MutableLiveData v14_8 = v14_5.iterator();
                        while (v14_8.hasNext()) {
                            com.yunke.home.model.vo.ChooseAudioGroupVO v1_7;
                            com.yunke.home.model.vo.ChooseAudioGroupVO v1_4 = ((com.yunke.home.model.response.AudioLibraries) v14_8.next());
                            if (v1_4.getCount() == 0) {
                                v1_7 = 0;
                            } else {
                                int v2_2 = v1_4.getMaterials();
                                if (v2_2 == 0) {
                                } else {
                                    if (!v2_2.isEmpty()) {
                                        int v2_5 = v1_4.getMaterials().iterator();
                                        int v3_1 = 0;
                                        while (v2_5.hasNext()) {
                                            v3_1 += ((com.yunke.home.model.response.AudioLibrary) v2_5.next()).getDuration();
                                        }
                                        v1_7 = new com.yunke.home.model.vo.ChooseAudioGroupVO(0, 0, 0, v1_4.getName(), v1_4.getCount(), ((int) (v3_1 / ((long) 1000))), v1_4.getMaterials(), 0, 0, 391, 0);
                                    } else {
                                    }
                                }
                            }
                            if (v1_7 != null) {
                                v0_8.add(v1_7);
                            }
                        }
                        com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_8));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v13_4 = new IllegalStateException;
                    v13_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_4;
                } else {
                    kotlin.e.b(p14);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_1) {
            com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_1));
        }
        return kotlin.l.a;
    }
}
