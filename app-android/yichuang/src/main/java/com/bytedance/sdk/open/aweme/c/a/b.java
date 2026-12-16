package com.bytedance.sdk.open.aweme.c.a;

import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.c.a;
import com.bytedance.sdk.open.aweme.c.a.d;
import com.bytedance.sdk.open.aweme.e.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static final C0099b[] a = {new C0099b("total_duration", "sdk_develop_call_api", "sdk_ability_complete"), new C0099b("sdk_duration", "sdk_develop_call_api", "sdk_call_host_app"), new C0099b("call_douyin_duration", "sdk_call_host_app", "douyin_ability_launch"), new C0099b("ability_duration", "douyin_ability_launch", "douyin_ability_end"), new C0099b("call_other_duration", "douyin_call_other", "douyin_call_other_back"), new C0099b("call_sdk_duration", "douyin_call_sdk", "sdk_ability_complete"), new C0099b("ability_open_duration", "douyin_ability_launch", "douyin_call_other")};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements Comparator<c> {
        a() {
        }

        public int a(c cVar, c cVar2) {
            return (int) (cVar.a() - cVar2.a());
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(c cVar, c cVar2) {
            return a((c) ZeusTransformUtils.preCheckCast(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (c) ZeusTransformUtils.preCheckCast(cVar2, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bytedance.sdk.open.aweme.c.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0099b {
        private final String a;
        private final String b;
        private final String c;

        public C0099b(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }
    }

    public static void a(com.bytedance.sdk.open.aweme.a.b.a aVar) {
        com.bytedance.sdk.open.aweme.c.a.a aVar2;
        if (aVar == null || (aVar2 = aVar.openExtraData) == null) {
            return;
        }
        aVar2.b("douyin_ability_end");
    }

    public static void a(com.bytedance.sdk.open.aweme.a.b.a aVar, long j) {
        com.bytedance.sdk.open.aweme.c.a.a aVar2;
        if (aVar == null || (aVar2 = aVar.openExtraData) == null) {
            return;
        }
        aVar2.a(new c("douyin_ability_launch", j));
    }

    public static void a(com.bytedance.sdk.open.aweme.a.b.b bVar) {
        com.bytedance.sdk.open.aweme.c.a.a aVar;
        if (bVar == null || (aVar = bVar.openExtraData) == null) {
            return;
        }
        if (aVar.a) {
            com.bytedance.sdk.open.aweme.f.d.a("OpenExtraUtils", "openExtraData is processed");
            return;
        }
        aVar.a = true;
        int i = bVar.errorCode;
        String str = bVar.errorMsg;
        if (ZeusTransformUtils.instanceOf(bVar, a.b.class)) {
            i = ((a.b) ZeusTransformUtils.preCheckCast(bVar, a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b;
        }
        aVar.a("error_code", i);
        aVar.a("error_msg", str);
        aVar.b("sdk_ability_complete");
    }

    public static void a(com.bytedance.sdk.open.aweme.c.a.a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.b("sdk_call_host_app");
    }

    private static void a(com.bytedance.sdk.open.aweme.c.a.a aVar, a.C0098a c0098a) {
        ArrayList<d.a> arrayList;
        JSONObject a2 = aVar.a();
        if (a2 != null) {
            c0098a.a(a2);
        }
        ArrayList<c> b = aVar.b();
        HashMap hashMap = new HashMap();
        if (b != null) {
            ArrayList arrayList2 = new ArrayList(b);
            Collections.sort(arrayList2, new a());
            com.bytedance.sdk.open.aweme.f.d.b("OpenExtraUtils", "timePoints=" + com.bytedance.sdk.open.aweme.f.b.a(arrayList2));
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                sb.append(cVar.b());
                sb.append(",");
                sb2.append(cVar.a());
                sb2.append(",");
                if (!hashMap.containsKey(cVar.b())) {
                    hashMap.put(cVar.b(), cVar);
                }
            }
            if (sb.length() > 0) {
                sb.delete(sb.length() - 1, sb.length());
                sb2.delete(sb2.length() - 1, sb2.length());
            }
            c0098a.a("stages", sb.toString());
            c0098a.a("stages_timestamp", sb2.toString());
            d dVar = (d) ZeusTransformUtils.preCheckCast(com.bytedance.sdk.open.aweme.c.c.b.a().a("open_timeline_config", d.class, new d()), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar != null && (arrayList = dVar.a) != null) {
                Iterator<d.a> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    d.a aVar2 = (d.a) ZeusTransformUtils.preCheckCast(it2.next(), d.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    c cVar2 = (c) ZeusTransformUtils.preCheckCast(hashMap.get(aVar2.b), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    c cVar3 = (c) ZeusTransformUtils.preCheckCast(hashMap.get(aVar2.c), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (cVar2 != null && cVar3 != null) {
                        c0098a.a(aVar2.a, Long.valueOf(cVar3.a() - cVar2.a()));
                    }
                }
            }
            for (C0099b c0099b : a) {
                c cVar4 = (c) ZeusTransformUtils.preCheckCast(hashMap.get(c0099b.b()), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                c cVar5 = (c) ZeusTransformUtils.preCheckCast(hashMap.get(c0099b.c()), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar4 != null && cVar5 != null) {
                    c0098a.a(c0099b.a(), Long.valueOf(cVar5.a() - cVar4.a()));
                }
            }
        }
    }

    public static void a(com.bytedance.sdk.open.aweme.c.a.a aVar, c cVar) {
        if (aVar == null || cVar == null) {
            return;
        }
        try {
            a.C0098a c0098a = new a.C0098a("dysdk_call_timeline");
            a(aVar, c0098a);
            c0098a.a("current_stage", cVar.b());
            c0098a.a().b();
        } catch (Exception e) {
            com.bytedance.sdk.open.aweme.f.d.d("OpenExtraUtils", "mobEvent error", e);
        }
    }

    public static void a(com.bytedance.sdk.open.aweme.c.a.a aVar, String str) {
        if (aVar == null) {
            return;
        }
        aVar.a("action_id", UUID.randomUUID().toString());
        aVar.a("api_name", str);
        aVar.a("open_from", HotsoonAd.AdType.TYPE_SDK);
        aVar.b("sdk_develop_call_api");
    }
}
