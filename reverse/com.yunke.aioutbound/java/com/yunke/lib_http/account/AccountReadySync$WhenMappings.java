package com.yunke.lib_http.account;
public final synthetic class AccountReadySync$WhenMappings {
    public static final synthetic int[] $EnumSwitchMapping$0;

    static AccountReadySync$WhenMappings()
    {
        int[] v0_2 = new int[com.yunke.lib_http.account.AccountReadyStartAction.values().length];
        com.yunke.lib_http.account.AccountReadyStartAction.MARK_READY_WITHOUT_EVENT.ordinal()[int v1_2] = 1;
        try {
            com.yunke.lib_http.account.AccountReadyStartAction.CONTINUE_INITIAL_SYNC.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.lib_http.account.AccountReadySync$WhenMappings.$EnumSwitchMapping$0 = v0_2;
        return;
    }
}
