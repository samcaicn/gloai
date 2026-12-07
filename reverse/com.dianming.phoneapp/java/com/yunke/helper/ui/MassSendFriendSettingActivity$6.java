package com.yunke.helper.ui;
 class MassSendFriendSettingActivity$6 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.MassSendFriendSettingActivity a;

    MassSendFriendSettingActivity$6(com.yunke.helper.ui.MassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        super.a(p14, p15);
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(this.a, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.MassSendFriendSettingActivity$6$1(this, p14))).P();
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        com.luck.picture.lib.PictureSelector.create(this.a).openGallery(com.luck.picture.lib.config.PictureMimeType.ofAll()).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(2).isCamera(1).isZoomAnim(1).enableCrop(0).compress(0).synOrAsy(1).glideOverride(160, 160).isGif(0).openClickSound(0).forResult(188);
        return;
    }
}
