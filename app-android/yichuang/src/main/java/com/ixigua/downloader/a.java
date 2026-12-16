package com.ixigua.downloader;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.ixigua.downloader.c;
import com.ixigua.downloader.pojo.Task;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: DownloadManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile a a;
    private Context b;
    private f d;
    private d f;
    private final Map<Task, CopyOnWriteArraySet<Object>> g = new HashMap();
    private volatile c c = new c.a().a();
    private b e = new b();

    private a() {
        f fVar = new f();
        this.d = fVar;
        fVar.a(this.e);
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

    public void a(d dVar) {
        this.f = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public Context getContext() {
        return this.b;
    }
}
