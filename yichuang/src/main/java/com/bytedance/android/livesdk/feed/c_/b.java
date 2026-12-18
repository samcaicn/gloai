package com.bytedance.android.livesdk.feed.c_;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.h_;
import com.bytedance.android.livesdk.feed.k_.c;
import com.bytedance.android.livesdk.feed.k_.e;
import java.util.List;

/* compiled from: IFeedDataManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface b extends h {

    /* compiled from: IFeedDataManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void onItemRemove(String str);
    }

    com.bytedance.android.livesdk.feed.repository.b a(c cVar);

    void a();

    void a(a aVar);

    void a(c cVar, com.bytedance.android.livesdk.feed.repository.b bVar);

    void a(e eVar);

    void a(String str, List<FeedItem> list, com.bytedance.android.live.base.model.feed.a aVar, boolean z);

    void b(a aVar);

    void b(c cVar, String str);

    void b(e eVar);

    boolean b(c cVar, com.bytedance.android.livesdk.feed.repository.b bVar);

    void update(c cVar, String str);
}
