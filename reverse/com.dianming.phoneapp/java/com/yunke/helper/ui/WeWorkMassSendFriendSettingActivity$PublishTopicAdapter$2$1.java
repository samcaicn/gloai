package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2 a;

    WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$1(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2 p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        super.a(p14, p15);
        new com.lxj.xpopup.XPopup$Builder(this.a.a.f).r(new com.yunke.common.dialog.DialogCommonText(this.a.a.f, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$1$1(this, p14))).P();
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        com.luck.picture.lib.PictureSelector.create(this.a.a.f).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(6).minSelectNum(1).imageSpanCount(4).selectionMode(2).previewImage(1).isCamera(1).enableCrop(0).compress(0).isGif(0).openClickSound(0).forResult(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.g0());
        return;
    }
}
