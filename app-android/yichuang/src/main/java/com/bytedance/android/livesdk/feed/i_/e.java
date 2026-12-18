package com.bytedance.android.livesdk.feed.i_;

import android.view.View;
import com.bytedance.android.livesdk.feed.l_;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;

/* compiled from: LiveBannerViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends com.bytedance.android.livesdk.feed.banner.b {
    public e(View view, BannerSwipeRefreshLayout.a aVar, com.bytedance.android.livesdk.feed.k_.c cVar, PublishSubject<Object> publishSubject, PublishSubject<Object> publishSubject2, PublishSubject<Boolean> publishSubject3, l lVar) {
        super(view, (BannerSwipeRefreshLayout.a) ZeusTransformUtils.wrapperContextForParams(aVar, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite"), cVar, publishSubject, publishSubject2, publishSubject3, (l) ZeusTransformUtils.wrapperContextForParams(lVar, l.class, "com.byted.broadcast.lite"));
    }
}
