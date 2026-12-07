package com.yunke.home.ui.pasterbank.add.remote;
final class ShowPasterRemoteViewModel$getRemoteList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel this$0;

    public ShowPasterRemoteViewModel$getRemoteList$1(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel p1, int p2, int p3, String p4, kotlin.coroutines.c p5)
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
        return new com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel$getRemoteList$1(this.this$0, this.$pageNum, this.$pageSize, this.$name, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel$getRemoteList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.android.lib.base.data.Resource v8_12 = com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.a(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_0 = this.$pageNum;
                java.util.ArrayList v4_0 = this.$pageSize;
                Object v5_0 = this.$name;
                this.label = 1;
                p8 = v8_12.M(v1_0, v4_0, v5_0, this);
                if (p8 != v0_0) {
                    com.android.lib.base.data.Resource v8_3 = ((com.yunke.home.model.response.PageData) p8).getList();
                    if ((v8_3 == null) || ((v8_3.isEmpty() ^ int v3) != 1)) {
                        com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        androidx.lifecycle.MutableLiveData v0_6 = com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.c(this.this$0);
                        java.util.ArrayList v4_2 = new java.util.ArrayList();
                        com.android.lib.base.data.Resource v8_6 = v8_3.iterator();
                        while (v8_6.hasNext()) {
                            int v6_4;
                            Object v5_2 = v8_6.next();
                            int v6_2 = ((com.yunke.home.model.response.PaterLibraries) v5_2).getScene();
                            if (v6_2 == 0) {
                                v6_4 = 1;
                            } else {
                                if (!v6_2.isEmpty()) {
                                    v6_4 = 0;
                                } else {
                                }
                            }
                            if (v6_4 == 0) {
                                v4_2.add(v5_2);
                            }
                        }
                        v0_6.setValue(com.android.lib.base.data.Resource.Companion.success(v4_2));
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (com.android.lib.base.data.Resource v8_8) {
            com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_8));
            androidx.lifecycle.MutableLiveData v0_10 = new StringBuilder();
            v0_10.append("paster_get2--jsone");
            v0_10.append(v8_8);
            v0_10.append(" ");
            androidx.lifecycle.MutableLiveData v0_11 = new Object[0];
            timber.log.Timber.a.a(v0_10.toString(), v0_11);
        }
        return kotlin.l.a;
    }
}
