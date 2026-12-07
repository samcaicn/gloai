package com.yunke.helper.ui.materialHome.newTask;
final class LocalityWechatSendVideoTaskActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity a;

    LocalityWechatSendVideoTaskActivity$initLiveData$1(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        if ((p7 == null) || (p7.isEmpty())) {
            com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity v7_4 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.O(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4);
            v7_4.t();
            return;
        } else {
            String v0_1 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.N(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                v0_1 = 0;
            }
            String v0_5 = v0_1.getData().iterator();
            while (v0_5.hasNext()) {
                String v2_3 = ((com.luck.picture.lib.entity.LocalMedia) v0_5.next()).getMimeType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "datum.mimeType");
                if (kotlin.text.StringsKt.startsWith$default(v2_3, "video", 0, 2, 0)) {
                    String v0_6 = "3";
                }
                String v1_2 = new StringBuffer();
                com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity v7_2 = p7.iterator();
                while (v7_2.hasNext()) {
                    v1_2.append(((com.yunke.common.net.entity.UploadProbeEntity) v7_2.next()).getUrl());
                    v1_2.append(",");
                }
                com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity v7_3 = this.a;
                String v1_3 = v1_2.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "content.toString()");
                com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.K(v7_3, v0_6, v1_3);
                return;
            }
            v0_6 = "2";
        }
    }
}
