package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$copyLocalFile$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $data;
    final synthetic Integer $groupId;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$copyLocalFile$1(java.util.List p1, Integer p2, com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p3, kotlin.coroutines.c p4)
    {
        this.$data = p1;
        this.$groupId = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$copyLocalFile$1(this.$data, this.$groupId, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$copyLocalFile$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        android.app.Application v3_1;
        com.yunke.home.model.db.dao.VideoMaterialDao v1_1;
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.db.dao.VideoMaterialDao v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p7);
                v3_1 = this.$data.iterator();
            } else {
                if (v1_2 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    v1_1 = ((com.yunke.home.model.db.table.VideoMaterialEntity) this.L$1);
                    v3_1 = ((java.util.Iterator) this.L$0);
                    kotlin.e.b(p7);
                    v1_1.setFilePath(((String) p7));
                }
            }
        } catch (com.android.lib.base.data.Resource v7_14) {
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v7_14));
            return kotlin.l.a;
        }
        if (!v3_1.hasNext()) {
            com.android.lib.base.data.Resource v7_5 = this.$data.iterator();
            while (v7_5.hasNext()) {
                com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).videoMaterialDao().addVideoMaterial(((com.yunke.home.model.db.table.VideoMaterialEntity) v7_5.next()));
            }
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
            return kotlin.l.a;
        } else {
            v1_1 = ((com.yunke.home.model.db.table.VideoMaterialEntity) v3_1.next());
            com.android.lib.base.data.Resource v7_9 = this.$groupId;
            if (v7_9 != null) {
                v1_1.setGroupId(v7_9.intValue());
            }
            com.android.lib.base.data.Resource v7_13 = com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.b(this.this$0);
            String v5 = v1_1.getFilePath();
            this.L$0 = v3_1;
            this.L$1 = v1_1;
            this.label = 1;
            p7 = v7_13.b("videos", v5, this);
            if (p7 != v0_0) {
            } else {
                return v0_0;
            }
        }
    }
}
