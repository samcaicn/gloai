package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseRemoteInteractionTypeFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment this$0;

    public ChooseRemoteInteractionTypeFragment$subscribe$1(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p2)
    {
        if ((p2 instanceof p.a)) {
            com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.z(this.this$0).clear();
            if (!((java.util.Collection) ((p.a) p2).c()).isEmpty()) {
                com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.z(this.this$0).addAll(((java.util.Collection) ((p.a) p2).c()));
            }
            com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.D(this.this$0);
            com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment.E(this.this$0);
        }
        return;
    }
}
