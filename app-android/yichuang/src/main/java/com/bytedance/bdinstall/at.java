package com.bytedance.bdinstall;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusProviderTransform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SubpSyncManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class at {
    private static final Map<String, String> a = new ConcurrentHashMap();
    private static final Map<String, List<a>> b = new ConcurrentHashMap();
    private static final com.bytedance.bdinstall.l_.r<at> c = new com.bytedance.bdinstall.l_.r<at>() { // from class: com.bytedance.bdinstall.at.1
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public at create(Object... objArr) {
            return new at((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };
    private final Context d;
    private AtomicBoolean e;

    /* compiled from: SubpSyncManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(String str, String str2);
    }

    private at(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = new AtomicBoolean(false);
        this.d = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static at a(Context context) {
        return (at) ZeusTransformUtils.preCheckCast(c.get((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), at.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final String str, String str2, String str3) {
        try {
            this.d.getSharedPreferences("ug_install_op_pref", 0).edit().putString(str2 + "_" + str, str3).apply();
            Uri a2 = BDInstallProvider.a(this.d, "install_info_change");
            if (a2 == null) {
                return;
            }
            final Uri build = a2.buildUpon().appendQueryParameter(Api.KEY_ENCRYPT_RESP_KEY, str2).appendQueryParameter(Api.KEY_AID, str).appendQueryParameter("value", str3).build();
            final int[] iArr = new int[1];
            new Runnable() { // from class: com.bytedance.bdinstall.at.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ZeusProviderTransform.notifyChange(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(at.this.d, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getContentResolver(), build, (ContentObserver) null, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    } catch (Exception unused) {
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + 1;
                        if (iArr2[0] <= 4) {
                            q.a(this + "retry " + iArr[0] + " times after 1 second");
                            t.b(str).postDelayed(this, 1000L);
                        }
                    }
                }
            }.run();
        } catch (Exception e) {
            e.printStackTrace();
            q.b("sendSubpEvent error", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        synchronized (this) {
            a(str2, aVar2);
            Map<String, String> map = a;
            if (map.containsKey(str2)) {
                b((String) ZeusTransformUtils.preCheckCast(map.get(str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, aVar2);
                return;
            }
            String string = this.d.getSharedPreferences("ug_install_op_pref", 0).getString(str2 + "_" + str, null);
            if (!TextUtils.isEmpty(string)) {
                b(string, str, aVar2);
            }
        }
    }

    private void a(String str, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<a>> map = b;
        List<a> list = (List) ZeusTransformUtils.preCheckCast(map.get(str), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list == null) {
            list = new ArrayList<>();
            map.put(str, list);
        }
        list.add(aVar2);
    }

    private void b(String str, String str2, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 != null) {
            aVar2.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Uri uri) {
        synchronized (this) {
            String queryParameter = uri.getQueryParameter(Api.KEY_ENCRYPT_RESP_KEY);
            String queryParameter2 = uri.getQueryParameter("value");
            String queryParameter3 = uri.getQueryParameter(Api.KEY_AID);
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            a.put(queryParameter, queryParameter2);
            q.a("install_info 发送到子进程 onUpdate " + queryParameter2 + " aid ：" + queryParameter3);
            List list = (List) ZeusTransformUtils.preCheckCast(b.get(queryParameter), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (aVar != null) {
                        aVar.a(queryParameter2, queryParameter3);
                    }
                }
            }
        }
    }

    private void a() {
        Uri a2;
        if (this.e.compareAndSet(false, true) && (a2 = BDInstallProvider.a(this.d, "install_info_change")) != null) {
            ZeusProviderTransform.registerContentObserver(this.d.getContentResolver(), a2, true, new ContentObserver(t.a()) { // from class: com.bytedance.bdinstall.at.3
                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri) {
                    super.onChange(z);
                    at.this.a(uri);
                }
            }, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
