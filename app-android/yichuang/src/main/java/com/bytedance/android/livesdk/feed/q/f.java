package com.bytedance.android.livesdk.feed.q;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.rxutils.n;
import com.bytedance.android.livesdk.feed.c_.b;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;

/* compiled from: LiveFeedViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends n {
    private final IFeedRepository a;
    private final List<com.bytedance.android.livesdk.feed.k_.f> b;
    private final MutableLiveData<Integer> c;
    private com.bytedance.android.livesdk.feed.k_.e d;
    private b.a e;
    private boolean f;
    private String g;
    private boolean h;

    public f(IFeedRepository iFeedRepository, List<com.bytedance.android.livesdk.feed.k_.f> list, boolean z) {
        IFeedRepository iFeedRepository2 = (IFeedRepository) ZeusTransformUtils.wrapperContextForParams(iFeedRepository, IFeedRepository.class, "com.byted.broadcast.lite");
        List<com.bytedance.android.livesdk.feed.k_.f> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.c = new MutableLiveData<>();
        this.f = false;
        this.g = null;
        this.h = true;
        this.a = iFeedRepository2;
        this.b = list2;
        this.h = z;
    }

    public void a() {
        if (this.d != null) {
            return;
        }
        this.d = new com.bytedance.android.livesdk.feed.k_.e() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$f$AcZFUWDu-QM0campCW62deN-3kk
            @Override // com.bytedance.android.livesdk.feed.k_.e
            public final void onItemFilter(String str, List list, com.bytedance.android.live.base.model.feed.a aVar, boolean z) {
                glide.this.a(str, list, aVar, z);
            }
        };
        this.e = new b.a() { // from class: com.bytedance.android.livesdk.feed.q.-$$Lambda$f$NfvG6ZgoDxrz-Cd3BKZH85h5Hqc
            @Override // com.bytedance.android.livesdk.feed.c_.b.a
            public final void onItemRemove(String str) {
                glide.this.b(str);
            }
        };
        this.a.h().a(this.d);
        this.a.h().a(this.e);
    }

    public void a(String str) {
        this.g = str;
    }

    public LiveData<Integer> b() {
        return this.c;
    }

    public void onCleared() {
        this.a.h().b(this.d);
        this.a.h().b(this.e);
        this.d = null;
        super.onCleared();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r17, java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r18, com.bytedance.android.live.base.model.feed.a r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.q.f.a(java.lang.String, java.util.List, com.bytedance.android.live.base.model.feed.a, boolean):void");
    }

    public void a(boolean z) {
        this.f = z;
        this.a.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        int i;
        if (TextUtils.isEmpty(this.g)) {
            return;
        }
        String str2 = null;
        try {
            str2 = Uri.parse(this.g).getQueryParameter("style");
        } catch (Exception unused) {
        }
        if ("5".equals(str2)) {
            List<FeedItem> f = this.a.f();
            if (CollectionUtils.isEmpty(f)) {
                return;
            }
            int i2 = 0;
            boolean z = true;
            while (i2 < glide.size()) {
                if (((FeedItem) ZeusTransformUtils.preCheckCast(glide.get(i2), FeedItem.class, "com.byted.broadcast.lite")).type == 6) {
                    if (i2 % 2 == 1) {
                        if (z) {
                            if (i2 < glide.size() - 1) {
                                i = i2 + 1;
                                Collections.swap(f, i2, i);
                                i2 = i;
                            } else {
                                Collections.swap(f, i2, i2 - 1);
                            }
                        }
                        z = !z;
                    } else {
                        if (!z) {
                            if (i2 < glide.size() - 1) {
                                i = i2 + 1;
                                Collections.swap(f, i2, i);
                                i2 = i;
                            } else {
                                Collections.swap(f, i2, i2 - 1);
                            }
                        }
                        z = !z;
                    }
                }
                i2++;
            }
        }
    }
}
