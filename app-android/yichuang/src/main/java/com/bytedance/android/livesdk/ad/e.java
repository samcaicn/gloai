package com.bytedance.android.livesdk.ad;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PermissionsInterceptorManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e {
    Map<String, List<com.bytedance.android.livesdk.ad.b.d>> a = new HashMap();

    public static final e a() {
        return a.a;
    }

    /* compiled from: PermissionsInterceptorManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private static final e a = new e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String[] strArr) {
        for (String str : strArr) {
            Iterator<com.bytedance.android.livesdk.ad.b.d> it = a(str).iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.ad.b.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.ad.b.d.class, "com.byted.broadcast.lite")).a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String[] strArr, String[] strArr2) {
        for (String str : strArr2) {
            Iterator<com.bytedance.android.livesdk.ad.b.d> it = a(str).iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.ad.b.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.ad.b.d.class, "com.byted.broadcast.lite")).b(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String[] strArr, String[] strArr2) {
        for (String str : strArr2) {
            Iterator<com.bytedance.android.livesdk.ad.b.d> it = a(str).iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.ad.b.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.ad.b.d.class, "com.byted.broadcast.lite")).c(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(String[] strArr, String[] strArr2) {
        for (String str : strArr2) {
            Iterator<com.bytedance.android.livesdk.ad.b.d> it = a(str).iterator();
            while (it.hasNext()) {
                ((com.bytedance.android.livesdk.ad.b.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.ad.b.d.class, "com.byted.broadcast.lite")).d(str);
            }
        }
    }

    public List<com.bytedance.android.livesdk.ad.b.d> a(String str) {
        List<com.bytedance.android.livesdk.ad.b.d> list = (List) ZeusTransformUtils.preCheckCast(this.a.get(str), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.a.put(str, arrayList);
        return arrayList;
    }
}
