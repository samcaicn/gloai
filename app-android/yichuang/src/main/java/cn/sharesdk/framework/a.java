package cn.sharesdk.framework;

import android.text.TextUtils;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.framework.utils.k;
import com.mob.MobSDK;

/* compiled from: CheckAppKey.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public static volatile boolean a;
    public static String b;

    public static boolean a() {
        String appkey = MobSDK.getAppkey();
        if (a || TextUtils.isEmpty(appkey)) {
            return false;
        }
        if (TextUtils.isEmpty(b)) {
            SSDKLog.b().a("CheckAppKeyAsynchronously verify the appkey", new Object[0]);
            k.a(new k.a() { // from class: cn.sharesdk.framework.a_.1
                @Override // cn.sharesdk.framework.utils.k.a
                public void a() {
                    b.a().b();
                }
            });
            return true;
        }
        SSDKLog.b().a("CheckAppKeyDetermine whether successAppKey is equal to mobsdk.getappkey", new Object[0]);
        return appkey.equals(b);
    }
}
