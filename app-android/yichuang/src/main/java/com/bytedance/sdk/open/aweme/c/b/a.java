package com.bytedance.sdk.open.aweme.c.b;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.c.a;
import com.bytedance.sdk.open.aweme.c.b.a.c;
import com.bytedance.sdk.open.aweme.c.b.a.d;
import com.bytedance.sdk.open.aweme.c.b.a.e;
import com.bytedance.sdk.open.aweme.core.net.OpenHostRequest;
import com.bytedance.sdk.open.aweme.core.net.OpenHostResponse;
import com.bytedance.sdk.open.aweme.core.net.OpenNetHeaders;
import com.bytedance.sdk.open.aweme.f.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile a a;
    private static volatile CopyOnWriteArrayList<com.bytedance.sdk.open.aweme.c.b.a.b> b = new CopyOnWriteArrayList<>();
    private static volatile Map<String, com.bytedance.sdk.open.aweme.c.b.a.b> c = new ConcurrentHashMap();
    private Context d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.sdk.open.aweme.c.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class RunnableC0100a implements Runnable {
        final /* synthetic */ OpenHostResponse a;
        final /* synthetic */ OpenHostRequest b;
        final /* synthetic */ long c;
        final /* synthetic */ long d;

        RunnableC0100a(OpenHostResponse openHostResponse, OpenHostRequest openHostRequest, long j, long j2) {
            this.a = openHostResponse;
            this.b = openHostRequest;
            this.c = j;
            this.d = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            OpenNetHeaders openNetHeaders = this.a.headers;
            String logId = openNetHeaders != null ? openNetHeaders.getLogId() : null;
            if (this.b.getPath() == null || !this.b.getPath().startsWith("/api/douyin/v1/client_event/upload_event/")) {
                new a.C0098a("dysdk_network_monitor").a("url", this.b.getUrl()).a("host", this.b.getHost()).a("method", this.b.getMethod()).a("path", this.b.getPath()).a("is_success", Integer.valueOf(this.a.isSuccessful() ? 1 : 0)).a("x_tt_logid", logId).a("total_duration", Long.valueOf(this.c - this.d)).a().b();
            }
        }
    }

    private a(Context context) {
        this.d = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a(context2);
                }
            }
        }
        return a;
    }

    private void a(OpenHostRequest openHostRequest, OpenHostResponse openHostResponse, long j) {
        i.a(new RunnableC0100a(openHostResponse, openHostRequest, System.currentTimeMillis(), j));
    }

    private OpenHostResponse b(OpenHostRequest openHostRequest) {
        OpenHostResponse openHostResponse;
        OpenHostResponse openHostResponse2;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            LinkedList linkedList = new LinkedList();
            if (b != null) {
                linkedList.addAll(b);
            }
            linkedList.add(new d());
            linkedList.add(new c());
            openHostResponse2 = new e(linkedList, 0, openHostRequest).a(openHostRequest);
        } catch (Exception e) {
            if (ZeusTransformUtils.instanceOf(e, com.bytedance.sdk.open.aweme.c.b.a.a.class)) {
                com.bytedance.sdk.open.aweme.c.b.a.a aVar = (com.bytedance.sdk.open.aweme.c.b.a.a) ZeusTransformUtils.preCheckCast(e, com.bytedance.sdk.open.aweme.c.b.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                openHostResponse = new OpenHostResponse(aVar.a(), aVar.b(), openHostRequest.getUrl(), OpenNetHeaders.empty, null, e);
            } else {
                openHostResponse = new OpenHostResponse(-1, e.getMessage(), openHostRequest.getUrl(), OpenNetHeaders.empty, null, e);
            }
            com.bytedance.sdk.open.aweme.f.d.d("", e);
            openHostResponse2 = openHostResponse;
        }
        a(openHostRequest, openHostResponse2, currentTimeMillis);
        return openHostResponse2;
    }

    public OpenHostResponse a(OpenHostRequest openHostRequest) {
        return b(openHostRequest);
    }
}
