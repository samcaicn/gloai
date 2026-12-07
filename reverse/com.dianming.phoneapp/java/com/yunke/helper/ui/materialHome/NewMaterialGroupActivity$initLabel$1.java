package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity$initLabel$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.NewMaterialGroupActivity a;

    NewMaterialGroupActivity$initLabel$1(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p8)
    {
        if ((p8 != null) && ((p8.getData() != null) && ((((com.yunke.common.net.entity.MaterialGroupAllListEntity) p8.getData()).getList() != null) && (((com.yunke.common.net.entity.MaterialGroupAllListEntity) p8.getData()).getList().size() > 0)))) {
            java.util.Iterator v8_4 = ((com.yunke.common.net.entity.MaterialGroupAllListEntity) p8.getData()).getList().iterator();
            while (v8_4.hasNext()) {
                String v0_11 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v8_4.next());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_11.getName(), com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.O(this.a))) {
                    if ((v0_11.getIsAuth() == 1) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_11.getName(), "对话消息")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_11.getName(), "短视频")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_11.getName(), "商城素材")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_11.getName(), "朋友圈")))))) {
                        java.util.ArrayList v1_14 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.N(this.a);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_14);
                        String v6_1 = v0_11.getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "entity.id");
                        String v0_15 = v0_11.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "entity.name");
                        v1_14.add(new com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity(v6_1, v0_15, 0));
                    }
                } else {
                    String v6_0 = v0_11.getId();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "entity.id");
                    String v0_0 = v0_11.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "entity.name");
                    java.util.ArrayList v1_1 = new com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity(v6_0, v0_0, 1);
                    String v0_3 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.N(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                    v0_3.add(0, v1_1);
                }
            }
        }
        java.util.Iterator v8_6 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.N(this.a);
        if ((v8_6 != null) && (!v8_6.isEmpty())) {
            return;
        } else {
            java.util.Iterator v8_9 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.M(this.a);
            if (v8_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_9 = 0;
            }
            v8_9.groupLabel.setVisibility(8);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
