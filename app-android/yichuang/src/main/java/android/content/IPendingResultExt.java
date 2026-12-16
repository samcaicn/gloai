package android.content;

import android.os.Bundle;
import android.os.IBinder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPendingResultExt {
    default void setHascode(int hasCode) {
    }

    default void setOrder(boolean OrderedHint) {
    }

    default boolean getOrder() {
        return false;
    }

    default void setBroadcastState(int flag, int state) {
    }

    default void finishNotOrderReceiver(IBinder who, int resultCode, String resultData, Bundle resultExtras, boolean resultAbort) {
    }
}
