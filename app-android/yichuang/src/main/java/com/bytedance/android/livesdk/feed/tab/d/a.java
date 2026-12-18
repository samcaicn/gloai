package com.bytedance.android.livesdk.feed.tab.d;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.livesdk.feed.k_;
import com.bytedance.android.livesdk.feed.k_.f;
import com.bytedance.android.livesdk.feed.q.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FeedTabViewModelFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements ViewModelProvider.Factory {
    private com.bytedance.android.livesdk.feed.repository.a a;
    private k<f> b;
    private com.bytedance.android.livesdk.feed.g_.a c;

    public a(com.bytedance.android.livesdk.feed.repository.a aVar, k<f> kVar, com.bytedance.android.livesdk.feed.g_.a aVar2) {
        com.bytedance.android.livesdk.feed.repository.a aVar3 = (com.bytedance.android.livesdk.feed.repository.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.repository.a.class, "com.byted.broadcast.lite");
        k<f> kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.feed.g_.a aVar4 = (com.bytedance.android.livesdk.feed.g_.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.g_.a.class, "com.byted.broadcast.lite");
        this.a = aVar3;
        this.b = kVar2;
        this.c = aVar4;
    }

    public <T extends ViewModel> T create(Class<T> cls) {
        if (cls.isAssignableFrom(c.class)) {
            return new c(this.a, this.b, this.c);
        }
        throw new IllegalArgumentException("unknown model " + cls.getName());
    }
}
