package com.yunke.versioncontrol.adapter;
 class ClockPhotoAdapter$1 implements com.luck.picture.lib.interfaces.OnResultCallbackListener {
    final synthetic com.yunke.versioncontrol.adapter.ClockPhotoAdapter this$0;

    public ClockPhotoAdapter$1(com.yunke.versioncontrol.adapter.ClockPhotoAdapter p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCancel()
    {
        return;
    }

    public void onResult(java.util.ArrayList p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v2 = 0;
        while (v2 < p5.size()) {
            v0_1.add(((com.luck.picture.lib.entity.LocalMedia) p5.get(v2)).getRealPath());
            v2++;
        }
        com.yunke.versioncontrol.adapter.ClockPhotoAdapter.access$200(this.this$0).addAll(0, v0_1);
        this.this$0.notifyDataSetChanged();
        return;
    }
}
