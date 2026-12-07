package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity$choosePhoto$1$onGranted$1 implements com.luck.picture.lib.listener.OnResultCallbackListener {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity a;

    AddIndividualScriptActivity$choosePhoto$1$onGranted$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onCancel()
    {
        return;
    }

    public void onResult(java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "result");
        if (!p7.isEmpty()) {
            String v7_3 = ((com.luck.picture.lib.entity.LocalMedia) p7.get(0));
            if (v7_3 != null) {
                String v0_3;
                com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v1_0 = com.yunke.util.LogUtils.a;
                String v2_0 = v7_3.getFileName();
                String v3_1 = new StringBuilder();
                v3_1.append("fileLocalMedia: ");
                v3_1.append(v2_0);
                v1_0.c(v3_1.toString());
                String v2_2 = v7_3.getMimeType();
                String v3_3 = new StringBuilder();
                v3_3.append("fileLocalMedia.mimeType: ");
                v3_3.append(v2_2);
                v1_0.c(v3_3.toString());
                com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity v1_1 = this.a;
                String v2_4 = v7_3.getMimeType();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4);
                if (!kotlin.text.StringsKt.startsWith$default(v2_4, "video", 0, 2, 0)) {
                    v0_3 = "2";
                } else {
                    v0_3 = "3";
                }
                String v2_5 = v7_3.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "fileLocalMedia.realPath");
                String v7_1 = v7_3.getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "fileLocalMedia.fileName");
                com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity.J(v1_1, v0_3, v2_5, v7_1);
            }
        }
        return;
    }
}
