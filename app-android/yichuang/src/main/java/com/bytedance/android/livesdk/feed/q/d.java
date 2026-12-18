package com.bytedance.android.livesdk.feed.q;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.livesdk.feed.m;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FeedViewModelFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements ViewModelProvider.Factory {
    private IFeedRepository a;
    private com.bytedance.android.livesdk.feed.repository.a b;
    private long c;
    private com.bytedance.android.livesdk.feed.g d;
    private Context e;
    private com.bytedance.android.livesdk.feed.g_.a f;
    private m g;
    private boolean h;

    public d(IFeedRepository iFeedRepository, com.bytedance.android.livesdk.feed.repository.a aVar, Context context, m mVar, com.bytedance.android.livesdk.feed.g_.a aVar2) {
        IFeedRepository iFeedRepository2 = (IFeedRepository) ZeusTransformUtils.wrapperContextForParams(iFeedRepository, IFeedRepository.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        m mVar2 = (m) ZeusTransformUtils.wrapperContextForParams(mVar, m.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.g_.a aVar4 = (com.bytedance.android.livesdk.feed.g_.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.g_.a.class, "com.byted.broadcast.lite");
        this.h = true;
        this.a = iFeedRepository2;
        this.b = aVar3;
        this.e = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.g = mVar2;
        this.f = aVar4;
    }

    public d(IFeedRepository iFeedRepository, com.bytedance.android.livesdk.feed.repository.a aVar, Context context, m mVar, com.bytedance.android.livesdk.feed.g_.a aVar2, boolean z) {
        this((IFeedRepository) ZeusTransformUtils.wrapperContextForParams(iFeedRepository, IFeedRepository.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (m) ZeusTransformUtils.wrapperContextForParams(mVar, m.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.g_.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.g_.a.class, "com.byted.broadcast.lite"));
        this.h = z;
    }

    public d a(long j) {
        this.c = j;
        return this;
    }

    public d a(com.bytedance.android.livesdk.feed.g gVar) {
        this.d = (com.bytedance.android.livesdk.feed.g) ZeusTransformUtils.wrapperContextForParams(gVar, com.bytedance.android.livesdk.feed.g_.class, "com.byted.broadcast.lite");
        return this;
    }

    public <T extends ViewModel> T create(Class<T> cls) {
        if (cls.isAssignableFrom(a.class)) {
            return new a(this.a, this.d, this.f);
        }
        if (cls.isAssignableFrom(e.class)) {
            return new e(this.a, this.d, this.f);
        }
        if (cls.isAssignableFrom(g.class)) {
            return new g(this.a, this.d, this.b, this.f, this.g, this.c);
        }
        if (cls.isAssignableFrom(b.class)) {
            return new b(this.b, this.c, this.e);
        }
        if (cls.isAssignableFrom(h.class)) {
            return new h();
        }
        if (cls.isAssignableFrom(glide.class)) {
            return new f(this.a, this.b.d(), this.h);
        }
        throw new IllegalArgumentException("unknown model " + cls.getName());
    }
}
