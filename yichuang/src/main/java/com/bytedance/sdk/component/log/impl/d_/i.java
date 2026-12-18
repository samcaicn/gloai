package com.bytedance.sdk.component.log.impl.d_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.UUID;

/* compiled from: TTRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class i implements Comparable<i>, Runnable {
    private int a;
    private String b = UUID.randomUUID().toString() + Constants.KEY_SEPARATOR + String.valueOf(System.nanoTime());
    private String c;

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(i iVar) {
        return a((i) ZeusTransformUtils.preCheckCast(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public i(String str) {
        this.a = 0;
        this.a = 5;
        this.c = str;
    }

    public void a(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public int a(i iVar) {
        if (a() < iVar.a()) {
            return 1;
        }
        return a() >= iVar.a() ? -1 : 0;
    }
}
