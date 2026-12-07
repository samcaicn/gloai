package com.yunke.home.ui.voicebank.add.local;
final class LocalAudioTabViewModel$copyLocalFile$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.VoiceMaterialEntity $entity;
    final synthetic Long $groupId;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel this$0;

    public LocalAudioTabViewModel$copyLocalFile$1(Long p1, com.yunke.home.model.db.table.VoiceMaterialEntity p2, com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel p3, kotlin.coroutines.c p4)
    {
        this.$groupId = p1;
        this.$entity = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$copyLocalFile$1(this.$groupId, this.$entity, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel$copyLocalFile$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        com.yunke.home.model.db.table.VoiceMaterialEntity v1_1;
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.db.table.VoiceMaterialEntity v1_2 = this.label;
        String v2 = 0;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p14);
                com.android.lib.base.data.Resource v14_11 = this.$groupId;
                if (v14_11 != null) {
                    this.$entity.setGroupId(v14_11.longValue());
                }
                v1_1 = this.$entity;
                com.android.lib.base.data.Resource v14_2 = com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.a(this.this$0);
                com.yunke.home.model.response.AudioLibrary v6_1 = this.$entity.getFilePath();
                this.L$0 = v1_1;
                this.label = 1;
                p14 = v14_2.b("audios", v6_1, this);
                if (p14 != v0_0) {
                    v1_1.setFilePath(((String) p14));
                    com.android.lib.base.data.Resource v14_5 = com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.b(this.this$0);
                    com.yunke.home.model.db.table.VoiceMaterialEntity v1_4 = this.$entity;
                    this.L$0 = 0;
                    this.label = 2;
                    p14 = v14_5.g(v1_4, this);
                    if (p14 == v0_0) {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 == 1) {
                    v1_1 = ((com.yunke.home.model.db.table.VoiceMaterialEntity) this.L$0);
                    kotlin.e.b(p14);
                } else {
                    if (v1_2 != 2) {
                        kotlin.l v13_2 = new IllegalStateException;
                        v13_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_2;
                    } else {
                        kotlin.e.b(p14);
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v0_8) {
            com.android.lib.base.data.Resource v14_10 = v0_8;
            timber.log.Timber.a.s(v14_10);
            com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.c(this.this$0).postValue(com.android.lib.base.data.Resource.Companion.error(v14_10));
            return kotlin.l.a;
        }
        com.android.lib.base.data.Resource v0_2 = ((Number) p14).longValue();
        com.android.lib.base.data.Resource v14_9 = com.yunke.home.ui.voicebank.add.local.LocalAudioTabViewModel.c(this.this$0);
        com.yunke.home.model.response.AudioLibrary v6_2 = String.valueOf(v0_2);
        int v7_0 = this.$entity.getFileName();
        int v8_0 = this.$entity.getFilePath();
        int v9_0 = this.$entity.getVoiceDuration();
        com.android.lib.base.data.Resource v0_7 = this.$entity.getCreateTime();
        if (v0_7 != null) {
            v2 = a3.k.e(v0_7);
        }
        v14_9.postValue(com.android.lib.base.data.Resource.Companion.success(new com.yunke.home.model.vo.ChooseAudioLibraryVO(0, new com.yunke.home.model.response.AudioLibrary(v6_2, v7_0, v8_0, v9_0, v2), this.$entity.getOrder(), 0, 0, 0, 57, 0)));
        return kotlin.l.a;
    }
}
