package ms.bd.c;

import com.bytedance.frameworks.baselib.network.http.NetworkParams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b3 extends z2 {
    private long a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements NetworkParams.AddSecurityFactorProcessCallback {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x01b1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.util.Map<java.lang.String, java.lang.String> onCallToAddSecurityFactor(java.lang.String r20, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r21) {
            /*
                Method dump skipped, instructions count: 512
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ms.bd.c.b3.a.onCallToAddSecurityFactor(java.lang.String, java.util.Map):java.util.Map");
        }
    }

    @Override // ms.bd.c.z2
    public Object a(long j) {
        this.a = j;
        a aVar = new a();
        synchronized (this) {
            NetworkParams.setAddSecurityFactorProcessCallback(aVar);
        }
        return Boolean.TRUE;
    }

    public void finalize() throws Throwable {
        long j = this.a;
        int i = b.a;
        l.a(50331650, 0, j, null, null);
        l.a(100663298, 0, this.a, null, null);
        this.a = -1L;
        super.finalize();
    }
}
