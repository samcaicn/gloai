package com.yunke.helper.wechatimageslicer;
 class SliceNinePieceOfPhotoActivity$a implements com.yunke.helper.wechatimageslicer.slicer.d$a {
    final synthetic com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity a;

    SliceNinePieceOfPhotoActivity$a(com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        android.widget.Toast.makeText(this.a, "切片失败", 0).show();
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.Q(this.a).setVisibility(8);
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.R(this.a).setVisibility(8);
        return;
    }

    public void b(android.graphics.Bitmap p5, java.util.List p6)
    {
        p5.recycle();
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.M(this.a).m(0);
        android.view.View v5_2 = com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.P(this.a).iterator();
        while (v5_2.hasNext()) {
            android.widget.ImageView v1_16 = ((android.widget.ImageView) v5_2.next());
            v1_16.setImageBitmap(0);
            v1_16.setVisibility(8);
        }
        if (com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.O(this.a) != null) {
            android.view.View v5_7 = com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.O(this.a).iterator();
            while (v5_7.hasNext()) {
                ((android.graphics.Bitmap) v5_7.next()).recycle();
            }
        }
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.S(this.a, 0);
        int v0_0 = 0;
        while (v0_0 < com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.N(this.a).size()) {
            ((android.widget.ImageView) com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.N(this.a).get(v0_0)).setImageBitmap(((android.graphics.Bitmap) p6.get(v0_0)));
            ((android.widget.ImageView) com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.N(this.a).get(v0_0)).setVisibility(0);
            v0_0++;
        }
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.S(this.a, p6);
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.Q(this.a).setVisibility(8);
        com.yunke.helper.wechatimageslicer.SliceNinePieceOfPhotoActivity.R(this.a).setVisibility(8);
        return;
    }
}
