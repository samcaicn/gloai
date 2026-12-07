package com.yunke.helper.ui.materialHome.newTask;
public final class NewGroupTaskActivity$selectPicOrVideo$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity a;
    final synthetic String b;

    NewGroupTaskActivity$selectPicOrVideo$1(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity v2 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$selectPicOrVideo$1$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p3, boolean p4)
    {
        int v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "permissions");
        com.luck.picture.lib.PictureSelectionModel v3_10 = com.luck.picture.lib.PictureSelector.create(this.a);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "1")) {
            v4_1 = com.luck.picture.lib.config.PictureMimeType.ofVideo();
        } else {
            v4_1 = com.luck.picture.lib.config.PictureMimeType.ofImage();
        }
        int v4_8;
        com.luck.picture.lib.PictureSelectionModel v3_9 = v3_10.openGallery(v4_1).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).imageSpanCount(4).selectionMode(1).isCamera(0).glideOverride(160, 160).isGif(0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.b, "1")) {
            v4_8 = com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.P(this.a);
        } else {
            v4_8 = com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.O(this.a);
        }
        v3_9.forResult(v4_8);
        return;
    }
}
