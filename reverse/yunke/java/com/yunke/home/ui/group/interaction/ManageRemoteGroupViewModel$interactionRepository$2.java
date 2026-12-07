package com.yunke.home.ui.group.interaction;
final class ManageRemoteGroupViewModel$interactionRepository$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$interactionRepository$2 INSTANCE;

    static ManageRemoteGroupViewModel$interactionRepository$2()
    {
        com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$interactionRepository$2.INSTANCE = new com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$interactionRepository$2();
        return;
    }

    public ManageRemoteGroupViewModel$interactionRepository$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.InteractionRepository invoke()
    {
        this = new com.yunke.home.data.InteractionRepository;
        this(((com.yunke.home.data.f) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.f)));
        return this;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
