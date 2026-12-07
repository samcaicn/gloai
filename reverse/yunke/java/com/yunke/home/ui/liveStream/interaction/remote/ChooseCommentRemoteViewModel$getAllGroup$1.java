package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseCommentRemoteViewModel$getAllGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel this$0;

    public ChooseCommentRemoteViewModel$getAllGroup$1(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getAllGroup$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getAllGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.response.VideoGroup v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p9);
                java.util.Iterator v9_10 = new java.util.ArrayList();
                com.yunke.home.model.response.VideoGroup v1_0 = com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.a(this.this$0);
                this.L$0 = v9_10;
                this.label = 1;
                com.yunke.home.model.response.VideoGroup v1_1 = v1_0.A("3", this);
                if (v1_1 != v0_0) {
                    v0_1 = v9_10;
                    p9 = v1_1;
                    com.yunke.home.model.response.VideoGroup v1_3 = ((com.yunke.home.model.response.PageData) p9).getList();
                    if (v1_3 != null) {
                        if (!v1_3.isEmpty()) {
                            java.util.Iterator v9_4 = ((com.yunke.home.model.response.PageData) p9).getList().iterator();
                            while (v9_4.hasNext()) {
                                com.yunke.home.model.response.VideoGroup v1_7 = ((com.yunke.home.model.response.VideoGroup) v9_4.next());
                                v0_1.add(new com.yunke.home.model.vo.GroupVO(v1_7.getName(), v1_7.getId(), 0, 4, 0));
                            }
                        } else {
                        }
                    }
                    com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_1));
                    com.yunke.home.model.response.VideoGroup v1_11 = new StringBuilder();
                    v1_11.append("groupList: ");
                    v1_11.append(v0_1);
                    com.yunke.home.model.response.VideoGroup v1_14 = new Object[0];
                    timber.log.Timber.a.a(v1_11.toString(), v1_14);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    v0_1 = ((java.util.List) this.L$0);
                    kotlin.e.b(p9);
                }
            }
        } catch (String v0_3) {
            java.util.Iterator v9_5 = v0_3;
            timber.log.Timber.a.s(v9_5);
            com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v9_5));
        }
        return kotlin.l.a;
    }
}
