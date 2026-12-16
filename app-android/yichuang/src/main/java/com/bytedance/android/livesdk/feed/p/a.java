package com.bytedance.android.livesdk.feed.p;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.k.c;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Function4;
import java.util.Collections;
import java.util.List;

/* compiled from: BannerMergePolicy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements Function4<c, List<FeedItem>, Integer, List<FeedItem>, List<FeedItem>> {
    public /* synthetic */ Object apply(Object obj, Object obj2, Object obj3, Object obj4) throws Exception {
        return a((c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.preCheckCast(obj2, List.class, "com.byted.broadcast.lite"), (Integer) ZeusTransformUtils.preCheckCast(obj3, Integer.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.preCheckCast(obj4, List.class, "com.byted.broadcast.lite"));
    }

    public List<FeedItem> a(c cVar, List<FeedItem> list, Integer num, List<FeedItem> list2) throws Exception {
        boolean z;
        int i;
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<FeedItem> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if (cVar != null && !TextUtils.isEmpty(cVar.c())) {
            String str = null;
            if (!TextUtils.isEmpty(cVar.c())) {
                try {
                    str = Uri.parse(cVar.c()).getQueryParameter("style");
                } catch (Exception unused) {
                }
            }
            if ("5".equals(str)) {
                int i2 = 0;
                if (CollectionUtils.isEmpty(list3)) {
                    z = true;
                } else {
                    z = true;
                    for (int i3 = 0; i3 < list3.size(); i3++) {
                        if (((FeedItem) ZeusTransformUtils.preCheckCast(list3.get(i3), FeedItem.class, "com.byted.broadcast.lite")).type == 6) {
                            if (i3 % 2 == 1) {
                                if (z) {
                                    Collections.swap(list3, i3, i3 - 1);
                                }
                            } else if (!z) {
                                Collections.swap(list3, i3, i3 - 1);
                            }
                            z = !z;
                        }
                    }
                }
                if (!CollectionUtils.isEmpty(list4)) {
                    int size = CollectionUtils.isEmpty(list3) ? 0 : list3.size();
                    while (i2 < list4.size()) {
                        int i4 = i2 + size;
                        if (((FeedItem) ZeusTransformUtils.preCheckCast(list4.get(i2), FeedItem.class, "com.byted.broadcast.lite")).type == 6) {
                            if (i4 % 2 == 1) {
                                if (z) {
                                    if (i2 == 0 && i2 < list4.size() + 1) {
                                        i = i2 + 1;
                                        Collections.swap(list4, i2, i);
                                        i2 = i;
                                    } else {
                                        Collections.swap(list4, i2, i2 - 1);
                                    }
                                }
                                z = !z;
                            } else {
                                if (!z) {
                                    if (i2 == 0 && list4.size() > 1) {
                                        i = i2 + 1;
                                        Collections.swap(list4, i2, i);
                                        i2 = i;
                                    } else {
                                        Collections.swap(list4, i2, i2 - 1);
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
        return list4;
    }
}
