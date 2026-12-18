package com.lynx.tasm.c_;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: FontFace.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private String a;
    private List<Pair<EnumC0164a, String>> b = new ArrayList();
    private d c;

    /* compiled from: FontFace.java */
    /* renamed from: com.lynx.tasm.c_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0164a {
        URL,
        LOCAL;

        public static EnumC0164a valueOf(String str) {
            return (EnumC0164a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0164a.class, str), EnumC0164a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(d dVar) {
        this.c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Pair<EnumC0164a, String>> b() {
        return this.b;
    }

    public void a(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.b.add(new Pair<>(EnumC0164a.URL, str));
    }

    public void c(String str) {
        this.b.add(new Pair<>(EnumC0164a.LOCAL, str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(a aVar) {
        if (this == aVar) {
            return true;
        }
        Iterator<Pair<EnumC0164a, String>> it = this.b.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator<Pair<EnumC0164a, String>> it2 = aVar.b.iterator();
            while (it2.hasNext()) {
                if (pair.equals((Pair) ZeusTransformUtils.preCheckCast(it2.next(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return true;
                }
            }
        }
        return false;
    }
}
