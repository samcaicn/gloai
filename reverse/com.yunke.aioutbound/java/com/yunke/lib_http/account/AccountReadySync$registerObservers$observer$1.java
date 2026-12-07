package com.yunke.lib_http.account;
public final class AccountReadySync$registerObservers$observer$1 extends android.database.ContentObserver {

    public AccountReadySync$registerObservers$observer$1(android.os.Handler p1)
    {
        super(p1);
        return;
    }

    public void onChange(boolean p7)
    {
        kotlinx.coroutines.CoroutineScope v0 = com.yunke.lib_http.account.AccountReadySync.access$getScope$p();
        if (v0 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(v0, 0, 0, new com.yunke.lib_http.account.AccountReadySync$registerObservers$observer$1$onChange$1(0), 3, 0);
        }
        return;
    }
}
