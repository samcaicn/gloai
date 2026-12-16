package android.app.servertransaction;

import android.app.ActivityManagerInternal;
import android.app.BackgroundStartPrivileges;
import android.app.ClientTransactionHandler;
import android.app.IApplicationThread;
import android.content.IIntentReceiver;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Slog;
import com.android.server.LocalServices;
import com.oplus.content.OplusIntent;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ThemeConfigurationChangeItem extends ClientTransactionItem {
    public static final Parcelable.Creator<ThemeConfigurationChangeItem> CREATOR = new Parcelable.Creator<ThemeConfigurationChangeItem>() { // from class: android.app.servertransaction.ThemeConfigurationChangeItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThemeConfigurationChangeItem createFromParcel(Parcel in) {
            return new ThemeConfigurationChangeItem(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThemeConfigurationChangeItem[] newArray(int size) {
            return new ThemeConfigurationChangeItem[size];
        }
    };
    private static final int INITIAL_HASH = 17;
    private static final int PRIME = 31;
    private static final String TAG = "ThemeConfigurationChangeItem";
    private Bundle mBundle;
    private int mUserId;

    private ThemeConfigurationChangeItem() {
    }

    private ThemeConfigurationChangeItem(Parcel in) {
        this.mBundle = (Bundle) in.readTypedObject(Bundle.CREATOR);
        this.mUserId = in.readInt();
    }

    public static ThemeConfigurationChangeItem obtain(Bundle bundle, int userId) {
        ThemeConfigurationChangeItem instance = ObjectPool.obtain(ThemeConfigurationChangeItem.class);
        if (instance == null) {
            instance = new ThemeConfigurationChangeItem();
        }
        instance.mBundle = bundle;
        instance.mUserId = userId;
        return instance;
    }

    public void execute(ClientTransactionHandler client, PendingTransactionActions pendingActions) {
        ActivityManagerInternal activityManagerInternal = (ActivityManagerInternal) LocalServices.getService(ActivityManagerInternal.class);
        Intent intent = new Intent(OplusIntent.ACTION_SKIN_CHANGED);
        if (this.mBundle != null) {
            Slog.d(TAG, "execute bundle: " + this.mBundle.toString());
            intent.putExtras(this.mBundle);
        }
        if (activityManagerInternal != null) {
            Slog.d(TAG, "execute broadcastIntentInPackage userId: " + this.mUserId);
            activityManagerInternal.broadcastIntentInPackage((String) null, (String) null, 1000, Binder.getCallingUid(), Binder.getCallingPid(), intent, (String) null, (IApplicationThread) null, (IIntentReceiver) null, 0, (String) null, (Bundle) null, (String) null, (Bundle) null, false, false, this.mUserId, BackgroundStartPrivileges.NONE, (int[]) null);
        }
    }

    public void recycle() {
        this.mBundle = null;
        ObjectPool.recycle(this);
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedObject(this.mBundle, flags);
        dest.writeInt(this.mUserId);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ThemeConfigurationChangeItem other = (ThemeConfigurationChangeItem) o;
        if (Objects.equals(this.mBundle, other.mBundle) && this.mUserId == other.mUserId) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int result = (17 * 31) + Objects.hashCode(this.mBundle);
        return (result * 31) + this.mUserId;
    }

    public String toString() {
        return "ThemeConfigurationChangeItem{bundle=" + this.mBundle + ", userId=" + this.mUserId + "}";
    }
}
