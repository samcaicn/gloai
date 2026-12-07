package com.yunke.home.ui.voicebank.add.local;
final class LocalAudioTabViewModel$getVideoListByGroupId$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $groupId;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel this$0;

    public LocalAudioTabViewModel$getVideoListByGroupId$1(com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$getVideoListByGroupId$1(this.this$0, this.$groupId, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$getVideoListByGroupId$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p12);
                androidx.lifecycle.MutableLiveData v12_8 = com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.b(this.this$0);
                int v3_3 = this.$groupId;
                this.label = 1;
                p12 = v12_8.d(v3_3, this);
                if (p12 != v0_0) {
                    com.android.lib.base.data.Resource v0_2 = new java.util.ArrayList(kotlin.collections.p.t(((Iterable) p12), 10));
                    androidx.lifecycle.MutableLiveData v12_3 = ((Iterable) p12).iterator();
                    while (v12_3.hasNext()) {
                        int v9_1;
                        com.android.lib.base.data.Resource$Companion v1_9 = ((com.yunke.home.model.db.table.VoiceMaterialEntity) v12_3.next());
                        com.yunke.home.model.response.AudioLibrary v4_1 = String.valueOf(v1_9.getId());
                        int v5_0 = v1_9.getFileName();
                        int v6_0 = v1_9.getFilePath();
                        int v7_0 = v1_9.getVoiceDuration();
                        int v9_0 = v1_9.getCreateTime();
                        if (v9_0 == 0) {
                            v9_1 = 0;
                        } else {
                            v9_1 = a3.k.e(v9_0);
                        }
                        v0_2.add(new com.yunke.home.model.vo.ChooseAudioLibraryVO(0, new com.yunke.home.model.response.AudioLibrary(v4_1, v5_0, v6_0, v7_0, v9_1), v1_9.getOrder(), 0, 0, 0, 57, 0));
                    }
                    com.android.lib.base.data.Resource$Companion v1_5 = new StringBuilder();
                    v1_5.append("getVideoLibraryList: ");
                    v1_5.append(v0_2);
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.a(v1_5.toString(), v2_3);
                    com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_2));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v11_1 = new IllegalStateException;
                    v11_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_1;
                } else {
                    kotlin.e.b(p12);
                }
            }
        } catch (com.android.lib.base.data.Resource v0_4) {
            com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_4));
        }
        return kotlin.l.a;
    }
}
