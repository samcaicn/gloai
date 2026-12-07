package com.yunke.lib_http.account;
public final class AccountReadySyncKt {

    public static final com.yunke.lib_http.account.AccountReadyStartAction decideAccountReadyStartAction(String p0)
    {
        p0.getClass();
        if (p0.length() <= 0) {
            return com.yunke.lib_http.account.AccountReadyStartAction.CONTINUE_INITIAL_SYNC;
        } else {
            return com.yunke.lib_http.account.AccountReadyStartAction.MARK_READY_WITHOUT_EVENT;
        }
    }

    public static final boolean shouldPublishInitialAccountReady(boolean p0, String p1)
    {
        p1.getClass();
        if ((p0 != 0) || (p1.length() <= 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final boolean shouldSyncWorkbenchAccount(boolean p0)
    {
        return (p0 ^ 1);
    }
}
