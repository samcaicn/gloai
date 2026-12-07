package com.yunke.versioncontrol.widget.holder;
 class RecommendAppHolder$1 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.widget.holder.RecommendAppHolder this$0;

    public RecommendAppHolder$1(com.yunke.versioncontrol.widget.holder.RecommendAppHolder p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.widget.holder.RecommendAppHolder$1$1(this));
        return;
    }
}
