package com.yunke.versioncontrol;
 class MainActivity$1 implements u0.j {
    final synthetic com.yunke.versioncontrol.MainActivity this$0;

    public MainActivity$1(com.yunke.versioncontrol.MainActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onRefresh()
    {
        com.elvishew.xlog.XLog$Log.d("MainActivity_VER", "下拉刷新触发");
        com.yunke.versioncontrol.MainActivity.access$000(this.this$0);
        this.this$0.loadData();
        return;
    }
}
