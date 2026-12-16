package cn.sharesdk.framework;

import android.text.TextUtils;
import cn.sharesdk.framework.utils.SSDKLog;
import com.faceunity.fulivedemo.utils.encoder.MediaEncoder;
import com.mob.MobSDK;
import com.mob.tools.network.KVPair;
import com.mob.tools.network.NetworkHelper;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Hashon;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: CheckAppKeyRequestUrl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    private static volatile b a;
    private NetworkHelper b = new NetworkHelper();

    /* renamed from: c, reason: collision with root package name */
    private String f124c = MobSDK.checkRequestUrl("api-share.mob.com");

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return this.f124c + "/conf5";
    }

    public static b a() {
        synchronized (b.class) {
            if (a == null) {
                synchronized (b.class) {
                    if (a == null) {
                        a = new b();
                    }
                }
            }
        }
        return a;
    }

    public void b() {
        try {
            DH.requester(MobSDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.sharesdk.framework.b.1
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        String appkey = MobSDK.getAppkey();
                        if (TextUtils.isEmpty(appkey)) {
                            return;
                        }
                        arrayList.add(new KVPair("appkey", appkey));
                        arrayList.add(new KVPair("device", dHResponse.getDeviceKey()));
                        arrayList.add(new KVPair("plat", String.valueOf(DH.SyncMtd.getPlatformCode())));
                        arrayList.add(new KVPair("apppkg", DH.SyncMtd.getPackageName()));
                        arrayList.add(new KVPair("appver", String.valueOf(DH.SyncMtd.getAppVersion())));
                        arrayList.add(new KVPair("sdkver", String.valueOf(ShareSDK.SDK_VERSION_CODE)));
                        arrayList.add(new KVPair("networktype", dHResponse.getDetailNetworkTypeForStatic()));
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new KVPair("User-Identity", cn.sharesdk.framework.network.a.a()));
                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                        networkTimeOut.readTimout = MediaEncoder.TIMEOUT_USEC;
                        networkTimeOut.connectionTimeout = MediaEncoder.TIMEOUT_USEC;
                        HashMap fromJson = new Hashon().fromJson(b.this.b.httpPost(b.this.c(), arrayList, (KVPair) null, arrayList2, networkTimeOut));
                        if (fromJson.containsKey("error")) {
                            if (String.valueOf(fromJson.get("error")).contains("'appkey' is illegal")) {
                                a.a = true;
                            }
                        } else {
                            a.b = appkey;
                        }
                    } catch (Throwable th) {
                        SSDKLog.b().a("updateServerConfig " + th, new Object[0]);
                    }
                }
            });
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
    }
}
