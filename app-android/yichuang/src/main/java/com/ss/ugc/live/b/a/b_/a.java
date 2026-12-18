package com.ss.ugc.live.b.a.b_;

import com.ss.ugc.live.b.a.a_.b;
import com.ss.ugc.live.b.a.a_.c;
import com.ss.ugc.live.b.a.c_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: DeduplicateInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements com.ss.ugc.live.b.a.c_.a {
    private final f a;
    private Map<Long, Object> b;
    private Map<Long, C0053a> c;

    public a(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
        this.b = new c(512);
        this.c = new c(512);
        this.a = fVar2;
    }

    @Override // com.ss.ugc.live.b.a.c_.a
    public boolean a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        int generalMessageType = bVar2.getGeneralMessageType();
        long messageId = bVar2.getMessageId();
        if (generalMessageType == 0) {
            if (this.b.containsKey(Long.valueOf(messageId))) {
                return true;
            }
            this.b.put(Long.valueOf(messageId), null);
            return false;
        }
        if (generalMessageType != 1) {
            return false;
        }
        if (this.c.containsKey(Long.valueOf(messageId))) {
            C0053a c0053a = (C0053a) ZeusTransformUtils.preCheckCast(this.c.get(Long.valueOf(messageId)), C0053a.class, "com.byted.broadcast.lite");
            if (this.a != null && c0053a != null) {
                this.a.a(messageId, c0053a.a, bVar2.getMessageFrom(), System.currentTimeMillis() - c0053a.b);
            }
            return true;
        }
        this.c.put(Long.valueOf(bVar2.getMessageId()), new C0053a(bVar2.getMessageFrom(), System.currentTimeMillis()));
        return false;
    }

    public void a() {
        this.b.clear();
        this.c.clear();
    }

    /* compiled from: DeduplicateInterceptor.java */
    /* renamed from: com.ss.ugc.live.b.a.b_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static class C0053a {
        public final int a;
        public final long b;

        private C0053a(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }
}
