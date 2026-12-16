package com.ss.optimizer.live.sdk.dns;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;

/* compiled from: LocalResolveTask.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f extends l {
    /* JADX INFO: Access modifiers changed from: package-private */
    public f(String str) {
        super(str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public k call() throws Exception {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(this.a);
            ArrayList arrayList = new ArrayList();
            if (allByName != null && allByName.length > 0) {
                for (InetAddress inetAddress : allByName) {
                    String hostAddress = inetAddress.getHostAddress();
                    if (a(hostAddress)) {
                        arrayList.add(hostAddress);
                    }
                }
            }
            if (g.a) {
                g.a("LocalResolveTask", "succeed, host= " + this.a + ", ips= " + arrayList);
            }
            return new k(this.a, arrayList, 0L);
        } catch (UnknownHostException e2) {
            e2.printStackTrace();
            if (g.a) {
                g.a("LocalResolveTask", "failed, host= " + this.a);
            }
            return new k(this.a, null, 0L);
        }
    }
}
