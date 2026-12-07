package com.yunke.helper.wechatimageslicer;
 class SliceNinePieceOfPhotoActivity$b implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity a;

    SliceNinePieceOfPhotoActivity$b(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p3)
    {
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "九宫格切图", String.valueOf(59));
        return;
    }
}
