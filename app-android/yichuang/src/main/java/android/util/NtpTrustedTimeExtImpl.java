package android.util;

import android.content.Context;
import android.net.OplusHttpClient;
import android.os.OplusPropertyList;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.NtpTrustedTime;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NtpTrustedTimeExtImpl implements INtpTrustedTimeExt {
    private static final boolean LOGD = true;
    private static final String TAG = "NtpTrustedTimeExtImpl";
    private Context mContext;
    private NtpTrustedTime mNtpTrustedTime;
    private boolean mRefreshNeedReturn = false;
    protected String[] mOplusNTPserverArray = {"", "", ""};

    public NtpTrustedTimeExtImpl(Object base) {
        this.mNtpTrustedTime = (NtpTrustedTime) base;
    }

    public void init(Context context) {
        this.mContext = context;
        Slog.d(TAG, "init");
    }

    private boolean isAutomaticTimeRequested() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), "auto_time", 0) != 0;
    }

    private boolean foceRefreshForCnRegion(int localTimeout) {
        String region = SystemProperties.get(OplusPropertyList.PROPERTY_REGION, OplusPropertyList.OPLUS_VERSION);
        if (OplusPropertyList.OPLUS_VERSION.equals(region) || "OC".equals(region)) {
            Log.e(TAG, "foceRefreshForCnRegion, get feature: FEATURE_AUTOTIMEUPDATE_FORCE");
            OplusHttpClient oplusHttpClient = new OplusHttpClient();
            if (oplusHttpClient.requestTime(this.mContext, 0, localTimeout)) {
                Log.d(TAG, "Use oplus http server algin time success!");
                updateCacheStatus(oplusHttpClient.getHttpTime(), oplusHttpClient.getHttpTimeReference(), oplusHttpClient.getRoundTripTime() / 2, oplusHttpClient.getServerSocketAddress());
                return true;
            }
            InetAddress.clearDnsCache();
            if (oplusHttpClient.requestTime(this.mContext, 1, localTimeout)) {
                Log.d(TAG, "Use oplus http server1 algin time success!");
                updateCacheStatus(oplusHttpClient.getHttpTime(), oplusHttpClient.getHttpTimeReference(), oplusHttpClient.getRoundTripTime() / 2, oplusHttpClient.getServerSocketAddress());
                return true;
            }
        }
        return false;
    }

    public boolean refreshOplusNtpTrustedTime(int localTimeout) {
        if (!isAutomaticTimeRequested()) {
            Log.d(TAG, "Settings.Global.AUTO_TIME = 0");
            this.mRefreshNeedReturn = true;
            return false;
        }
        if (foceRefreshForCnRegion(localTimeout)) {
            this.mRefreshNeedReturn = true;
            return true;
        }
        this.mRefreshNeedReturn = false;
        return false;
    }

    public boolean isRefreshNtpNeedReturn() {
        return this.mRefreshNeedReturn;
    }

    private void updateCacheStatus(long cacheNtpTime, long cacheNtpElapRealTim, long cacheNtpCertainty, InetSocketAddress ntpServerSocketAddress) {
        if (ntpServerSocketAddress != null) {
            this.mNtpTrustedTime.getWrapper().setTimeResult(new NtpTrustedTime.TimeResult(cacheNtpTime, cacheNtpElapRealTim, saturatedCast(cacheNtpCertainty), ntpServerSocketAddress));
        } else {
            Log.w(TAG, "ntpServerSocketAddress is null.");
        }
    }

    private String updateBackupStatus() {
        return null;
    }

    private static int saturatedCast(long longValue) {
        if (longValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (longValue < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) longValue;
    }
}
