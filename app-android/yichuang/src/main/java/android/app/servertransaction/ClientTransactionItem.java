package android.app.servertransaction;

import android.app.ClientTransactionHandler;
import android.os.IBinder;
import android.os.Parcelable;
import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class ClientTransactionItem implements BaseClientRequest, Parcelable {
    public int getPostExecutionState() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean shouldHaveDefinedPreExecutionState() {
        return true;
    }

    public IBinder getActivityToken() {
        return null;
    }

    public boolean isActivityLifecycleItem() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dump(String prefix, PrintWriter pw, ClientTransactionHandler transactionHandler) {
        pw.append((CharSequence) prefix).println(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
