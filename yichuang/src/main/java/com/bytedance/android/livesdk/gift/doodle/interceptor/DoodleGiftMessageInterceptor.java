package com.bytedance.android.livesdk.gift.doodle.interceptor;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livehostapi.foundation.IHostFrescoHelper;
import com.bytedance.android.livesdk.message.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.af;
import com.bytedance.android.livesdk.message.model.ag;
import com.bytedance.android.livesdk.message.model.ah;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: DoodleGiftMessageInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0002#$B\u0007\b\u0016¢\u0006\u0002\u0010\u0003J\"\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0016J\u0012\u0010\u001e\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0018\u00010\tR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/gift/doodle/interceptor/DoodleGiftMessageInterceptor;", "Lcom/bytedance/android/livesdk/message/IGiftInterceptor;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "()V", "handler", "Landroid/os/Handler;", "lastShowUpGradeToastTime", "", "mDoodleGiftDownloadCallback", "Lcom/bytedance/android/livesdk/gift/doodle/interceptor/DoodleGiftMessageInterceptor$DoodleGiftImageDownloadCallback;", "mDownloadingDoodleGift", "", "mPendingDoodleGiftList", "Ljava/util/LinkedList;", "Landroid/util/Pair;", "", "Lcom/bytedance/android/livesdk/message/model/DoodleGiftMessage;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "addPendingDoodleGiftMessage", "", "message", "ids", "", "handleMsg", "msg", "Landroid/os/Message;", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "release", "setMessageManager", "showToastWithTimeLimit", "content", "", "startDownloadDoodleGiftImages", "Companion", "DoodleGiftImageDownloadCallback", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.doodle.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DoodleGiftMessageInterceptor implements c, WeakHandler.IHandler {
    public static final a a = new a(null);
    private b c;
    private boolean d;
    private d e;
    private final LinkedList<Pair<Set<Long>, af>> b = new LinkedList<>();
    private final Handler f = (Handler) ZeusTransformUtils.preCheckCast(new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite")), Handler.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.livesdk.message.c
    public void a() {
    }

    public boolean a(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, af.class)) {
            af afVar = (af) ZeusTransformUtils.preCheckCast(bVar2, af.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.core.b_.a.c("DoodleGiftInterceptor", "收到 DoodleGiftMessage: " + afVar);
            if (afVar.f() == null) {
                com.bytedance.android.live.core.b_.a.e("DoodleGiftInterceptor", "doodleGiftMessage#fromUser is null! messageId = " + afVar.getMessageId());
                return true;
            }
            ag j = afVar.j();
            Set<Long> set = (Set) ZeusTransformUtils.preCheckCast((Object) null, Set.class, "com.byted.broadcast.lite");
            if (j == null || j.a() == null) {
                com.bytedance.android.live.core.b_.a.e("DoodleGiftInterceptor", "DoodleGiftMessage#compose is null! messageId = " + afVar.getMessageId());
                return true;
            }
            List<ah> a2 = j.a();
            l.b(a2, "compose.points");
            int size = ((Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite")).size();
            for (int i = 0; i < size; i++) {
                ah ahVar = (ah) ZeusTransformUtils.preCheckCast(j.a().get(i), ah.class, "com.byted.broadcast.lite");
                l.b(ahVar, "p");
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.platform.core.utils.a.a(ahVar.c()), CharSequence.class, "com.byted.broadcast.lite"))) {
                    if (set == null) {
                        set = (Set) ZeusTransformUtils.preCheckCast(new HashSet(), Set.class, "com.byted.broadcast.lite");
                    }
                    set.add(Long.valueOf(ahVar.c()));
                }
            }
            if (set != null && (!((Collection) ZeusTransformUtils.preCheckCast(set, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                a(afVar, set);
                b();
                com.bytedance.android.live.core.b_.a.c("DoodleGiftInterceptor", "DoodleGiftMessage#intercept due to no images, ids=" + set);
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.c
    public void a(d dVar) {
        this.e = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    private final void a(af afVar, Set<Long> set) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        if (afVar == null || afVar.getMessageId() <= 0 || set2 == null || set2.isEmpty()) {
            return;
        }
        this.b.add(new Pair<>(set2, afVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (this.b.isEmpty() || this.d) {
            return;
        }
        Pair<Set<Long>, af> poll = this.b.poll();
        l.b(poll, "mPendingDoodleGiftList.poll()");
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(poll, Pair.class, "com.byted.broadcast.lite");
        Set set = (Set) ZeusTransformUtils.preCheckCast(pair.first, Set.class, "com.byted.broadcast.lite");
        if (set == null || ((af) ZeusTransformUtils.preCheckCast(pair.second, af.class, "com.byted.broadcast.lite")) == null || !(!((Collection) ZeusTransformUtils.preCheckCast(set, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            return;
        }
        this.d = true;
        this.c = new b(pair);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l = (Long) ZeusTransformUtils.preCheckCast(it.next(), Long.class, "com.byted.broadcast.lite");
            if (l != null) {
                com.bytedance.android.livesdk.gift.platform.core.utils.a.a(l.longValue(), (IHostFrescoHelper.DownloadImageCallBack) ZeusTransformUtils.preCheckCast(this.c, IHostFrescoHelper.DownloadImageCallBack.class, "com.byted.broadcast.lite"));
            }
        }
        this.f.sendEmptyMessageDelayed(1, 60000L);
    }

    /* compiled from: DoodleGiftMessageInterceptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B'\u0012 \u0010\u0002\u001a\u001c\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0006\u0010\f\u001a\u00020\u0015R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u0002\u001a\u001c\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/gift/doodle/interceptor/DoodleGiftMessageInterceptor$DoodleGiftImageDownloadCallback;", "Lcom/bytedance/android/livehostapi/foundation/IHostFrescoHelper$DownloadImageCallBack;", "pair", "Landroid/util/Pair;", "", "", "Lcom/bytedance/android/livesdk/message/model/DoodleGiftMessage;", "(Lcom/bytedance/android/livesdk/gift/doodle/interceptor/DoodleGiftMessageInterceptor;Landroid/util/Pair;)V", "failed", "", "getFailed", "()Z", "setFailed", "(Z)V", "size", "", "getSize", "()I", "setSize", "(I)V", "onFailureImpl", "", "onNewResultImpl", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.doodle.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final class b implements IHostFrescoHelper.DownloadImageCallBack {
        private int b;
        private boolean c;
        private Pair<Set<Long>, af> d;

        public b(Pair<Set<Long>, af> pair) {
            Set set;
            this.d = pair;
            this.b = (pair == null || (set = (Set) ZeusTransformUtils.preCheckCast(pair.first, Set.class, "com.byted.broadcast.lite")) == null) ? 0 : set.size();
        }

        public final void a() {
            com.bytedance.android.live.core.b_.a.e("DoodleGiftInterceptor", "DoodleGiftMessage#download doodle image fail, drop this message");
            if (this.c) {
                return;
            }
            this.c = true;
            this.d = (Pair) ZeusTransformUtils.preCheckCast((Object) null, Pair.class, "com.byted.broadcast.lite");
            DoodleGiftMessageInterceptor.this.f.removeMessages(1);
            DoodleGiftMessageInterceptor.this.d = false;
            DoodleGiftMessageInterceptor.this.b();
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.DownloadImageCallBack
        public void onNewResultImpl() {
            if (this.c) {
                return;
            }
            int i = this.b - 1;
            this.b = i;
            if (i <= 0) {
                com.bytedance.android.live.core.b_.a.c("DoodleGiftInterceptor", "DoodleGiftMessage#download doodle image done, schedule DoodleGiftMessage again");
                DoodleGiftMessageInterceptor.this.f.removeMessages(1);
                DoodleGiftMessageInterceptor.this.d = false;
                DoodleGiftMessageInterceptor.this.b();
                DoodleGiftMessageInterceptor.this.f.post((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: DoodleGiftMessageInterceptor.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.doodle.b.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d dVar = DoodleGiftMessageInterceptor.this.e;
                if (dVar != null) {
                    Pair pair = b.this.d;
                    dVar.a((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.preCheckCast(pair != null ? (af) ZeusTransformUtils.preCheckCast(pair.second, af.class, "com.byted.broadcast.lite") : null, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), true);
                }
            }
        }

        @Override // com.bytedance.android.livehostapi.foundation.IHostFrescoHelper.DownloadImageCallBack
        public void onFailureImpl() {
            a();
        }
    }

    public void handleMsg(Message msg) {
        l.d(msg, "msg");
        if (msg.what == 1) {
            b bVar = this.c;
            if (bVar != null) {
                bVar.a();
            }
            b();
        }
    }

    /* compiled from: DoodleGiftMessageInterceptor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/gift/doodle/interceptor/DoodleGiftMessageInterceptor$Companion;", "", "()V", "DOWNLOAD_IMAGE_TIMEOUT", "", "MSG_WHAT_DOWNLOAD_IMAGE_TIMEOUT", "", "NUM_30", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.doodle.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
