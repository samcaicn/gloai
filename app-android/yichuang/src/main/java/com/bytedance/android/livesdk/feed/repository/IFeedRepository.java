package com.bytedance.android.livesdk.feed.repository;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.k_.c;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IFeedRepository extends b<FeedItem> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public @interface LoadMoreFrom {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public @interface RefreshFrom {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        c a();

        int b();

        int c();
    }

    com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> a(String str, Map<String, Object> map);

    PublishSubject<Object> a();

    void a(LifecycleOwner lifecycleOwner);

    void a(a aVar);

    void a(String str, String str2);

    void a(boolean z);

    Observable<String> b();

    void g();

    com.bytedance.android.livesdk.feed.c_.b h();

    void i();

    Observable<List<ImageModel>> k();

    com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> query();
}
