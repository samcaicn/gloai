package com.bytedance.android.livesdk.feed.o;

import com.bytedance.android.live.base.model.user.l;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import io.reactivex.Flowable;
import org.a.c;

/* compiled from: LiveFeedUserImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements com.bytedance.android.livesdk.feed.g_.a {
    @Override // com.bytedance.android.livesdk.feed.g_.a
    public Flowable<l> a() {
        return new Flowable<l>() { // from class: com.bytedance.android.livesdk.feed.o.a.1
            public void subscribeActual(c<? super l> cVar) {
            }
        };
    }

    @Override // com.bytedance.android.livesdk.feed.g_.a
    public boolean b() {
        return LiveFeedContext.hostService().user().isLogin();
    }
}
