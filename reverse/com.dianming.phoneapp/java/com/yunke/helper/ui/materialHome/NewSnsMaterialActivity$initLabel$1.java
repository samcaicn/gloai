package com.yunke.helper.ui.materialHome;
public final class NewSnsMaterialActivity$initLabel$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.NewSnsMaterialActivity a;

    NewSnsMaterialActivity$initLabel$1(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p10)
    {
        int v0_0 = 0;
        if ((p10 != null) && ((p10.getData() != null) && ((((com.yunke.common.net.entity.MaterialGroupAllListEntity) p10.getData()).getList() != null) && (((com.yunke.common.net.entity.MaterialGroupAllListEntity) p10.getData()).getList().size() > 0)))) {
            androidx.constraintlayout.widget.Group v10_4 = ((com.yunke.common.net.entity.MaterialGroupAllListEntity) p10.getData()).getList().iterator();
            while (v10_4.hasNext()) {
                String v1_16 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v10_4.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v1_16.getName(), com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.N(this.a))) {
                    String v7_5;
                    java.util.ArrayList v2_15 = v1_16.getId();
                    String v7_4 = com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.O(this.a);
                    if (v7_4 == null) {
                        v7_5 = 0;
                    } else {
                        v7_5 = v7_4.a();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_15, v7_5)) {
                        java.util.ArrayList v2_9 = this.a;
                        String v8 = v1_16.getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8, "entity.id");
                        String v1_3 = v1_16.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "entity.name");
                        com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.R(v2_9, new com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity(v8, v1_3, 1));
                        String v1_5 = com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.M(this.a);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
                        java.util.ArrayList v2_11 = com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.O(this.a);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_11);
                        v1_5.add(0, v2_11);
                    }
                }
                if ((v1_16.getIsAuth() == 1) && ((v1_16.getIsDefault() != 1) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_16.getName(), "对话消息")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_16.getName(), "短视频")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_16.getName(), "商城素材")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_16.getName(), "朋友圈"))))))) {
                    java.util.ArrayList v2_8 = com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.M(this.a);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_8);
                    String v7_0 = v1_16.getId();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "entity.id");
                    String v1_1 = v1_16.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "entity.name");
                    v2_8.add(new com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity(v7_0, v1_1, 0));
                }
            }
        }
        androidx.constraintlayout.widget.Group v10_6 = com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.M(this.a);
        if ((v10_6 != null) && (!v10_6.isEmpty())) {
            int v0_2 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.M(this.a));
            String v1_13 = new StringBuilder();
            v1_13.append("---");
            v1_13.append(v0_2);
            com.yunke.util.LogUtils.a.c(v1_13.toString());
            return;
        } else {
            androidx.constraintlayout.widget.Group v10_10 = com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.L(this.a);
            if (v10_10 != null) {
                v0_0 = v10_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.groupLabel.setVisibility(8);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
