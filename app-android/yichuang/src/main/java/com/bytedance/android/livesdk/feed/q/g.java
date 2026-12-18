package com.bytedance.android.livesdk.feed.q;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.feed.m;
import com.bytedance.common.utility.StringUtils;

/* compiled from: TabFeedViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends e {
    protected com.bytedance.android.livesdk.feed.repository.a n;
    private long o;
    private m p;
    private int q;
    private int r;

    @Override // com.bytedance.android.livesdk.feed.q.a
    public void b(String str) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(com.bytedance.android.livesdk.feed.repository.IFeedRepository r3, com.bytedance.android.livesdk.feed.g r4, com.bytedance.android.livesdk.feed.repository.a r5, com.bytedance.android.livesdk.feed.g_.a r6, com.bytedance.android.livesdk.feed.m r7, long r8) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.feed.repository.IFeedRepository> r0 = com.bytedance.android.livesdk.feed.repository.IFeedRepository.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.feed.repository.IFeedRepository r3 = (com.bytedance.android.livesdk.feed.repository.IFeedRepository) r3
            java.lang.Class<com.bytedance.android.livesdk.feed.g> r0 = com.bytedance.android.livesdk.feed.g_.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdk.feed.g r4 = (com.bytedance.android.livesdk.feed.g) r4
            java.lang.Class<com.bytedance.android.livesdk.feed.repository.a> r0 = com.bytedance.android.livesdk.feed.repository.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.livesdk.feed.repository.a r5 = (com.bytedance.android.livesdk.feed.repository.a) r5
            java.lang.Class<com.bytedance.android.livesdk.feed.g_.a> r0 = com.bytedance.android.livesdk.feed.g_.a.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.livesdk.feed.g_.a r6 = (com.bytedance.android.livesdk.feed.g_.a) r6
            java.lang.Class<com.bytedance.android.livesdk.feed.m> r0 = com.bytedance.android.livesdk.feed.m.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.android.livesdk.feed.m r7 = (com.bytedance.android.livesdk.feed.m) r7
            r2.<init>(r3, r4, r6)
            r2.n = r5
            r2.o = r8
            r2.p = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.q.g.<init>(com.bytedance.android.livesdk.feed.repository.IFeedRepository, com.bytedance.android.livesdk.feed.g, com.bytedance.android.livesdk.feed.repository.a, com.bytedance.android.livesdk.feed.g_.a, com.bytedance.android.livesdk.feed.m, long):void");
    }

    @Override // com.bytedance.android.livesdk.feed.q.a
    public String o() {
        if (StringUtils.isEmpty(this.j) && this.n.a(this.o) != null) {
            return this.n.a(this.o).b();
        }
        return this.j;
    }

    public void c(String str) {
        Uri parse = Uri.parse(str);
        this.j = parse.getPath() + "?" + parse.getQuery();
    }

    @Override // com.bytedance.android.livesdk.feed.q.a
    public String p() {
        if (TextUtils.isEmpty(this.l) && this.n.a(this.o) != null) {
            this.l = this.n.a(this.o).f();
        }
        if (TextUtils.isEmpty(this.l)) {
            this.l = "live_merge_null";
        }
        return this.l;
    }

    @Override // com.bytedance.android.livesdk.feed.q.a
    public com.bytedance.android.livesdk.feed.k_.c r() {
        return com.bytedance.android.livesdk.feed.k_.c.a(p(), o(), this.o);
    }

    @Override // com.bytedance.android.livesdk.feed.q.a
    public boolean w() {
        return this.p.a(q());
    }

    public void b(int i) {
        this.q = i;
    }

    public void c(int i) {
        this.r = i;
    }

    public int y() {
        return this.q;
    }

    public int z() {
        return this.r;
    }

    public void A() {
        if (this.a != null) {
            this.a.i();
        }
    }
}
