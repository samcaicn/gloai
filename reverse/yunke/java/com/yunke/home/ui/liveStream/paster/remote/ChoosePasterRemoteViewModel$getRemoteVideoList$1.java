package com.yunke.home.ui.liveStream.paster.remote;
final class ChoosePasterRemoteViewModel$getRemoteVideoList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel this$0;

    public ChoosePasterRemoteViewModel$getRemoteVideoList$1(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel p1, int p2, int p3, String p4, kotlin.coroutines.c p5)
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
        return new com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel$getRemoteVideoList$1(this.this$0, this.$pageNum, this.$pageSize, this.$name, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel$getRemoteVideoList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p10);
                androidx.lifecycle.MutableLiveData v10_11 = com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel.a(this.this$0);
                java.util.Iterator v1_7 = this.$pageNum;
                String v3_0 = this.$pageSize;
                String v4_0 = this.$name;
                this.label = 1;
                p10 = v10_11.M(v1_7, v3_0, v4_0, this);
                if (p10 != v0_0) {
                    androidx.lifecycle.MutableLiveData v10_4 = ((com.yunke.home.model.response.PageData) p10).getList();
                    if ((v10_4 == null) || ((v10_4.isEmpty() ^ com.yunke.home.model.vo.ChoosePasterGroupVO v2_0) != 1)) {
                        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.android.lib.base.data.Resource v0_6 = new java.util.ArrayList();
                        androidx.lifecycle.MutableLiveData v10_7 = v10_4.iterator();
                        while (v10_7.hasNext()) {
                            com.yunke.home.model.vo.ChoosePasterGroupVO v2_1;
                            java.util.Iterator v1_4 = ((com.yunke.home.model.response.PaterLibraries) v10_7.next());
                            String v4_1 = v1_4.getName();
                            java.util.Iterator v1_5 = v1_4.getScene();
                            if (v1_5 == null) {
                                v2_1 = kotlin.collections.o.j();
                            } else {
                                v2_1 = new java.util.ArrayList();
                                java.util.Iterator v1_6 = v1_5.iterator();
                                while (v1_6.hasNext()) {
                                    int v6_2;
                                    String v3_4 = ((com.yunke.home.model.response.PasterLibrary) v1_6.next());
                                    String v5_1 = v3_4.getImageUrl();
                                    if (android.text.TextUtils.isEmpty(v5_1)) {
                                        v6_2 = 0;
                                    } else {
                                        v6_2 = new com.yunke.api.live.model.PasterScene(v3_4.getName(), v5_1);
                                    }
                                    if (v6_2 != 0) {
                                        v2_1.add(v6_2);
                                    }
                                }
                            }
                            v0_6.add(new com.yunke.home.model.vo.ChoosePasterGroupVO(0, v4_1, v2_1, 0, 9, 0));
                        }
                        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_6));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v9_2 = new IllegalStateException;
                    v9_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_2;
                } else {
                    kotlin.e.b(p10);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_8) {
            androidx.lifecycle.MutableLiveData v10_12 = v0_8;
            timber.log.Timber.a.s(v10_12);
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v10_12));
        }
        return kotlin.l.a;
    }
}
