package com.bytedance.android.livesdk.a;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import me.a.a.e;

/* compiled from: LiveMultiTypeAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends e {
    private b a;
    private List<?> b = new ArrayList();

    public void a(List list) {
        final List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return;
        }
        b bVar = new b(this.b, list2);
        this.a = bVar;
        Observable.just(DiffUtil.calculateDiff(bVar)).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.a.-$$Lambda$c$fqo-I-AIVsGWWIlu8BuQFY_SUMA
            public final void accept(Object obj) {
                c.this.a(list2, (DiffUtil.DiffResult) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.a.-$$Lambda$c$Zmj8yRcNdzQGdFnViEzE6sFyI0Q
            public final void accept(Object obj) {
                c.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, DiffUtil.DiffResult diffResult) throws Exception {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        super.a(list2);
        try {
            diffResult.dispatchUpdatesTo(this);
        } catch (Exception e) {
            com.bytedance.android.livesdk.u.j.b().a(6, e.getStackTrace());
        }
        this.b.clear();
        this.b.addAll(list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(th.getMessage());
    }
}
