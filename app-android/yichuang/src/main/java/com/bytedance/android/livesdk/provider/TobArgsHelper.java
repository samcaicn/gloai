package com.bytedance.android.livesdk.provider;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;

/* compiled from: TobArgsHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u001a\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006J(\u0010\n\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ8\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0002¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/provider/TobArgsHelper;", "", "()V", "covertKeys2Inner", "", "bundle", "Landroid/os/Bundle;", "fromTob2InnerBundle", "from", "to", "fromTob2InnerMap", "", "", "handle", "target", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provider.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TobArgsHelper {
    public static final TobArgsHelper a = new TobArgsHelper();

    private TobArgsHelper() {
    }

    static /* synthetic */ Map a(TobArgsHelper tobArgsHelper, Bundle bundle, Map map, int i, Object obj) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            map2 = (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return tobArgsHelper.b(bundle, map2);
    }

    private final Map<String, String> b(Bundle bundle, Map<String, String> map) {
        String obj;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle == null || bundle.isEmpty()) {
            return map2;
        }
        if (!ZeusTransformUtils.instanceOf(map2, HashMap.class)) {
            map2 = null;
        }
        HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(map2, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        Object obj2 = bundle.get("enter_from_tob");
        if (obj2 != null) {
            if (!ZeusTransformUtils.instanceOf(obj2, Integer.class)) {
                obj2 = null;
            }
            if (obj2 != null && (obj = obj2.toString()) != null) {
                String str = TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) ^ true ? obj : null;
                if (str != null) {
                }
            }
        }
        return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(Bundle bundle, Map<String, String> map) {
        Map a2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle == null || map2 == null) {
            return;
        }
        if (!ZeusTransformUtils.instanceOf(map2, HashMap.class)) {
            map2 = null;
        }
        HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(map2, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hashMap == null || (a2 = a(this, bundle, null, 2, null)) == null) {
            return;
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(a2.size()), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = a2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(entry.getKey(), entry.getValue());
            collection.add(ab.a);
        }
    }

    public final void a(Bundle bundle, Bundle bundle2) {
        Map a2;
        if (bundle == null || bundle2 == null || (a2 = a(this, bundle, null, 2, null)) == null) {
            return;
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(a2.size()), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = a2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            bundle2.putString((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            collection.add(ab.a);
        }
    }

    public final void a(Bundle bundle) {
        Map a2;
        if (bundle == null || (a2 = a(this, bundle, null, 2, null)) == null) {
            return;
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(a2.size()), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = a2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            bundle.putString((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            collection.add(ab.a);
        }
    }
}
