package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.m;
import com.bytedance.android.tools.pbadapter.a.b;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class _CommentConfig_ProtoDecoder implements b<CommentConfig> {
    public static CommentConfig decodeStatic(g gVar) throws Exception {
        CommentConfig commentConfig = new CommentConfig();
        long a = gVar.a();
        while (true) {
            int b = gVar.b();
            if (b == -1) {
                gVar.a(a);
                return commentConfig;
            }
            if (b == 1) {
                commentConfig.icon = m.a(gVar);
            } else if (b == 2) {
                commentConfig.placeholder = h.d(gVar);
            } else {
                h.f(gVar);
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.a.b
    public final CommentConfig decode(g gVar) throws Exception {
        return decodeStatic(gVar);
    }
}
