package com.yunke.material;
 class PublishMaterialActivity$m$b$a implements com.hjq.permissions.e {
    final synthetic com.yunke.material.PublishMaterialActivity$m$b a;

    PublishMaterialActivity$m$b$a(com.yunke.material.PublishMaterialActivity$m$b p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p14, boolean p15)
    {
        super.a(p14, p15);
        new com.lxj.xpopup.XPopup$Builder(this.a.b.e).r(new com.yunke.common.dialog.DialogCommonText(this.a.b.e, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", "取消", "去开启", 0, 0, 0, 0, 0, new com.yunke.material.PublishMaterialActivity$m$b$a$a(this, p14))).P();
        return;
    }

    public void b(java.util.List p6, boolean p7)
    {
        com.luck.picture.lib.PictureSelectionModel v6_0 = this.a;
        int v2 = 0;
        int v3 = 1;
        if ((v6_0.a != 0) || (!com.yunke.material.PublishMaterialActivity$m.b(v6_0.b).equals(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO))) {
            if (this.a.b.c.size() < 9) {
                com.luck.picture.lib.PictureSelector.create(this.a.b.e).openGallery(com.luck.picture.lib.config.PictureMimeType.ofImage()).imageEngine(com.yunke.common.g.a()).maxSelectNum(9).minSelectNum(v3).imageSpanCount(4).selectionMode(2).previewImage(1).isCamera(1).enableCrop(0).compress(v2).isGif(v2).openClickSound(0).forResult(com.yunke.material.PublishMaterialActivity.Z());
                return;
            } else {
                return;
            }
        } else {
            com.luck.picture.lib.PictureSelector.create(com.yunke.material.PublishMaterialActivity$m.a(this.a.b)).openGallery(com.luck.picture.lib.config.PictureMimeType.ofVideo()).imageEngine(com.yunke.common.g.a()).maxSelectNum(1).minSelectNum(v3).imageSpanCount(4).selectionMode(2).previewImage(1).previewVideo(v3).enablePreviewAudio(v3).isCamera(v3).isZoomAnim(v3).enableCrop(v2).compress(0).synOrAsy(1).glideOverride(160, 160).isGif(v2).freeStyleCropEnabled(1).openClickSound(0).minimumCompressSize(100).forResult(com.yunke.material.PublishMaterialActivity.a0());
            return;
        }
    }
}
