package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.DnsResult;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns.HttpDns;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.o_;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OkHttp3DnsParserInterceptor implements o {
    private static volatile OkHttp3DnsParserInterceptor mInstance;
    private final String TAG = OkHttp3DnsParserInterceptor.class.getSimpleName();
    private ConcurrentMap<String, CopyOnWriteArrayList<OkHttp3RequestLog>> mOkHttp3RequestLogMap = new ConcurrentHashMap();

    public static OkHttp3DnsParserInterceptor inst() {
        if (mInstance == null) {
            synchronized (OkHttp3DnsParserInterceptor.class) {
                if (mInstance == null) {
                    mInstance = new OkHttp3DnsParserInterceptor();
                }
            }
        }
        return mInstance;
    }

    public void addOkhttp3RequestLog(String str, OkHttp3RequestLog okHttp3RequestLog) {
        if (okHttp3RequestLog == null) {
            return;
        }
        if (this.mOkHttp3RequestLogMap.containsKey(str)) {
            ((CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(this.mOkHttp3RequestLogMap.get(str), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).add(okHttp3RequestLog);
            return;
        }
        CopyOnWriteArrayList<OkHttp3RequestLog> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(okHttp3RequestLog);
        this.mOkHttp3RequestLogMap.put(str, copyOnWriteArrayList);
    }

    public List<InetAddress> lookup(String str) throws UnknownHostException {
        Logger.d(this.TAG, "lookup address list for " + str);
        DnsResult httpDnsResultForHostSyncBlock = HttpDns.getService().getHttpDnsResultForHostSyncBlock(str);
        if (httpDnsResultForHostSyncBlock == null || (httpDnsResultForHostSyncBlock.ipv4List.isEmpty() && httpDnsResultForHostSyncBlock.ipv6List.isEmpty())) {
            return o.a.lookup(str);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = httpDnsResultForHostSyncBlock.ipv6List.iterator();
        while (it.hasNext()) {
            arrayList.add(InetAddress.getByName((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        Iterator<String> it2 = httpDnsResultForHostSyncBlock.ipv4List.iterator();
        while (it2.hasNext()) {
            arrayList.add(InetAddress.getByName((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        if (this.mOkHttp3RequestLogMap.containsKey(str)) {
            Iterator it3 = ((CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(this.mOkHttp3RequestLogMap.get(str), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it3.hasNext()) {
                OkHttp3RequestLog okHttp3RequestLog = (OkHttp3RequestLog) ZeusTransformUtils.preCheckCast(it3.next(), OkHttp3RequestLog.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (okHttp3RequestLog.mAddressList.isEmpty() && okHttp3RequestLog.mDnsSource == DnsResult.Source.UNKNOWN) {
                    okHttp3RequestLog.mDnsSource = httpDnsResultForHostSyncBlock.source;
                    okHttp3RequestLog.mAddressList.addAll(httpDnsResultForHostSyncBlock.ipv6List);
                    okHttp3RequestLog.mAddressList.addAll(httpDnsResultForHostSyncBlock.ipv4List);
                }
            }
        }
        return arrayList;
    }

    public void removeOkhttpRequestLog(String str, OkHttp3RequestLog okHttp3RequestLog) {
        if (TextUtils.isEmpty(str) || !this.mOkHttp3RequestLogMap.containsKey(str)) {
            return;
        }
        ((CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(this.mOkHttp3RequestLogMap.get(str), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).remove(okHttp3RequestLog);
        if (((CopyOnWriteArrayList) ZeusTransformUtils.preCheckCast(this.mOkHttp3RequestLogMap.get(str), CopyOnWriteArrayList.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
            this.mOkHttp3RequestLogMap.remove(str);
        }
    }
}
