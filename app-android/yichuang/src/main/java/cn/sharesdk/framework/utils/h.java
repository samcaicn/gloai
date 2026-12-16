package cn.sharesdk.framework.utils;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.mob.tools.utils.DH;

/* compiled from: ShareSDKDH.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h {
    public static String a() {
        try {
            String oSLanguage = DH.SyncMtd.getOSLanguage();
            if (!TextUtils.isEmpty(oSLanguage)) {
                return oSLanguage;
            }
            SSDKLog.b().a("osl null", new Object[0]);
            return BuildConfig.FLAVOR;
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            return BuildConfig.FLAVOR;
        }
    }

    public static String b() {
        try {
            String oSCountry = DH.SyncMtd.getOSCountry();
            if (!TextUtils.isEmpty(oSCountry)) {
                return oSCountry;
            }
            SSDKLog.b().a("osc null", new Object[0]);
            return BuildConfig.FLAVOR;
        } catch (Throwable th) {
            SSDKLog.b().a(th);
            return BuildConfig.FLAVOR;
        }
    }
}
