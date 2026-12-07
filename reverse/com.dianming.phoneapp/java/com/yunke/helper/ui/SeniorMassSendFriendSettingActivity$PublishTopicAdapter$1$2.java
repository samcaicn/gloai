package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1$2 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1 a;

    SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1$2(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1 p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        super.a(p14, p15);
        new com.lxj.xpopup.XPopup$Builder(this.a.a.f).r(new com.yunke.common.dialog.DialogCommonText(this.a.a.f, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter$1$2$1(this, p14))).P();
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        com.luck.picture.lib.PictureSelector.create(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter.b(this.a.a)).openGallery(com.luck.picture.lib.config.PictureMimeType.ofVideo()).imageEngine(com.yunke.common.g.a()).maxVideoSelectNum(99).minVideoSelectNum(1).imageSpanCount(4).selectionMode(2).selectionData(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.R(this.a.a.f)).isCamera(1).enableCrop(0).compress(0).glideOverride(160, 160).isGif(0).forResult(3);
        return;
    }
}
