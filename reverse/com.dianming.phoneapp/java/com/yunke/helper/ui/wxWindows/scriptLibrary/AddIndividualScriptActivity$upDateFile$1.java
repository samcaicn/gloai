package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity$upDateFile$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity a;

    AddIndividualScriptActivity$upDateFile$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        String v3_1;
        super.onError(p3);
        StringBuilder v0_3 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.O(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        v0_3.t();
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p3.getMessage();
        }
        if (v3_1 == null) {
            v3_1 = "请稍后重试！";
        }
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("上传失败，");
        v0_2.append(v3_1);
        com.yunke.helper.util.f.a(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p9)
    {
        if ((p9 == null) || ((p9.getData() == null) || (p9.getData().size() <= 0))) {
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v9_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.O(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_1);
            v9_1.t();
            com.yunke.helper.util.f.a("上传异常！");
            return;
        } else {
            java.util.List v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.N(this.a);
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1 = 0;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                v0_1 = 0;
            }
            java.util.List v0_4 = v0_1.getData().iterator();
            while (v0_4.hasNext()) {
                com.yunke.common.net.entity.MaterialMsgsEntity v3_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_4.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getType(), "6"))))) {
                    boolean v4_9 = p9.getData().iterator();
                    while (v4_9.hasNext()) {
                        String v5_6 = ((com.yunke.common.net.entity.UploadProbeEntity) v4_9.next());
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getFileName(), v5_6.getOriginName())) {
                            v3_2.setContent(v5_6.getUrl());
                        }
                    }
                }
            }
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v9_3 = this.a;
            java.util.List v0_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.N(v9_3);
            if (v0_5 != null) {
                v1 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            }
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.K(v9_3, v1.getData());
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_3 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.O(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
        v2_3.t();
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
