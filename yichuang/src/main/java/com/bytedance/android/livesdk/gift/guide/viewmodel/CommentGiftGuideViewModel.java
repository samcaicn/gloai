package com.bytedance.android.livesdk.gift.guide.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.event.MockChatMessageEvent;
import com.bytedance.android.livesdk.config.CommentGiftGuideConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.gift.guide.model.CommentGiftGuideModel;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CommentGiftGuideViewModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0017J!\u0010\u001f\u001a\u00020\u00172\u0017\u0010 \u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170!¢\u0006\u0002\b\"H\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/gift/guide/viewmodel/CommentGiftGuideViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "commentGiftGuideModel", "Landroidx/lifecycle/MutableLiveData;", "Lcom/bytedance/android/livesdk/gift/guide/model/CommentGiftGuideModel;", "getCommentGiftGuideModel", "()Landroid/arch/lifecycle/MutableLiveData;", "setCommentGiftGuideModel", "(Landroid/arch/lifecycle/MutableLiveData;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "sendGiftListener", "Ljava/lang/Runnable;", "getSendGiftListener", "()Ljava/lang/Runnable;", "setSendGiftListener", "(Ljava/lang/Runnable;)V", "getPriceRangeIndex", "", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "logSendGift", "", "result", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "onCleared", "onCommentChanged", "comment", "", "sendGift", "updateModel", "configFun", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.guide.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentGiftGuideViewModel extends ViewModel {
    private MutableLiveData<CommentGiftGuideModel> a = new MutableLiveData<>();
    private Runnable b;
    private Disposable c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentGiftGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/gift/guide/model/CommentGiftGuideModel;", "invoke", "com/bytedance/android/livesdk/gift/guide/viewmodel/CommentGiftGuideViewModel$onCommentChanged$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends m implements Function1<CommentGiftGuideModel, ab> {
        final /* synthetic */ int a;
        final /* synthetic */ CommentGiftGuideViewModel b;
        final /* synthetic */ com.bytedance.android.livesdk.gift.model.c c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i, CommentGiftGuideViewModel commentGiftGuideViewModel, com.bytedance.android.livesdk.gift.model.c cVar, String str) {
            super(1);
            this.a = i;
            this.b = commentGiftGuideViewModel;
            this.c = cVar;
            this.d = str;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(obj, CommentGiftGuideModel.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0056, code lost:
        
            if (r0 != null) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.bytedance.android.livesdk.gift.guide.model.CommentGiftGuideModel r8) {
            /*
                r7 = this;
                java.lang.String r0 = "$receiver"
                kotlin.jvm.internal.l.d(r8, r0)
                r0 = 1
                r8.a(r0)
                int r0 = r7.a
                com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.d> r1 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG
                java.lang.String r2 = "LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG"
                kotlin.jvm.internal.l.b(r1, r2)
                java.lang.Object r1 = r1.getValue()
                java.lang.Class<com.bytedance.android.livesdk.config.d> r3 = com.bytedance.android.livesdk.config.CommentGiftGuideConfig.class
                java.lang.String r4 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
                com.bytedance.android.livesdk.config.d r1 = (com.bytedance.android.livesdk.config.CommentGiftGuideConfig) r1
                java.util.List r1 = r1.e()
                r3 = 0
                if (r1 == 0) goto L2c
                int r1 = r1.size()
                goto L2d
            L2c:
                r1 = 0
            L2d:
                java.lang.String r5 = ""
                if (r0 >= r1) goto L59
                com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.d> r0 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG
                kotlin.jvm.internal.l.b(r0, r2)
                java.lang.Object r0 = r0.getValue()
                java.lang.Class<com.bytedance.android.livesdk.config.d> r1 = com.bytedance.android.livesdk.config.CommentGiftGuideConfig.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)
                com.bytedance.android.livesdk.config.d r0 = (com.bytedance.android.livesdk.config.CommentGiftGuideConfig) r0
                java.util.List r0 = r0.e()
                if (r0 == 0) goto L59
                int r1 = r7.a
                java.lang.Object r0 = r0.get(r1)
                java.lang.Class<java.lang.String> r1 = java.lang.String.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)
                java.lang.String r0 = (java.lang.String) r0
                if (r0 == 0) goto L59
                goto L5a
            L59:
                r0 = r5
            L5a:
                r8.a(r0)
                int r0 = r7.a
                com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.d> r1 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG
                kotlin.jvm.internal.l.b(r1, r2)
                java.lang.Object r1 = r1.getValue()
                java.lang.Class<com.bytedance.android.livesdk.config.d> r6 = com.bytedance.android.livesdk.config.CommentGiftGuideConfig.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r6, r4)
                com.bytedance.android.livesdk.config.d r1 = (com.bytedance.android.livesdk.config.CommentGiftGuideConfig) r1
                java.util.List r1 = r1.f()
                if (r1 == 0) goto L7a
                int r3 = r1.size()
            L7a:
                if (r0 >= r3) goto La4
                com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.d> r0 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG
                kotlin.jvm.internal.l.b(r0, r2)
                java.lang.Object r0 = r0.getValue()
                java.lang.Class<com.bytedance.android.livesdk.config.d> r1 = com.bytedance.android.livesdk.config.CommentGiftGuideConfig.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)
                com.bytedance.android.livesdk.config.d r0 = (com.bytedance.android.livesdk.config.CommentGiftGuideConfig) r0
                java.util.List r0 = r0.f()
                if (r0 == 0) goto La4
                int r1 = r7.a
                java.lang.Object r0 = r0.get(r1)
                java.lang.Class<java.lang.String> r1 = java.lang.String.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)
                java.lang.String r0 = (java.lang.String) r0
                if (r0 == 0) goto La4
                r5 = r0
            La4:
                r8.b(r5)
                com.bytedance.android.livesdk.gift.model.c r0 = r7.c
                com.bytedance.android.live.base.model.ImageModel r0 = r0.b()
                r8.a(r0)
                com.bytedance.android.livesdk.gift.platform.business.a.j r0 = com.bytedance.android.livesdk.gift.util.a.c()
                com.bytedance.android.livesdk.gift.platform.business.a.i r1 = com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND
                com.bytedance.android.livesdk.gift.platform.business.a.g$a r2 = com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig.a
                com.bytedance.android.livesdk.gift.platform.business.a.g r2 = r2.a()
                java.lang.Object r0 = r0.b(r1, r2)
                java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.a.g> r1 = com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r4)
                com.bytedance.android.livesdk.gift.platform.business.a.g r0 = (com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig) r0
                r8.a(r0)
                com.bytedance.android.livesdk.gift.model.c r0 = r7.c
                int r0 = r0.e()
                r8.a(r0)
                com.bytedance.android.livesdk.gift.model.c r0 = r7.c
                long r0 = r0.d()
                r8.a(r0)
                java.lang.String r0 = r7.d
                r8.c(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel.a.a(com.bytedance.android.livesdk.gift.guide.a.a):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentGiftGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/bytedance/android/livesdk/gift/guide/model/CommentGiftGuideModel;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends m implements Function1<CommentGiftGuideModel, ab> {
        public static final b a = new b();

        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(obj, CommentGiftGuideModel.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(CommentGiftGuideModel commentGiftGuideModel) {
            l.d(commentGiftGuideModel, "$receiver");
            commentGiftGuideModel.a(false);
            commentGiftGuideModel.a(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentGiftGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/gift/model/SendGiftResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.c.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<j> {
        final /* synthetic */ String b;

        c(String str) {
            this.b = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((j) ZeusTransformUtils.preCheckCast(obj, j.class, "com.byted.broadcast.lite"));
        }

        public final void a(j jVar) {
            jVar.t = this.b;
            com.bytedance.android.livesdk.ak.a.a().a(new MockChatMessageEvent(0, jVar));
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.fK;
            l.b(cVar, "LivePluginProperties.COM…_GUIDE_DISPLAY_TIME_TOTAL");
            cVar.setValue(0);
            CommentGiftGuideViewModel commentGiftGuideViewModel = CommentGiftGuideViewModel.this;
            l.b(jVar, "it");
            commentGiftGuideViewModel.a(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentGiftGuideViewModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.guide.c.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public final MutableLiveData<CommentGiftGuideModel> a() {
        return this.a;
    }

    public final void a(Runnable runnable) {
        this.b = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x010a, code lost:
    
        if (r7.b(r6 == null ? r6.e() : 0) != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.guide.viewmodel.CommentGiftGuideViewModel.a(java.lang.String):void");
    }

    public final void b() {
        String str;
        String valueOf;
        CommentGiftGuideModel commentGiftGuideModel = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.a.getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
        long g = commentGiftGuideModel != null ? commentGiftGuideModel.getG() : 0L;
        if (g > 0) {
            CommentGiftGuideModel commentGiftGuideModel2 = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.a.getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
            String str2 = "";
            if (commentGiftGuideModel2 == null || (str = commentGiftGuideModel2.getH()) == null) {
                str = "";
            }
            this.c = GiftManager.inst().sendGiftInternal(g, 1, 1, str).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gift_id", String.valueOf(g));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            CommentGiftGuideModel commentGiftGuideModel3 = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.a.getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
            if (commentGiftGuideModel3 != null && (valueOf = String.valueOf(commentGiftGuideModel3.getF())) != null) {
                str2 = valueOf;
            }
            map.put("gift_price", str2);
            h.a().a("gift_guide_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s()});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(j jVar) {
        String str;
        String str2;
        com.bytedance.android.livesdk.gift.model.c findGiftById = GiftManager.inst().findGiftById(jVar.d());
        if (findGiftById != null) {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(jVar.x, CharSequence.class, "com.byted.broadcast.lite"))) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str3 = jVar.x;
                l.b(str3, "result.giftType");
                map.put("request_page", str3);
            }
            HashMap hashMap2 = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put(Long.valueOf(jVar.d()), Integer.valueOf(findGiftById.getType() == 2 ? 1 : jVar.f()));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String a2 = com.bytedance.android.livesdk.gift.d.a_.a(hashMap2);
            l.b(a2, "GiftInfoLogUtil.mapToString(giftInfo)");
            map2.put("gift_info", a2);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gift_cnt", String.valueOf(findGiftById.getType() == 2 ? 1 : jVar.f()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("money", String.valueOf((findGiftById.getType() == 2 ? 1 : jVar.f()) * findGiftById.e()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "comment_guide");
            IService a3 = e.a(com.bytedance.android.live.room.m.class);
            l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            if (currentRoom == null || (str = currentRoom.getOwnerUserId()) == null) {
                str = "";
            }
            map3.put("to_user_id", str);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService == null || (str2 = String.valueOf(iWalletService.isFirstConsume(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a()))) == null) {
                str2 = "";
            }
            map4.put("is_first_consume", str2);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("growth_deepevent", String.valueOf(1));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("to_user_type", "guest");
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str4 = h.a;
            l.b(str4, "LiveLogger.roomOrientation");
            map5.put("room_orientation", str4);
            if (findGiftById.getType() == 10) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gift_type", "coin_gift");
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("send_gift_scene", "");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("gift_show_from", GiftLogUtils.a.a());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", ar.a.a(currentRoom != null ? currentRoom.getStreamType() : null));
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(currentRoom), Map.class, "com.byted.broadcast.lite"));
            LiveAccessibilityHelper.a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.lighten.a.h.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            h a4 = h.a();
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IService a5 = e.a(com.bytedance.android.live.linkpk.b.class);
            l.b(a5, "ServiceManager.getServic…inkPkService::class.java)");
            a4.a("livesdk_send_gift", map6, new Object[]{p.class, new s(), Room.class, com.bytedance.android.livesdk.gift.platform.core.utils.d.a(jVar), ((com.bytedance.android.live.linkpk.b) ZeusTransformUtils.preCheckCast(a5, com.bytedance.android.live.linkpk.b.class, "com.byted.broadcast.lite")).getLinkCrossRoomLog(), u.class});
        }
    }

    private final int a(com.bytedance.android.livesdk.gift.model.c cVar) {
        int e = cVar.e();
        SettingKey<CommentGiftGuideConfig> settingKey = LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.COMMENT_GIFT_GUIDE_CONFIG");
        List<Integer> d2 = ((CommentGiftGuideConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), CommentGiftGuideConfig.class, "com.byted.broadcast.lite")).d();
        if (d2 == null) {
            return 0;
        }
        int size = d2.size();
        for (int i = 0; i < size; i++) {
            if (e < ((Number) ZeusTransformUtils.preCheckCast(d2.get(i), Number.class, "com.byted.broadcast.lite")).intValue()) {
                if (i > 0) {
                    return i - 1;
                }
                return 0;
            }
        }
        if (d2.size() > 0) {
            return d2.size() - 1;
        }
        return 0;
    }

    private final void a(Function1<? super CommentGiftGuideModel, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        CommentGiftGuideModel commentGiftGuideModel = (CommentGiftGuideModel) ZeusTransformUtils.preCheckCast(this.a.getValue(), CommentGiftGuideModel.class, "com.byted.broadcast.lite");
        if (commentGiftGuideModel == null) {
            commentGiftGuideModel = new CommentGiftGuideModel();
        }
        l.b(commentGiftGuideModel, "commentGiftGuideModel.va…: CommentGiftGuideModel()");
        function12.invoke(commentGiftGuideModel);
        this.a.setValue(commentGiftGuideModel);
    }

    public void onCleared() {
        super.onCleared();
        this.b = (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite");
    }
}
