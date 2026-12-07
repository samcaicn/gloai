package com.yunke.helper.ui.home;
final class MainActivity$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$bindLiveData$1(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.common.net.entity.MsgNotReadEntity p2)
    {
        com.yunke.helper.ui.home.MainActivity.Q(this.a).C().postValue(p2);
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.common.net.entity.MsgNotReadEntity) p1));
        return;
    }
}
