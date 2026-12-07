package com.yunke.home.ui.voicebank.add.cloud;
final class CloudAudioTabViewModel$getAllAudiosInGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel this$0;

    public CloudAudioTabViewModel$getAllAudiosInGroup$1(com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel$getAllAudiosInGroup$1(this.this$0, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel$getAllAudiosInGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        androidx.lifecycle.MutableLiveData v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.android.lib.base.data.Resource v8_8 = com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.b(this.this$0);
                com.android.lib.base.data.Resource$Companion v1_0 = this.$groupId;
                this.label = 1;
                p8 = v8_8.q(v1_0, 1, 10000, this);
                if (p8 != v0_0) {
                    com.android.lib.base.data.Resource$Companion v1_3 = new StringBuilder();
                    v1_3.append("getAllAudiosInGroup result: ");
                    v1_3.append(((com.yunke.home.model.response.PageData) p8));
                    long v3_1 = new Object[0];
                    timber.log.Timber.a.a(v1_3.toString(), v3_1);
                    com.android.lib.base.data.Resource v8_3 = ((com.yunke.home.model.response.PageData) p8).getList();
                    if (v8_3 == null) {
                        v8_3 = kotlin.collections.o.j();
                    }
                    androidx.lifecycle.MutableLiveData v0_2 = v8_3.iterator();
                    while (v0_2.hasNext()) {
                        com.android.lib.base.data.Resource$Companion v1_8 = ((com.yunke.home.model.response.AudioLibrary) v0_2.next());
                        v1_8.setDuration((v1_8.getDuration() * ((long) 1000)));
                    }
                    com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v8_3));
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
        } catch (com.android.lib.base.data.Resource v8_5) {
            com.android.lib.base.data.Resource$Companion v1_9 = this.$groupId;
            long v3_6 = new StringBuilder();
            v3_6.append("Failed to load all audios in group: ");
            v3_6.append(v1_9);
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.t(v8_5, v3_6.toString(), v2_1);
            com.yunke.home.ui.voicebank.add.cloud.CloudAudioTabViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_5));
        }
        return kotlin.l.a;
    }
}
