package com.yunke.material;
 class PublishMaterialActivity$d implements android.media.MediaPlayer$OnPreparedListener {
    final synthetic com.yunke.material.PublishMaterialActivity a;

    PublishMaterialActivity$d(com.yunke.material.PublishMaterialActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onPrepared(android.media.MediaPlayer p2)
    {
        com.yunke.material.PublishMaterialActivity.S(this.a).setLooping(1);
        com.yunke.material.PublishMaterialActivity.S(this.a).x();
        return;
    }
}
