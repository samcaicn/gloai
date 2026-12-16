package com.bytedance.android.livesdk.feed.repository;

import androidx.lifecycle.LifecycleObserver;
import com.bytedance.android.live.base.model.feed.FeedItem;
import java.util.List;

/* compiled from: ItemRepository.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface b<T extends FeedItem> extends LifecycleObserver {
    void a(String str);

    T b(String str);

    void e();

    List<T> f();

    void update(String str);
}
