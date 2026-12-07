package com.yunke.lib_http.account;
public final class AccountManageKt {

    public static final boolean shouldNotifyWorkbenchAccountChanged(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        if ((p2.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p2, p1))) {
            return 0;
        } else {
            return 1;
        }
    }
}
