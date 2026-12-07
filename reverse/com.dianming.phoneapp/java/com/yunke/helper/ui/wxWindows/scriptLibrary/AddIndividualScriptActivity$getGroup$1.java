package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity$getGroup$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity a;
    final synthetic String b;

    AddIndividualScriptActivity$getGroup$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p8)
    {
        if ((p8 != null) && ((p8.getData() != null) && (((com.yunke.entity.YunkePageListCountEntity) p8.getData()).getPageList() != null))) {
            java.util.Iterator v8_3 = ((com.yunke.entity.YunkePageListCountEntity) p8.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "body.data.pageList");
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v0_1 = this.a;
            String v1 = this.b;
            java.util.Iterator v8_4 = v8_3.iterator();
            while (v8_4.hasNext()) {
                java.util.Iterator v2_2 = ((com.yunke.common.net.entity.ScriptGroupNameEntity) v8_4.next());
                com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity v3_0 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.M(v0_1);
                if (v3_0 != null) {
                    String v5_1 = String.valueOf(v2_2.getId());
                    java.util.Iterator v2_3 = v2_2.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "it.name");
                    v3_0.add(new com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity(v5_1, v2_3, 0));
                }
                if (!android.text.TextUtils.isEmpty(v1)) {
                    java.util.Iterator v2_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.M(v0_1);
                    if (v2_5 != null) {
                        java.util.Iterator v2_6 = v2_5.iterator();
                        while (v2_6.hasNext()) {
                            com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity v3_3 = ((com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity) v2_6.next());
                            v3_3.f(kotlin.jvm.internal.Intrinsics.areEqual(v3_3.b(), v1));
                        }
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
