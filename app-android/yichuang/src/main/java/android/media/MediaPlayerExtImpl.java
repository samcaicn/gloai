package android.media;

import android.app.ActivityThread;
import android.os.SystemClock;
import android.util.Log;
import com.oplus.atlas.OplusAtlasManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaPlayerExtImpl implements IMediaPlayerExt {
    private static final long ERROR_INTERVAL_TIMES_MS = 1000;
    private static final int ERROR_MAX_COUNT = 15;
    private static final String TAG = "MediaPlayerExtImpl";
    private boolean mIsInList;
    private int mErrorCount = 0;
    private long mLastOnErrorTime = -1;

    public MediaPlayerExtImpl(Object base) {
        this.mIsInList = false;
        String packageName = ActivityThread.currentOpPackageName();
        if (packageName != null && packageName.length() > 0) {
            String value = OplusAtlasManager.getInstance().getAttributeByAppName("intercept-player-completion", packageName);
            if (value != null) {
                this.mIsInList = true;
            }
        }
    }

    public boolean isInterceptOnCompletion() {
        if (!this.mIsInList) {
            return false;
        }
        this.mErrorCount++;
        if (this.mLastOnErrorTime == -1) {
            this.mLastOnErrorTime = SystemClock.elapsedRealtime();
            return false;
        }
        if (this.mErrorCount >= 15) {
            long uptime = SystemClock.elapsedRealtime();
            if (uptime - this.mLastOnErrorTime <= 1000) {
                this.mErrorCount = 15;
                Log.w(TAG, "ErrorCount is " + this.mErrorCount + ", skip onCompletionListener.onCompletion()");
                return true;
            }
            this.mErrorCount = 0;
            this.mLastOnErrorTime = uptime;
        }
        return false;
    }
}
