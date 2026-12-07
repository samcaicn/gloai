package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudPickFragment$roomId$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment this$0;

    public LiveScriptCloudPickFragment$roomId$2(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final String invoke()
    {
        String v1_3;
        String v1_2 = this.this$0.getArguments();
        if (v1_2 == null) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.getString("room_id");
        }
        if (v1_3 == null) {
            v1_3 = "";
        }
        return v1_3;
    }
}
