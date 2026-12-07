package com.yunke.lib_http.account;
public final enum class AccountReadyStartAction extends java.lang.Enum {
    private static final synthetic kotlin.enums.EnumEntries $ENTRIES;
    private static final synthetic com.yunke.lib_http.account.AccountReadyStartAction[] $VALUES;
    public static final enum com.yunke.lib_http.account.AccountReadyStartAction CONTINUE_INITIAL_SYNC;
    public static final enum com.yunke.lib_http.account.AccountReadyStartAction MARK_READY_WITHOUT_EVENT;

    private static final synthetic com.yunke.lib_http.account.AccountReadyStartAction[] $values()
    {
        return new com.yunke.lib_http.account.AccountReadyStartAction[] {com.yunke.lib_http.account.AccountReadyStartAction.MARK_READY_WITHOUT_EVENT, com.yunke.lib_http.account.AccountReadyStartAction.CONTINUE_INITIAL_SYNC});
    }

    static AccountReadyStartAction()
    {
        com.yunke.lib_http.account.AccountReadyStartAction.MARK_READY_WITHOUT_EVENT = new com.yunke.lib_http.account.AccountReadyStartAction("MARK_READY_WITHOUT_EVENT", 0);
        com.yunke.lib_http.account.AccountReadyStartAction.CONTINUE_INITIAL_SYNC = new com.yunke.lib_http.account.AccountReadyStartAction("CONTINUE_INITIAL_SYNC", 1);
        kotlin.enums.EnumEntries v0_1 = com.yunke.lib_http.account.AccountReadyStartAction.$values();
        com.yunke.lib_http.account.AccountReadyStartAction.$VALUES = v0_1;
        com.yunke.lib_http.account.AccountReadyStartAction.$ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(v0_1);
        return;
    }

    private AccountReadyStartAction(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.EnumEntries getEntries()
    {
        return com.yunke.lib_http.account.AccountReadyStartAction.$ENTRIES;
    }

    public static com.yunke.lib_http.account.AccountReadyStartAction valueOf(String p1)
    {
        return ((com.yunke.lib_http.account.AccountReadyStartAction) Enum.valueOf(com.yunke.lib_http.account.AccountReadyStartAction, p1));
    }

    public static com.yunke.lib_http.account.AccountReadyStartAction[] values()
    {
        return ((com.yunke.lib_http.account.AccountReadyStartAction[]) com.yunke.lib_http.account.AccountReadyStartAction.$VALUES.clone());
    }
}
