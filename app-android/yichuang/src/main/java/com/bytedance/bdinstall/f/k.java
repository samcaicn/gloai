package com.bytedance.bdinstall.f;

import android.content.Context;
import android.os.Environment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ai;
import com.bytedance.common.utility.io.IOUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: DeprecatedFileCleaner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class k implements Runnable {
    private final ai a;

    public k(ai aiVar) {
        this.a = aiVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getExternalCacheDir().getParent() + "/" + (this.a.F() ? Api.KEY_DEVICE_ID : com.bytedance.bdinstall.l.s.a()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (!this.a.F()) {
            try {
                arrayList.add(Environment.getExternalStorageDirectory().getPath() + com.bytedance.bdinstall.l.s.a("L0FuZHJvaWQvZGF0YS9jb20uc25zc2RrLmFwaS9ieXRlZGFuY2U="));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                arrayList.add(Environment.getExternalStorageDirectory().getPath() + "/" + com.bytedance.bdinstall.l.s.a());
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                IOUtils.deletePath(str);
                com.bytedance.bdinstall.q.b("dt " + str);
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        }
    }
}
