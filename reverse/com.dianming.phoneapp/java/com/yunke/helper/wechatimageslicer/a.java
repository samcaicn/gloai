package com.yunke.helper.wechatimageslicer;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity a;
    public final synthetic java.io.File b;

    public synthetic a(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p1, java.io.File p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.K(this.a, this.b);
        return;
    }
}
