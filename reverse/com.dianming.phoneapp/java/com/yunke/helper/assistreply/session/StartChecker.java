package com.yunke.helper.assistreply.session;
public final class StartChecker {
    public static final int a;

    static StartChecker()
    {
        return;
    }

    public StartChecker()
    {
        return;
    }

    public final com.yunke.helper.assistreply.session.StartCheckResult a(com.yunke.helper.accessibility.chatdetect.ChatPageInfo p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "info");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.k(), Boolean.FALSE)) {
            com.yunke.helper.accessibility.chatdetect.VisibleMessage v0_3 = p5.i();
            com.yunke.helper.assistreply.session.StartCheckResult$Proceed v5_1 = p5.j();
            int v1_0 = 0;
            if ((v5_1 == null) || (!v5_1.isEmpty())) {
                com.yunke.helper.assistreply.session.StartCheckResult$Proceed v5_2 = v5_1.iterator();
                while (v5_2.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v5_2.next()).n(), Boolean.TRUE)) {
                        v1_0 = 1;
                        break;
                    }
                }
            }
            return new com.yunke.helper.assistreply.session.StartCheckResult$Proceed(v0_3, v1_0);
        } else {
            return com.yunke.helper.assistreply.session.StartCheckResult$WaitForBottom.b;
        }
    }
}
