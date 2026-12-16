package com.bytedance.android.monitor;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveBackRoomStack;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DisableListDataManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static volatile c a;
    private Map<String, Set<String>> b = new ConcurrentHashMap();

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    private c() {
    }

    public void a(String str, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty(str) || list2 == null || list2.size() == 0) {
            return;
        }
        Set<String> set = (Set) ZeusTransformUtils.preCheckCast(this.b.get(str), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (set == null) {
            set = Collections.synchronizedSet(new HashSet());
            this.b.put(str, set);
        }
        synchronized (this) {
            set.addAll(list2);
        }
    }

    public boolean a(String str, String str2) {
        Set set;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (set = (Set) ZeusTransformUtils.preCheckCast(this.b.get(str), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return false;
        }
        if (set.contains(ILiveBackRoomStack.JUMP_SOURCE_ALL)) {
            return true;
        }
        return set.contains(str2);
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.remove(str);
    }

    public void b() {
        this.b.clear();
    }
}
