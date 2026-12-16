package android.app.servertransaction;

import android.app.ClientTransactionHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface BaseClientRequest extends ObjectPoolItem {
    void execute(ClientTransactionHandler clientTransactionHandler, PendingTransactionActions pendingTransactionActions);

    default void preExecute(ClientTransactionHandler client) {
    }

    default void postExecute(ClientTransactionHandler client, PendingTransactionActions pendingActions) {
    }
}
