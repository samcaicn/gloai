package com.lynx.tasm;

import android.os.SystemClock;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: ClassWarmer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static volatile boolean a = false;

    public static void a(List<com.lynx.tasm.behavior.a> list) {
        com.lynx.tasm.core.a.a().execute(new Runnable((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.tasm.b_.1
            final /* synthetic */ List a;

            {
                this.a = (List) ZeusTransformUtils.wrapperContextForParams(r3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // java.lang.Runnable
            public void run() {
                long uptimeMillis = SystemClock.uptimeMillis();
                try {
                    Iterator it = this.a.iterator();
                    while (it.hasNext()) {
                        a createClassWarmer = ((com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(it.next(), com.lynx.tasm.behavior.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).createClassWarmer();
                        if (createClassWarmer != null) {
                            createClassWarmer.a();
                        }
                    }
                    Log.i("warmClassForBehaviors", "Task0 class warm-up cost:" + (SystemClock.uptimeMillis() - uptimeMillis));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }
}
