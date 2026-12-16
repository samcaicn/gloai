package android.view;

import android.os.Bundle;
import android.util.Log;
import com.oplus.osense.IOplusUserAwareManagerExt;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputFilterExtImpl implements IInputFilterExt {
    private static final int KT_EVENT_ID_ACCESSIBILITY_UX = 1010;
    private static final String TAG = "InputFilterExtImpl";
    private IOplusUserAwareManagerExt mUserAwareManagerExt = (IOplusUserAwareManagerExt) ExtLoader.type(IOplusUserAwareManagerExt.class).create();

    public InputFilterExtImpl(Object base) {
        Log.d(TAG, "InputFilterExtImpl is inited");
    }

    public void hooksetUxThreadValue(int pid, int tid, String value) {
        if (value.equals("1")) {
            this.mUserAwareManagerExt.requestSysResource(1010, -1, (Bundle) null);
        } else {
            this.mUserAwareManagerExt.releaseSysResource(1010);
        }
    }

    public void reportKeyThread(int processId, int threadId, String threadName) {
        Log.d(TAG, "[reportKeyThread] threadName = " + threadName + " processId = " + processId + " threadId = " + threadId);
        this.mUserAwareManagerExt.reportKeyThread(threadName, threadId, processId, 1010, (Bundle) null);
    }
}
