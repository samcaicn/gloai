package com.yunke.helper.dialog;
public final class HomeMaterialLabelDialog$getGroupLabel$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.dialog.HomeMaterialLabelDialog a;

    HomeMaterialLabelDialog$getGroupLabel$1(com.yunke.helper.dialog.HomeMaterialLabelDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        if ((p7 != 0) && (p7.getData() != null)) {
            java.util.List v0_2 = new java.util.ArrayList();
            if (((com.yunke.common.net.entity.MaterialGroupAllListEntity) p7.getData()).getList() != null) {
                v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(1, this.a.d0("我的分组")));
                com.yunke.common.net.entity.MaterialGroupNameEntity v1_6 = ((com.yunke.common.net.entity.MaterialGroupAllListEntity) p7.getData()).getList().iterator();
                while (v1_6.hasNext()) {
                    com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity v3_8 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v1_6.next());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "materialGroupNameEntity");
                    v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, v3_8));
                }
            }
            if (((com.yunke.common.net.entity.MaterialGroupAllListEntity) p7.getData()).getHideList() != null) {
                v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(2, this.a.d0("更多模块")));
                int v7_4 = ((com.yunke.common.net.entity.MaterialGroupAllListEntity) p7.getData()).getHideList().iterator();
                while (v7_4.hasNext()) {
                    com.yunke.common.net.entity.MaterialGroupNameEntity v1_14 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v7_4.next());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "materialGroupNameEntity");
                    v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(4, v1_14));
                }
            }
            int v7_6 = com.yunke.helper.dialog.HomeMaterialLabelDialog.a0(this.a);
            if (v7_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v7_6 = 0;
            }
            v7_6.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_2));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
