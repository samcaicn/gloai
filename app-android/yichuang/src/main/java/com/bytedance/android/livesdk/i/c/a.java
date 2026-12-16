package com.bytedance.android.livesdk.i.c;

import android.os.SystemClock;
import com.bytedance.android.live.browser.n;
import com.bytedance.android.live.core.c.e;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: LiveWebViewMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private long a;
    private final String b;
    private final String c;
    private n d;

    public a(String str, String str2, n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        this.a = 0L;
        this.b = str;
        this.c = str2;
        this.d = nVar2;
    }

    public void a() {
        a(0, 0, "");
    }

    public void b() {
        a(1, 0, "");
    }

    public void a(int i, String str) {
        a(2, i, str);
    }

    public void c() {
        a(3, 0, "");
    }

    private void a(int i, int i2, String str) {
        long j = 0;
        if (i == 0) {
            this.a = SystemClock.uptimeMillis();
        } else {
            long j2 = this.a;
            if (j2 <= 0) {
                return;
            }
            this.a = 0L;
            j = SystemClock.uptimeMillis() - j2;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("webview_scene", this.b);
        hashMap.put(IHostAction.BUNDLE_URL, this.c);
        if (i2 != 0) {
            hashMap.put("error_code", Integer.valueOf(i2));
            hashMap.put("error_msg", str);
        }
        f.a(e.a("ttlive_webview_load_status"), i, j, hashMap);
        if (i == 2) {
            f.a(e.b("ttlive_webview_load_status"), i, hashMap);
        }
        n nVar = this.d;
        if (nVar != null) {
            if (i == 0) {
                nVar.a(hashMap);
                return;
            }
            if (i == 1) {
                nVar.a(j, hashMap);
            } else if (i == 2) {
                nVar.b(j, hashMap);
            } else {
                if (i != 3) {
                    return;
                }
                nVar.c(j, hashMap);
            }
        }
    }
}
