package com.bytedance.sdk.open.douyin.impl.openapp.startapp;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.b.a;
import com.bytedance.sdk.open.aweme.c.a;
import com.bytedance.sdk.open.aweme.e.a;
import com.bytedance.sdk.open.aweme.f.d;
import com.bytedance.sdk.open.douyin.c;
import com.bytedance.sdk.open.douyin.model.OpenRecord;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static a a;
    private ConcurrentHashMap<String, b> b = new ConcurrentHashMap<>();
    private HashSet<String> c = new HashSet<>();
    private final AtomicInteger d = new AtomicInteger(200);

    /* renamed from: com.bytedance.sdk.open.douyin.impl.openapp.startapp.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0105a {
        void a(Context context, com.bytedance.sdk.open.aweme.a.b.b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b {
        public InterfaceC0105a a;
    }

    private a() {
    }

    private b a(String str) {
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.b.remove(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar != null) {
            this.c.add(str);
        }
        return bVar;
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    private void a(String str, com.bytedance.sdk.open.aweme.a.b.b bVar) {
        new a.C0098a("dysdk_call_host_resp_error").a("type", str).a("api_name", ZeusTransformUtils.instanceOf(bVar, Authorization.Response.class) ? "auth" : ZeusTransformUtils.instanceOf(bVar, a.b.class) ? "share" : ZeusTransformUtils.instanceOf(bVar, c.b.class) ? "im" : ZeusTransformUtils.instanceOf(bVar, OpenRecord.Response.class) ? "open_record" : ZeusTransformUtils.instanceOf(bVar, a.b.class) ? "common" : "").a("error_code", Integer.valueOf(bVar.errorCode)).a("error_msg", bVar.errorMsg).a().b();
    }

    public void a(Context context, com.bytedance.sdk.open.aweme.a.b.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar == null) {
            return;
        }
        String string = bVar.callbackExtras.getString("dysdk_open_app_id");
        if (TextUtils.isEmpty(string)) {
            d.d("OpenAppManager", "handleResp openAppId is empty");
            a("open_app_id_empty", bVar);
            return;
        }
        b a2 = a(string);
        if (a2 == null) {
            d.d("OpenAppManager", "repeated callback", new Exception("handleResp"));
            a(this.c.contains(string) ? "open_app_has_remove" : "open_app_not_found", bVar);
        } else {
            InterfaceC0105a interfaceC0105a = a2.a;
            if (interfaceC0105a != null) {
                interfaceC0105a.a(context2, bVar);
            }
        }
    }
}
