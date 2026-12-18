package com.lynx.tasm.c_;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.text.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FontFaceGroup.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private List<Pair<z.b, Integer>> a = new ArrayList();
    private Set<a> b = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Pair<z.b, Integer> pair) {
        if (pair == null) {
            return;
        }
        this.a.add(pair);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<a> a() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Pair<z.b, Integer>> b() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a aVar) {
        this.b.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(a aVar) {
        if (this.b.contains(aVar)) {
            return true;
        }
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            if (((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aVar)) {
                return true;
            }
        }
        return false;
    }
}
