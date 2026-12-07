package com.yunke.api.live;
public final class LiveBroadcastUtil {
    public static final com.yunke.api.live.LiveBroadcastUtil a;
    public static final kotlin.c b;

    static LiveBroadcastUtil()
    {
        com.yunke.api.live.LiveBroadcastUtil.a = new com.yunke.api.live.LiveBroadcastUtil();
        com.yunke.api.live.LiveBroadcastUtil.b = kotlin.d.a(com.yunke.api.live.LiveBroadcastUtil$WXZ_PACKAGE$2.INSTANCE);
        return;
    }

    private LiveBroadcastUtil()
    {
        return;
    }

    public final java.util.List a()
    {
        return ((java.util.List) com.yunke.api.live.LiveBroadcastUtil.b.getValue());
    }

    public final void b(boolean p4)
    {
        String v0_5 = new StringBuilder();
        v0_5.append("sendRpaState ");
        v0_5.append(p4);
        String v1_5 = new Object[0];
        timber.log.Timber.a.a(v0_5.toString(), v1_5);
        android.content.Intent v3_1 = new android.content.Intent;
        v3_1("com.yunke.live.state");
        String v0_4 = com.yunke.api.live.LiveBroadcastUtil.a.a().iterator();
        while (v0_4.hasNext()) {
            String v1_2 = ((String) v0_4.next());
            if (com.android.lib.base.utils.a.i(v1_2)) {
                v3_1.setPackage(v1_2);
                break;
            }
        }
        v3_1.putExtra("liveState", p4);
        com.yunke.base.YKAppContext.Companion.getContext().sendBroadcast(v3_1);
        return;
    }
}
