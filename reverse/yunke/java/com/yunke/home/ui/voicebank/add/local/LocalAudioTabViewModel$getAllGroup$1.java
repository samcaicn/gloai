package com.yunke.home.ui.voicebank.add.local;
final class LocalAudioTabViewModel$getAllGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel this$0;

    public LocalAudioTabViewModel$getAllGroup$1(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$getAllGroup$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$getAllGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        com.android.lib.base.data.Resource v0_1;
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p11);
                androidx.lifecycle.MutableLiveData v11_9 = new java.util.ArrayList();
                com.android.lib.base.data.Resource$Companion v1_0 = com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.b(this.this$0);
                this.L$0 = v11_9;
                this.label = 1;
                com.android.lib.base.data.Resource$Companion v1_1 = v1_0.c(this);
                if (v1_1 != v0_0) {
                    v0_1 = v11_9;
                    p11 = v1_1;
                    androidx.lifecycle.MutableLiveData v11_3 = ((Iterable) p11).iterator();
                    while (v11_3.hasNext()) {
                        com.android.lib.base.data.Resource$Companion v1_6 = ((com.yunke.home.model.db.table.VoiceMaterialGroupEntity) v11_3.next());
                        v0_1.add(new com.yunke.home.model.vo.GroupVO(v1_6.getGroupName(), String.valueOf(v1_6.getId()), 0, 4, 0));
                    }
                    com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_1));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v10_1 = new IllegalStateException;
                    v10_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_1;
                } else {
                    v0_1 = ((java.util.List) this.L$0);
                    kotlin.e.b(p11);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_4) {
            androidx.lifecycle.MutableLiveData v11_6 = v0_4;
            timber.log.Timber.a.s(v11_6);
            com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v11_6));
        }
        return kotlin.l.a;
    }
}
