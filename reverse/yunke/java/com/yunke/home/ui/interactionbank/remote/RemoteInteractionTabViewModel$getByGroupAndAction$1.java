package com.yunke.home.ui.interactionbank.remote;
final class RemoteInteractionTabViewModel$getByGroupAndAction$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic int $pageNo;
    final synthetic int $type;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel this$0;

    public RemoteInteractionTabViewModel$getByGroupAndAction$1(int p1, com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p2, int p3, String p4, kotlin.coroutines.c p5)
    {
        this.$type = p1;
        this.this$0 = p2;
        this.$pageNo = p3;
        this.$groupId = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$getByGroupAndAction$1(this.$type, this.this$0, this.$pageNo, this.$groupId, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$getByGroupAndAction$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        androidx.lifecycle.MutableLiveData v9;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.InteractionAction v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p11);
                try {
                    String v8;
                    com.yunke.api.live.model.InteractionAction v1_0 = 0;
                    switch (this.$type) {
                        case -1:
                        default:
                            v8 = v1_0;
                            androidx.lifecycle.MutableLiveData v11_4 = com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel.a(this.this$0);
                            int v5 = this.$pageNo;
                            String v7 = this.$groupId;
                            this.label = 1;
                            v9 = this;
                            p11 = v11_4.E(v5, 30, v7, v8, this);
                            if (p11 != v0_0) {
                                kotlin.l v10_5 = ((com.yunke.home.model.response.PageData) p11).getList();
                                if (v10_5 != null) {
                                    if (!v10_5.isEmpty()) {
                                        kotlin.l v10_7 = new java.util.ArrayList;
                                        v10_7();
                                        com.android.lib.base.data.Resource$Companion v0_6 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService();
                                        androidx.lifecycle.MutableLiveData v11_9 = ((com.yunke.home.model.response.PageData) p11).getList().iterator();
                                        while (v11_9.hasNext()) {
                                            com.yunke.api.live.model.InteractionAction v1_4 = ((com.yunke.api.live.model.InteractionAction) v11_9.next());
                                            if (v0_6 == null) {
                                                v10_7.add(v1_4);
                                            } else {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_4.getAction(), "incre_duration")) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v1_4.getAction(), "danmu")) {
                                                    }
                                                }
                                                v10_7.add(v1_4);
                                            }
                                        }
                                        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel.f(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v10_7));
                                        return kotlin.l.a;
                                    } else {
                                    }
                                }
                                com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel.f(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                            } else {
                                return v0_0;
                            }
                        case 0:
                            v1_0 = "incre_user";
                            break;
                        case 1:
                            v1_0 = "incre_like";
                            break;
                        case 2:
                            v1_0 = "incre_follow";
                            break;
                        case 3:
                            v8 = "danmu";
                            break;
                        case 4:
                            v8 = "incre_duration";
                            break;
                        case 5:
                            v1_0 = "incre_before_close";
                            break;
                    }
                } catch (com.android.lib.base.data.Resource$Companion v0_1) {
                }
                v9 = this;
                androidx.lifecycle.MutableLiveData v11_6 = v0_1;
                com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel.f(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v11_6));
            } else {
                if (v1_1 != 1) {
                    kotlin.l v10_4 = new IllegalStateException;
                    v10_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_4;
                } else {
                    kotlin.e.b(p11);
                    v9 = this;
                }
            }
        } catch (com.android.lib.base.data.Resource$Companion v0_2) {
            v11_6 = v0_2;
            v9 = this;
        }
        return kotlin.l.a;
    }
}
