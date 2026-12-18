package com.mob.tools;

import com.mob.commons.z;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.i;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MDP implements PublicMemberKeeper {
    private static Object a = new Object();

    public static Object get(String str, ArrayList<Object> arrayList) {
        return get(str, arrayList, false, 0);
    }

    private static Object a(String str, BlockingQueue blockingQueue) {
        int i;
        if ("gia".equals(str) || "gal".equals(str) || "gsl".equals(str) || "giafce".equals(str)) {
            i = 30000;
        } else {
            i = "glctn".equals(str) ? 60000 : 3000;
        }
        return blockingQueue.poll(i, TimeUnit.MILLISECONDS);
    }

    public static Object get(String str, ArrayList<Object> arrayList, int i) {
        return get(str, arrayList, false, i);
    }

    public static Object get(String str, ArrayList<Object> arrayList, boolean z) {
        return get(str, arrayList, z, 0);
    }

    public static Object get(final String str, final ArrayList<Object> arrayList, boolean z, int i) {
        Object poll;
        if (z) {
            return com.mob.tools.c_.a.a(str, arrayList);
        }
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        z.e.execute(new i() { // from class: com.mob.tools.MDP.1
            @Override // com.mob.tools.utils.i
            public void a() {
                Object a2 = com.mob.tools.c_.a.a(str, arrayList);
                if (a2 == null) {
                    a2 = MDP.a;
                }
                linkedBlockingQueue.offer(a2);
            }
        });
        try {
            if (i <= 0) {
                poll = a(str, linkedBlockingQueue);
            } else {
                poll = linkedBlockingQueue.poll(i, TimeUnit.MILLISECONDS);
            }
            if (poll == a) {
                return null;
            }
            return poll;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }
}
