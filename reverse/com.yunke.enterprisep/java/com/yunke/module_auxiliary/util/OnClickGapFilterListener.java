package com.yunke.module_auxiliary.util;
public abstract class OnClickGapFilterListener implements android.view.View$OnClickListener {
    private long lastTime;

    public OnClickGapFilterListener()
    {
        return;
    }

    public void onClick(android.view.View p7)
    {
        long v0 = System.currentTimeMillis();
        if ((v0 - this.lastTime) > 500) {
            this.lastTime = v0;
            this.onClickGapFilter(p7);
        }
        return;
    }

    public abstract void onClickGapFilter(android.view.View p0);
}
