package com.yunke.home.ui.liveStream.audio.remote;
final class ChooseAudioRemoteViewModel$getAllGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel this$0;

    public ChooseAudioRemoteViewModel$getAllGroup$1(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getAllGroup$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getAllGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.response.VideoGroup v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p9);
                java.util.Iterator v9_10 = com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.a(this.this$0);
                this.label = 1;
                p9 = v9_10.A("1", this);
                if (p9 != v0_0) {
                    java.util.Iterator v9_3 = ((com.yunke.home.model.response.PageData) p9).getList();
                    com.android.lib.base.data.Resource v0_2 = new java.util.ArrayList();
                    if ((v9_3 != null) && ((v9_3.isEmpty() ^ com.yunke.home.model.vo.GroupVO v2_0) == 1)) {
                        java.util.Iterator v9_4 = v9_3.iterator();
                        while (v9_4.hasNext()) {
                            com.yunke.home.model.response.VideoGroup v1_6 = ((com.yunke.home.model.response.VideoGroup) v9_4.next());
                            v0_2.add(new com.yunke.home.model.vo.GroupVO(v1_6.getName(), v1_6.getId(), 0, 4, 0));
                        }
                    }
                    com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_2));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    kotlin.e.b(p9);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_4) {
            com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_4));
        }
        return kotlin.l.a;
    }
}
