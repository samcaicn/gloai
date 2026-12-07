package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$2 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2 a;

    WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$2(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2 p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        super.a(p14, p15);
        new com.lxj.xpopup.XPopup$Builder(this.a.a.f).r(new com.yunke.common.dialog.DialogCommonText(this.a.a.f, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter$2$2$1(this, p14))).P();
        return;
    }

    public void b(java.util.List p3, boolean p4)
    {
        int v4_6 = 1;
        int v0_2 = 0;
        com.luck.picture.lib.PictureSelector.create(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter.a(this.a.a)).openGallery(com.luck.picture.lib.config.PictureMimeType.ofVideo()).imageEngine(com.yunke.common.g.a()).maxSelectNum((6 - this.a.a.d.size())).minSelectNum(1).imageSpanCount(4).selectionMode(2).previewImage(1).previewVideo(v4_6).enablePreviewAudio(v4_6).isCamera(v4_6).isZoomAnim(v4_6).enableCrop(0).compress(0).synOrAsy(1).glideOverride(160, 160).isGif(v0_2).freeStyleCropEnabled(1).openClickSound(v0_2).minimumCompressSize(100).forResult(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.h0());
        return;
    }
}
