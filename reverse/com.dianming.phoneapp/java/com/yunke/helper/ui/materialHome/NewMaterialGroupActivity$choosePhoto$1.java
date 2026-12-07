package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity$choosePhoto$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.materialHome.NewMaterialGroupActivity a;
    final synthetic int b;

    NewMaterialGroupActivity$choosePhoto$1(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        com.yunke.helper.ui.materialHome.NewMaterialGroupActivity v2 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$choosePhoto$1$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        com.luck.picture.lib.PictureSelectionModel v2_12 = com.luck.picture.lib.PictureSelector.create(this.a);
        if (this.b != 1) {
            v3_1 = com.luck.picture.lib.config.PictureMimeType.ofVideo();
        } else {
            v3_1 = com.luck.picture.lib.config.PictureMimeType.ofImage();
        }
        int v3_5 = 0;
        v2_12.openGallery(v3_1).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).maxVideoSelectNum(1).imageSpanCount(4).selectionMode(2).isCamera(0).glideOverride(160, 160).isGif(v3_5).compress(v3_5).forResult(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.R(this.a));
        return;
    }
}
