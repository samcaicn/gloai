package com.yunke.helper.ui.function;
public final class FunctionUiHelper$choosePhoto$1 implements com.hjq.permissions.e {
    final synthetic androidx.fragment.app.Fragment a;
    final synthetic boolean b;
    final synthetic Boolean c;
    final synthetic java.util.List d;
    final synthetic int e;
    final synthetic android.app.Activity f;

    FunctionUiHelper$choosePhoto$1(androidx.fragment.app.Fragment p1, boolean p2, Boolean p3, java.util.List p4, int p5, android.app.Activity p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        android.app.Activity v2 = this.f;
        new com.lxj.xpopup.XPopup$Builder(this.f).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.function.FunctionUiHelper$choosePhoto$1$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        com.luck.picture.lib.PictureSelectionModel v2_9 = com.luck.picture.lib.PictureSelector.create(this.a);
        if (!this.b) {
            v3_1 = com.luck.picture.lib.config.PictureMimeType.ofVideo();
        } else {
            v3_1 = com.luck.picture.lib.config.PictureMimeType.ofImage();
        }
        int v3_5;
        com.luck.picture.lib.PictureSelectionModel v2_2 = v2_9.openGallery(v3_1).imageEngine(com.yunke.common.g.a());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, Boolean.TRUE)) {
            v3_5 = 9;
        } else {
            v3_5 = 1;
        }
        int v3_9 = 0;
        v2_2.maxSelectNum(v3_5).maxVideoSelectNum(1).selectionData(this.d).imageSpanCount(4).selectionMode(2).isCamera(0).glideOverride(160, 160).isGif(v3_9).compress(v3_9).forResult(this.e);
        return;
    }
}
