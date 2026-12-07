package com.yunke.home.ui.liveStream.bgmusic.local.bygroup;
final class ChooseBGMusicLocalByGroupFragment$subscribe$1$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.android.lib.base.data.Resource $it;

    public ChooseBGMusicLocalByGroupFragment$subscribe$1$1(com.android.lib.base.data.Resource p1)
    {
        this.$it = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        Boolean v1_2;
        Boolean v1_1 = this.$it;
        if ((!(v1_1 instanceof p.a)) || (((java.util.Collection) ((p.a) v1_1).c()).isEmpty())) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return Boolean.valueOf(v1_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
