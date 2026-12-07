package com.yunke.helper.ui.materialHome.newTask;
public final class LocalityWechatSendVideoTaskActivity$choosePhoto$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity a;
    final synthetic java.util.List b;

    LocalityWechatSendVideoTaskActivity$choosePhoto$1(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "permissions");
        super.a(p14, p15);
        com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity v2 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v2, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$choosePhoto$1$onDenied$1(v2, p14))).P();
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        int v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        com.luck.picture.lib.PictureSelectionModel v2_10 = com.luck.picture.lib.PictureSelector.create(this.a);
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.Q(this.a), "locality_xhs_send_video_type")) {
            v3_2 = com.luck.picture.lib.config.PictureMimeType.ofAll();
        } else {
            v3_2 = com.luck.picture.lib.config.PictureMimeType.ofVideo();
        }
        v2_10.openGallery(v3_2).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).maxVideoSelectNum(1).selectionData(this.b).imageSpanCount(4).selectionMode(1).isCamera(0).glideOverride(160, 160).isGif(0).compress(0).forResult(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.P(this.a));
        return;
    }
}
