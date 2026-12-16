package android.app;

import android.provider.oplus.Telephony;
import oplus.app.OplusCommonManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBaseNotificationManager extends OplusCommonManager {
    private static final String TAG = "OplusBaseNotificationManager";

    public OplusBaseNotificationManager() {
        super(Telephony.ThreadsColumns.NOTIFICATION);
    }
}
