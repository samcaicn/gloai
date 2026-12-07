package com.yunke.helper.assistreply.context;
public final class SessionContext$Companion {

    private SessionContext$Companion()
    {
        return;
    }

    public synthetic SessionContext$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final java.util.List a(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "messages");
        int v0_4 = p4.listIterator(p4.size());
        while (v0_4.hasPrevious()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v0_4.previous()).n(), Boolean.TRUE)) {
                int v0_1 = v0_4.nextIndex();
            }
            if (v0_1 >= 0) {
                return p4.subList((v0_1 + 1), p4.size());
            } else {
                return p4;
            }
        }
        v0_1 = -1;
    }
}
