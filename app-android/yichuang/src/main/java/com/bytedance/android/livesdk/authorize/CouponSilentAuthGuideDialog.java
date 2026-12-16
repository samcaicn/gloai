package com.bytedance.android.livesdk.authorize;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.authroutine.impl.UrlClick;
import com.bytedance.android.livesdk.config.AccountAuthConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CouponSilentAuthGuideDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010J\u001a\u00020KH\u0003J\n\u0010L\u001a\u0004\u0018\u00010MH\u0002J\b\u0010N\u001a\u000201H\u0016J\b\u0010O\u001a\u00020MH\u0002J\b\u0010P\u001a\u00020\u0007H\u0002J\u0012\u0010Q\u001a\u00020K2\b\u0010R\u001a\u0004\u0018\u00010SH\u0014J\b\u0010T\u001a\u00020KH\u0016J\b\u0010U\u001a\u00020KH\u0002R\u001d\u0010\t\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000e\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010!\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u000e\u001a\u0004\b\"\u0010\u0017R\u001d\u0010$\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000e\u001a\u0004\b%\u0010\u0017R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010)\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u000e\u001a\u0004\b*\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00102\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u000e\u001a\u0004\b3\u0010\fR\u001d\u00105\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\u000e\u001a\u0004\b6\u0010\fR\u001d\u00108\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u000e\u001a\u0004\b9\u0010\fR\u001d\u0010;\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u000e\u001a\u0004\b<\u0010\fR\u001d\u0010>\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\u000e\u001a\u0004\b?\u0010\fR\u001d\u0010A\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u000e\u001a\u0004\bB\u0010\fR\u001d\u0010D\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010\u000e\u001a\u0004\bE\u0010\fR\u001d\u0010G\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\u000e\u001a\u0004\bH\u0010\f¨\u0006V"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/CouponSilentAuthGuideDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "outContext", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "showProtocolCheck", "", "(Landroid/content/Context;Lorg/json/JSONObject;Z)V", "btnConfirm", "Landroid/widget/TextView;", "getBtnConfirm", "()Landroid/widget/TextView;", "btnConfirm$delegate", "Lkotlin/Lazy;", "cbProtocol", "Landroid/widget/CheckBox;", "getCbProtocol", "()Landroid/widget/CheckBox;", "cbProtocol$delegate", "douyinProtectTipsV1", "Landroid/view/View;", "getDouyinProtectTipsV1", "()Landroid/view/View;", "douyinProtectTipsV1$delegate", "douyinProtectTipsV2", "getDouyinProtectTipsV2", "douyinProtectTipsV2$delegate", "goldCount", "", "getGoldCount", "()J", "goldCount$delegate", "ivClose", "getIvClose", "ivClose$delegate", "llProtoContainer", "getLlProtoContainer", "llProtoContainer$delegate", "onCancelListener", "Landroid/view/View$OnClickListener;", "outsideArea", "getOutsideArea", "outsideArea$delegate", "getParams", "()Lorg/json/JSONObject;", "protocolConfirmDialog", "Lcom/bytedance/android/livesdk/authorize/SilentAuthProtocolDialog;", "rewardType", "", "tvAuthContent", "getTvAuthContent", "tvAuthContent$delegate", "tvAuthTitle", "getTvAuthTitle", "tvAuthTitle$delegate", "tvCouponInfo", "getTvCouponInfo", "tvCouponInfo$delegate", "tvCouponNum", "getTvCouponNum", "tvCouponNum$delegate", "tvGoldInfo", "getTvGoldInfo", "tvGoldInfo$delegate", "tvProtocol", "getTvProtocol", "tvProtocol$delegate", "tvServiceInfoV1", "getTvServiceInfoV1", "tvServiceInfoV1$delegate", "tvServiceInfoV2", "getTvServiceInfoV2", "tvServiceInfoV2$delegate", "doOauthImmediately", "", "getAuthTitle", "", "getLayoutId", "getProtocolText", "hasCoupon", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "show", "showProtocolDialog", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CouponSilentAuthGuideDialog extends com.bytedance.android.livesdk.widget.c {
    private int a;
    private final kotlin.g b;
    private final kotlin.g c;
    private final kotlin.g d;
    private final kotlin.g e;
    private final kotlin.g f;
    private final kotlin.g g;
    private final kotlin.g h;
    private final kotlin.g i;
    private final kotlin.g j;
    private final kotlin.g k;
    private final kotlin.g l;
    private final kotlin.g m;
    private final kotlin.g n;
    private final kotlin.g o;
    private final kotlin.g p;
    private final kotlin.g q;
    private final View.OnClickListener r;
    private SilentAuthProtocolDialog s;
    private final Context t;
    private final JSONObject u;
    private final boolean v;

    private final TextView a() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.b.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView b() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.c.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView c() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.d.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView d() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.e.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView e() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.f.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final View f() {
        return (View) ZeusTransformUtils.preCheckCast(this.g.a(), View.class, "com.byted.broadcast.lite");
    }

    private final View g() {
        return (View) ZeusTransformUtils.preCheckCast(this.h.a(), View.class, "com.byted.broadcast.lite");
    }

    private final TextView h() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.i.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final View i() {
        return (View) ZeusTransformUtils.preCheckCast(this.j.a(), View.class, "com.byted.broadcast.lite");
    }

    private final View j() {
        return (View) ZeusTransformUtils.preCheckCast(this.k.a(), View.class, "com.byted.broadcast.lite");
    }

    private final View k() {
        return (View) ZeusTransformUtils.preCheckCast(this.l.a(), View.class, "com.byted.broadcast.lite");
    }

    private final TextView l() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.m.a(), TextView.class, "com.byted.broadcast.lite");
    }

    private final TextView m() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.n.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckBox n() {
        return (CheckBox) ZeusTransformUtils.preCheckCast(this.o.a(), CheckBox.class, "com.byted.broadcast.lite");
    }

    private final TextView o() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.p.a(), TextView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long p() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.q.a(), Number.class, "com.byted.broadcast.lite")).longValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
            IHostCommerceServiceLive i = TTLiveSDKContext.getHostService().i();
            if (i != null) {
                try {
                    i.sendMessage(new JSONObject().put("applyNormalCoupon", true), (Function1) null);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<Long> {
        public static final g a = new g();

        g() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Long.valueOf(a());
        }

        public final long a() {
            IEnterConfigManager enterConfigManager;
            IEnterConfigManager.a a2;
            com.bytedance.android.live.room.m mVar = (com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite");
            if (mVar == null || (enterConfigManager = mVar.getEnterConfigManager()) == null || (a2 = enterConfigManager.a()) == null) {
                return 0L;
            }
            return a2.u();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CouponSilentAuthGuideDialog(android.content.Context r3, org.json.JSONObject r4, boolean r5) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.CouponSilentAuthGuideDialog.<init>(android.content.Context, org.json.JSONObject, boolean):void");
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<TextView> {
        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthTitle, "id", "tvAuthTitle")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<TextView> {
        m() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tvAuthContent, "id", "tvAuthContent")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<TextView> {
        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.btnConfirm, "id", "btnConfirm")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function0<TextView> {
        o() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_coupon_info, "id", "tv_coupon_info")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p extends kotlin.jvm.internal.m implements Function0<TextView> {
        p() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_coupon_num, "id", "tv_coupon_num")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<View> {
        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.outside_area, "id", "outside_area"));
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<View> {
        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close"));
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class r extends kotlin.jvm.internal.m implements Function0<TextView> {
        r() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tvProtocol, "id", "tvProtocol")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<View> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.llProtoContainer, "id", "llProtoContainer"));
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<View> {
        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.douyin_protect_tips_v1, "id", "douyin_protect_tips_v1"));
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<View> {
        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.douyin_protect_tips_v2, "id", "douyin_protect_tips_v2"));
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class s extends kotlin.jvm.internal.m implements Function0<TextView> {
        s() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_service_info_v1, "id", "tv_service_info_v1")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class t extends kotlin.jvm.internal.m implements Function0<TextView> {
        t() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_service_info_v2, "id", "tv_service_info_v2")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/CheckBox;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<CheckBox> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckBox invoke() {
            return (CheckBox) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.cbProtocol, "id", "cbProtocol")), CheckBox.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q extends kotlin.jvm.internal.m implements Function0<TextView> {
        q() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(CouponSilentAuthGuideDialog.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_gold_info, "id", "tv_gold_info")), TextView.class, "com.byted.broadcast.lite");
        }
    }

    public int getLayoutId() {
        JSONObject jSONObject = this.u;
        int optInt = jSONObject != null ? jSONObject.optInt("coupon_amount", 0) : 0;
        if (optInt > 0 && p() > 0) {
            this.a = 3;
            return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_gold_reward_coupon_silent_auth_confirm, "layout", "ttlive_dialog_gold_reward_coupon_silent_auth_confirm");
        }
        if (optInt == 0 && p() > 0) {
            this.a = 2;
            return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_gold_reward_silent_auth_confirm, "layout", "ttlive_dialog_gold_reward_silent_auth_confirm");
        }
        this.a = 1;
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_coupon_silent_auth_confirm, "layout", "ttlive_dialog_coupon_silent_auth_confirm");
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        JSONObject jSONObject = this.u;
        int optInt = jSONObject != null ? jSONObject.optInt("coupon_type", 0) : 0;
        JSONObject jSONObject2 = this.u;
        int optInt2 = jSONObject2 != null ? jSONObject2.optInt("coupon_threshold", 0) : 0;
        JSONObject jSONObject3 = this.u;
        int optInt3 = jSONObject3 != null ? jSONObject3.optInt("coupon_amount", 0) : 0;
        kotlin.n<String, String> a2 = CouponUtils.a.a(optInt, optInt2, optInt3);
        TextView a3 = a();
        if (a3 != null) {
            a3.setText(r());
        }
        TextView b2 = b();
        if (b2 != null) {
            b2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_silent_auth_guide_sub_content, "string", "ttlive_silent_auth_guide_sub_content")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView c2 = c();
        if (c2 != null) {
            int i2 = this.a;
            c2.setText((CharSequence) ((i2 == 2 || i2 == 3) ? ZeusTransformUtils.preCheckCast("关联抖音账号并领取", CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_coupon_silent_auth_dialog_confirm_auth, "string", "ttlive_coupon_silent_auth_dialog_confirm_auth")), CharSequence.class, "com.byted.broadcast.lite")));
        }
        if (this.a == 1) {
            TextView d2 = d();
            if (d2 != null) {
                d2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.a(), CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView e2 = e();
            if (e2 != null) {
                e2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.b(), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        if (this.a == 3) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(p() + "金币", CharSequence.class, "com.byted.broadcast.lite"));
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), 0, String.valueOf(p()).length(), 33);
            TextView o2 = o();
            if (o2 != null) {
                o2.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite"));
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(optInt3 + "元优惠券", CharSequence.class, "com.byted.broadcast.lite"));
            spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(16, true), 0, String.valueOf(optInt3).length(), 33);
            TextView d3 = d();
            if (d3 != null) {
                d3.setText((CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder2, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        int i3 = this.a;
        if (i3 == 2 || i3 == 3) {
            TextView l2 = l();
            if (l2 != null) {
                l2.setText((CharSequence) ZeusTransformUtils.preCheckCast("服务由抖音及其合作方提供，授权绑定抖音后可领取", CharSequence.class, "com.byted.broadcast.lite"));
            }
            TextView m2 = m();
            if (m2 != null) {
                m2.setText((CharSequence) ZeusTransformUtils.preCheckCast("服务由抖音及其合作方提供，授权绑定抖音后可领取", CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        View f2 = f();
        if (f2 != null) {
            f2.setOnClickListener(this.r);
        }
        View g2 = g();
        if (g2 != null) {
            g2.setOnClickListener(this.r);
        }
        TextView h2 = h();
        if (h2 != null) {
            h2.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView h3 = h();
        if (h3 != null) {
            h3.setText(s());
        }
        if (!this.v) {
            View i4 = i();
            if (i4 != null) {
                i4.setVisibility(8);
            }
            View g3 = g();
            if (g3 != null) {
                g3.setVisibility(8);
            }
            int i5 = this.a;
            if (i5 == 1) {
                View j2 = j();
                if (j2 != null) {
                    j2.setVisibility(8);
                }
                View k2 = k();
                if (k2 != null) {
                    k2.setVisibility(0);
                }
            } else if (i5 == 2 || i5 == 3) {
                View j3 = j();
                if (j3 != null) {
                    j3.setVisibility(0);
                }
                View k3 = k();
                if (k3 != null) {
                    k3.setVisibility(8);
                }
            }
        } else {
            int i6 = this.a;
            if (i6 == 2 || i6 == 3) {
                View j4 = j();
                if (j4 != null) {
                    j4.setVisibility(0);
                }
                View k4 = k();
                if (k4 != null) {
                    k4.setVisibility(8);
                }
            }
        }
        TextView c3 = c();
        if (c3 != null) {
            c3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new k(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CheckBox n = CouponSilentAuthGuideDialog.this.n();
            if ((n != null && n.isChecked()) || !CouponSilentAuthGuideDialog.this.v) {
                CouponSilentAuthGuideDialog.this.dismiss();
                CouponSilentAuthGuideDialog.this.t();
                NewAuthReport.a.a(true, true, true, "guide", CouponSilentAuthGuideDialog.this.q(), CouponSilentAuthGuideDialog.this.p() > 0);
            } else {
                CouponSilentAuthGuideDialog.this.dismiss();
                NewAuthReport.a.a(true, true, false, "guide", CouponSilentAuthGuideDialog.this.q(), CouponSilentAuthGuideDialog.this.p() > 0);
                CouponSilentAuthGuideDialog.this.u();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q() {
        int i2 = this.a;
        return i2 == 1 || i2 == 3;
    }

    private final CharSequence r() {
        int i2 = this.a;
        if (i2 != 2) {
            if (i2 == 3) {
                return (CharSequence) ZeusTransformUtils.preCheckCast("关联抖音，领取双重奖励", CharSequence.class, "com.byted.broadcast.lite");
            }
            return (CharSequence) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_coupon_silent_auth_guide_title, "string", "ttlive_coupon_silent_auth_guide_title")), CharSequence.class, "com.byted.broadcast.lite");
        }
        String str = "关联抖音，领取" + p() + "金币";
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor("#FE2C55")), 7, str.length(), 33);
        return (CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite");
    }

    private final CharSequence s() {
        String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_dy_auth_protocol_dialog_content, "string", "ttlive_dy_auth_protocol_dialog_content"));
        String string2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_guide_dy_user_agreement, "string", "ttlive_auth_guide_dy_user_agreement"));
        String string3 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_auth_guide_dy_privacy_policy, "string", "ttlive_auth_guide_dy_privacy_policy"));
        kotlin.jvm.internal.l.b(string, "fullLinkText");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(string2, "userAgreementText");
        int a2 = kotlin.e.n.a(charSequence, string2, 0, false, 6, (Object) null);
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(string3, "privacyPolicyText");
        int a3 = kotlin.e.n.a(charSequence2, string3, 0, false, 6, (Object) null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"));
        SettingKey<AccountAuthConfig> settingKey = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
        String g2 = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getG();
        SettingKey<AccountAuthConfig> settingKey2 = LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.ACCOUNT_AUTH_GUIDE");
        String h2 = ((AccountAuthConfig) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), AccountAuthConfig.class, "com.byted.broadcast.lite")).getH();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        spannableStringBuilder.setSpan(new UrlClick(context, h2), a3, string3.length() + a3, 33);
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "context");
        spannableStringBuilder.setSpan(new UrlClick(context2, g2), a2, string2.length() + a2, 33);
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context3, "context");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_4, "color", "ttlive_std_link_4"))), a3, string3.length() + a3, 33);
        Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context4, "context");
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_std_link_4, "color", "ttlive_std_link_4"))), a2, string2.length() + a2, 33);
        return (CharSequence) ZeusTransformUtils.preCheckCast(spannableStringBuilder, CharSequence.class, "com.byted.broadcast.lite");
    }

    /* compiled from: CouponSilentAuthGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.f$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CouponSilentAuthGuideDialog.this.dismiss();
            NewAuthReport newAuthReport = NewAuthReport.a;
            CheckBox n = CouponSilentAuthGuideDialog.this.n();
            newAuthReport.a(false, true, n != null ? n.isChecked() : false, "guide", CouponSilentAuthGuideDialog.this.q(), CouponSilentAuthGuideDialog.this.p() > 0);
        }
    }

    public void show() {
        super.show();
        NewAuthReport.a.a(true, "guide", q(), p() > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            return;
        }
        user.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setFromType(-1).setSource("silent_auth_guide").setCouponState(q()).setGoldCoinState(p() > 0).build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        SilentAuthProtocolDialog silentAuthProtocolDialog;
        if (this.s == null) {
            this.s = new SilentAuthProtocolDialog(this.t, q(), p() > 0);
        }
        SilentAuthProtocolDialog silentAuthProtocolDialog2 = this.s;
        if (silentAuthProtocolDialog2 != null && silentAuthProtocolDialog2.isShowing() && (silentAuthProtocolDialog = this.s) != null) {
            silentAuthProtocolDialog.dismiss();
        }
        SilentAuthProtocolDialog silentAuthProtocolDialog3 = this.s;
        if (silentAuthProtocolDialog3 != null) {
            silentAuthProtocolDialog3.show();
        }
    }
}
