package com.yunke.helper.dialog;
public final class ScriptLibraryGroupDialog$getGroupLabel$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.dialog.ScriptLibraryGroupDialog a;

    ScriptLibraryGroupDialog$getGroupLabel$1(com.yunke.helper.dialog.ScriptLibraryGroupDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        if ((p7 != 0) && (p7.getData() != null)) {
            java.util.List v0_2 = new java.util.ArrayList();
            v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(1, this.a.d0("我的分组")));
            if (((com.yunke.common.net.entity.ScriptLibraryGroupEntity) p7.getData()).getVisible() != null) {
                com.yunke.common.net.entity.MaterialGroupNameEntity v1_7 = ((com.yunke.common.net.entity.ScriptLibraryGroupEntity) p7.getData()).getVisible().iterator();
                while (v1_7.hasNext()) {
                    com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity v3_8 = ((com.yunke.common.net.entity.ScriptGroupEntity) v1_7.next());
                    if ((!com.yunke.common.net.PrivateDomainAddress.a.g()) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_8.getName(), "部门")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_8.getName(), "企业")))) {
                        String v5_3 = this.a;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "entity");
                        v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(3, v5_3.f0(v3_8)));
                    }
                }
            }
            v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(2, this.a.d0("更多模块")));
            if (((com.yunke.common.net.entity.ScriptLibraryGroupEntity) p7.getData()).getHide() != null) {
                int v7_4 = ((com.yunke.common.net.entity.ScriptLibraryGroupEntity) p7.getData()).getHide().iterator();
                while (v7_4.hasNext()) {
                    com.yunke.common.net.entity.MaterialGroupNameEntity v1_16 = ((com.yunke.common.net.entity.ScriptGroupEntity) v7_4.next());
                    boolean v4_3 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "entity");
                    v0_2.add(new com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity(4, v4_3.f0(v1_16)));
                }
            }
            int v7_6 = com.yunke.helper.dialog.ScriptLibraryGroupDialog.a0(this.a);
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
