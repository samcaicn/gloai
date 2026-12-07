package com.yunke.helper.service;
public final class WindowDataUpdateService$getRepeatFriend$1 extends com.yunke.net.a {

    WindowDataUpdateService$getRepeatFriend$1()
    {
        return;
    }

    public void a(com.yunke.common.net.entity.DataIntEntity p3)
    {
        if (p3 != null) {
            p3.getData();
        }
        if ((p3 != null) && (p3.getData() == 1)) {
            org.greenrobot.eventbus.EventBus.getDefault().postSticky(p3);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataIntEntity) p1));
        return;
    }
}
