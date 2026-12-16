package com.ss.android.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URI;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HostSelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private List<com.ss.android.b.b.b> a;
    private com.ss.android.b.a.a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        URI create = URI.create(str);
        com.ss.android.b.b.b bVar = new com.ss.android.b.b.b(create.getHost(), create.getScheme());
        for (int i = 0; i < this.a.size(); i++) {
            if (bVar.a((com.ss.android.b.b.b) ZeusTransformUtils.preCheckCast(this.a.get(i), com.ss.android.b.b.b.class, "com.byted.broadcast.lite"))) {
                this.b.a((com.ss.android.b.b.a) ZeusTransformUtils.preCheckCast(this.a.get(i), com.ss.android.b.b.a.class, "com.byted.broadcast.lite"));
                return;
            }
        }
    }
}
