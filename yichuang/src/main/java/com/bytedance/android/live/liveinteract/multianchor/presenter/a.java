package com.bytedance.android.live.liveinteract.multianchor.presenter;

import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.liveinteract.multianchor.a.a;
import com.bytedance.android.livesdk.utils.c.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;

/* compiled from: AnchorLinkInvitePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends a.AbstractC0124a {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f5682a;

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5683b;

    public a(a.b bVar, com.bytedance.ies.sdk.widgets.a aVar) {
        super(bVar);
        this.f5683b = aVar;
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.a.AbstractC0124a
    public void a(final int i) {
        this.f5682a = ((y) ZeusTransformUtils.preCheckCast(b.a(0L, 1L, TimeUnit.SECONDS).take(i + 1).map(new Function() { // from class: com.bytedance.android.live.liveinteract.multianchor.h.-$$Lambda$a$PAYzMBcNIo3lZfbNlFar_HqhK7A
            public final Object apply(Object obj) {
                Long a2;
                a2 = a.a(i, (Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.h.-$$Lambda$a$aKa0869JA90eaceBpTtEOKSaq_U
            public final void accept(Object obj) {
                a.this.a((Long) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.multianchor.h.-$$Lambda$_ikOCAaV8A5fU3kJKQJSIf25JFg
            public final void accept(Object obj) {
                a.this.logThrowable((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(int i, Long l) throws Exception {
        return Long.valueOf(i - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        ((a.b) ZeusTransformUtils.preCheckCast(this.mView, a.b.class, "com.byted.broadcast.lite")).a(l.intValue());
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.a.a.AbstractC0124a
    public void a() {
        Disposable disposable = this.f5682a;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
