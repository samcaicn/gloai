package com.yunke.rpa.business.scripts.custom;
final class CustomLivePlatformHandler$startLive$1 extends kotlin.jvm.internal.Lambda implements j4.q {
    final synthetic com.yunke.rpa.business.scripts.custom.b this$0;

    public CustomLivePlatformHandler$startLive$1(com.yunke.rpa.business.scripts.custom.b p1)
    {
        this.this$0 = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((Boolean) p1).booleanValue(), ((com.yunke.api.live.model.LivePlatform) p2), ((String) p3));
        return kotlin.l.a;
    }

    public final void invoke(boolean p9, com.yunke.api.live.model.LivePlatform p10, String p11)
    {
        if ((p9 == null) || ((p10 == null) || (p11 == null))) {
            com.yunke.rpa.business.scripts.custom.b v8_2 = this.this$0;
            kotlinx.coroutines.u1 v9_3 = v8_2.d;
            if (v9_3 != null) {
                kotlinx.coroutines.u1$a.b(v9_3, 0, 1, 0);
            }
            v8_2.d = 0;
            return;
        } else {
            com.yunke.rpa.business.scripts.custom.b v8_1 = this.this$0;
            kotlinx.coroutines.u1 v9_1 = v8_1.d;
            if (v9_1 != null) {
                kotlinx.coroutines.u1$a.b(v9_1, 0, 1, 0);
            }
            v8_1.d = 0;
            v8_1.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$startMonitor$1(v8_1, p10, p11, 0), 3, 0);
            return;
        }
    }
}
