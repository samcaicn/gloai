package android.app;

import android.app.IActivityThreadSocExt;
import android.content.Context;
import android.os.Looper;
import com.mediatek.anr.AnrAppFactory;
import com.mediatek.anr.AnrAppManager;
import com.mediatek.app.ActivityThreadExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class ActivityThreadSocExtImpl implements IActivityThreadSocExt {
    private static final String TAG = "ActivityThreadSocExtImpl";
    private static AnrAppManager mAnrAppManager = AnrAppFactory.getInstance().makeAnrAppManager();
    ActivityThread mActivityThread;

    public ActivityThreadSocExtImpl(Object activityThread) {
        this.mActivityThread = (ActivityThread) activityThread;
    }

    @Override // android.app.IActivityThreadSocExt
    public void initializeBindApp() {
    }

    @Override // android.app.IActivityThreadSocExt
    public void createBoostFramework(Context appContext) {
    }

    @Override // android.app.IActivityThreadSocExt
    public void perfUXEngineEvents(Context appContext) {
    }

    @Override // android.app.IActivityThreadSocExt
    public void dumpMessage(boolean dumpAll) {
        mAnrAppManager.dumpMessage(dumpAll);
    }

    @Override // android.app.IActivityThreadSocExt
    public void hintBoostFWKActivityResumed(Activity activity) {
        ActivityThreadExt.hintBoostFWKActivityResumed(activity);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class StaticExtImpl implements IActivityThreadSocExt.IStaticExt {
        private StaticExtImpl() {
        }

        public static StaticExtImpl getInstance(Object obj) {
            return LazyHolder.INSTANCE;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        private static class LazyHolder {
            private static final StaticExtImpl INSTANCE = new StaticExtImpl();

            private LazyHolder() {
            }
        }

        @Override // android.app.IActivityThreadSocExt.IStaticExt
        public void setMessageLogger() {
            ActivityThreadSocExtImpl.mAnrAppManager.setMessageLogger(Looper.myLooper());
        }
    }
}
