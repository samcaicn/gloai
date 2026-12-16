package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns;

import android.os.Bundle;
import android.os.Message;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LocalDnsResolveCall implements Callable<Void> {
    public static final int MSG_LOCALDNS_COMPLETED = 1;
    public static final String MSG_LOCALDNS_COMPLETED_HOST_KEY = "localdns_completed_host";
    private final String TAG = LocalDnsResolveCall.class.getSimpleName();
    private final String mHost;
    private final HostResolveManager mHostResolveManager;
    private final WeakHandler mHttpDnsHanlder;

    public LocalDnsResolveCall(String str, HostResolveManager hostResolveManager, WeakHandler weakHandler) {
        this.mHost = str;
        this.mHostResolveManager = hostResolveManager;
        this.mHttpDnsHanlder = weakHandler;
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        Object obj;
        String hostAddress;
        ArrayList arrayList;
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        try {
            for (InetAddress inetAddress : InetAddress.getAllByName(this.mHost)) {
                if (ZeusTransformUtils.instanceOf(inetAddress, Inet4Address.class)) {
                    hostAddress = inetAddress.getHostAddress();
                    arrayList = arrayList2;
                } else if (ZeusTransformUtils.instanceOf(inetAddress, Inet6Address.class)) {
                    hostAddress = inetAddress.getHostAddress();
                    arrayList = arrayList3;
                } else {
                    Logger.d(this.TAG, "local dns server returned a invalid address: " + inetAddress.getHostAddress());
                }
                arrayList.add(hostAddress);
            }
            Logger.d(this.TAG, "local dns resolved success for host: " + this.mHost);
            if (arrayList2.size() > 0 || arrayList3.size() > 0) {
                this.mHostResolveManager.addLocalDnsCache(this.mHost, new DnsRecord(this.mHost, System.currentTimeMillis(), arrayList2, arrayList3, HttpDns.getService().getLocalDnsCacheTTL().get()));
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        if (!HttpDns.getService().isHttpDnsPrefer().get()) {
            Message obtain = Message.obtain();
            obtain.obj = this;
            obtain.what = 1;
            Bundle bundle = new Bundle();
            bundle.putString(MSG_LOCALDNS_COMPLETED_HOST_KEY, this.mHost);
            obtain.setData(bundle);
            this.mHttpDnsHanlder.sendMessage(obtain);
            Logger.d(this.TAG, "send message to collect result handler for host : " + this.mHost);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("host", this.mHost);
                if (arrayList2.size() == 0 && arrayList3.size() == 0) {
                    jSONObject.put("status", "failed");
                    obj = "";
                } else {
                    jSONObject.put("status", "succeed");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.addAll(arrayList3);
                    arrayList4.addAll(arrayList2);
                    obj = arrayList4;
                }
                jSONObject.put("result", obj);
                jSONObject.put("rtt", currentTimeMillis2);
                Logger.d(this.TAG, jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        this.mHostResolveManager.removeLocalDnsResolvingFuture(this.mHost);
        return null;
    }
}
