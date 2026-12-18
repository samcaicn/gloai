package com.bytedance.android.livesdk.broadcast.view;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.LocationApi;
import com.bytedance.android.live.broadcast.api.model.WeightLocationResponse;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.uikit.dialog.b;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;
import kotlin.u;

/* compiled from: PreviewLocationView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 V2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001VB\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0011H\u0002J\u0006\u00104\u001a\u000202J\b\u00105\u001a\u00020(H\u0016J\u0006\u00106\u001a\u00020\u000bJ\b\u00107\u001a\u00020\u0019H\u0016J\u0012\u00108\u001a\u0002022\b\u00109\u001a\u0004\u0018\u00010:H\u0002J\u0018\u0010;\u001a\u0002022\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000bH\u0002J\u0012\u0010>\u001a\u0002022\b\u0010?\u001a\u0004\u0018\u00010(H\u0002J0\u0010@\u001a\u0002022\u0006\u0010A\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u000bH\u0002J\b\u0010F\u001a\u000202H\u0016J\b\u0010G\u001a\u000202H\u0016J\b\u0010H\u001a\u000202H\u0016J\b\u0010I\u001a\u000202H\u0014J\b\u0010J\u001a\u000202H\u0016J\u0010\u0010K\u001a\u0002022\u0006\u0010L\u001a\u00020\u0011H\u0002J\b\u0010M\u001a\u000202H\u0016J\b\u0010N\u001a\u000202H\u0003J\b\u0010O\u001a\u000202H\u0016J\u0010\u0010P\u001a\u0002022\u0006\u0010Q\u001a\u00020RH\u0002J\u0010\u0010S\u001a\u0002022\b\u0010?\u001a\u0004\u0018\u00010(J\b\u0010T\u001a\u000202H\u0002J\b\u0010U\u001a\u000202H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006W"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/view/PreviewLocationView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/live/broadcast/api/widget/IBroadcastLocationSelectListener;", "Lcom/bytedance/android/livesdk/openbroadcast/view/IBroadcastLocationView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cacheLatitude", "", "cacheLongitude", "checkState", "", "containerView", "Lcom/bytedance/android/livesdk/widget/roundcorner/RoundCornerFrameLayout;", "getContainerView", "()Lcom/bytedance/android/livesdk/widget/roundcorner/RoundCornerFrameLayout;", "setContainerView", "(Lcom/bytedance/android/livesdk/widget/roundcorner/RoundCornerFrameLayout;)V", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "firstAttached", "hasUpdateUser", "isSecretAccount", "ivLocation", "Landroid/widget/ImageView;", "getIvLocation", "()Landroid/widget/ImageView;", "setIvLocation", "(Landroid/widget/ImageView;)V", "mBundle", "Landroid/os/Bundle;", "textCity", "", "tvLocation", "Landroid/widget/TextView;", "getTvLocation", "()Landroid/widget/TextView;", "setTvLocation", "(Landroid/widget/TextView;)V", "changeCheckState", "", "check", "create", "getCurrentLocation", "getLayoutId", "getView", "handlePositionClick", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "initColor", "containerColor", "textColor", "initView", "bundle", "initViewSize", "width", "height", "corner", "textSize", "iconSize", "locationDialogCancel", "locationDialogDismiss", "locationDialogShow", "onAttachedToWindow", "onHideLocation", "onLocationSelect", "state", "onShowLocation", "readLocation", "release", "requestLocationName", "location", "Landroid/location/Location;", "setBundle", "showLocationRetainDialog", "updateLocation", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.view.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PreviewLocationView extends FrameLayout implements com.bytedance.android.live.broadcast.api.c.b {
    public static final a b = new a(null);
    private static PreviewLocationView n;
    protected View a;
    private String c;
    private double d;
    private double e;
    private boolean f;
    private boolean g;
    private boolean h;
    private Bundle i;
    private boolean j;
    private RoundCornerFrameLayout k;
    private ImageView l;
    private TextView m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Runnable {
        public static final g a = new g();

        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements Runnable {
        public static final h a = new h();

        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    public void e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012F\u0010\u0002\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/user/User;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/user/User$UserExtra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.b<User, User.b>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.b<User, User.b> bVar) {
            User user = bVar.data;
            kotlin.jvm.internal.l.b(user, "response.data");
            if (((User) ZeusTransformUtils.preCheckCast(user, User.class, "com.byted.broadcast.lite")).getSecret() == 1) {
                PreviewLocationView.this.g = true;
                if (PreviewLocationView.this.g) {
                    PreviewLocationView.this.getContentView().setAlpha(0.5f);
                } else {
                    PreviewLocationView.this.getContentView().setAlpha(1.0f);
                }
            }
            PreviewLocationView.this.h = true;
            if (PreviewLocationView.this.g) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PreviewLocationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                au.c(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.open_broadcast_location_forbid_for_secret_hint, "string", "open_broadcast_location_forbid_for_secret_hint")));
            } else {
                com.bytedance.android.livesdk.broadcast.dialog.h hVar = new com.bytedance.android.livesdk.broadcast.dialog.h((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PreviewLocationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.broadcast.api.c.b) ZeusTransformUtils.preCheckCast(PreviewLocationView.this, com.bytedance.android.live.broadcast.api.c.b.class, "com.byted.broadcast.lite"));
                hVar.a(true);
                hVar.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e("PreviewLocationWidget", th.toString(), th);
        }
    }

    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012F\u0010\u0002\u001aB\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005* \u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/user/User;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/live/base/model/user/User$UserExtra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<com.bytedance.android.live.network.response.b<User, User.b>> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.b<User, User.b> bVar) {
            User user = bVar.data;
            kotlin.jvm.internal.l.b(user, "response.data");
            if (((User) ZeusTransformUtils.preCheckCast(user, User.class, "com.byted.broadcast.lite")).getSecret() == 1) {
                PreviewLocationView.this.g = true;
                if (PreviewLocationView.this.g) {
                    PreviewLocationView.this.getContentView().setAlpha(0.5f);
                } else {
                    PreviewLocationView.this.getContentView().setAlpha(1.0f);
                }
            }
            PreviewLocationView.this.h = true;
        }
    }

    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e("PreviewLocationWidget", th.toString(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "resp", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/broadcast/api/model/WeightLocationResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<com.bytedance.android.live.network.response.d<s>> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<s> dVar) {
            PreviewLocationView previewLocationView = PreviewLocationView.this;
            String a = ((s) ZeusTransformUtils.preCheckCast(dVar.data, s.class, "com.byted.broadcast.lite")).a();
            if (a == null) {
                a = "";
            }
            previewLocationView.c = a;
            PreviewLocationView.this.b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<Throwable> {
        public static final l a = new l();

        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.b(th, "it");
            com.bytedance.android.live.core.b_.a.a(6, "PreviewLocationWidget", th.getStackTrace());
        }
    }

    public static final /* synthetic */ void a(PreviewLocationView previewLocationView, com.bytedance.android.live.base.model.user.h hVar) {
        previewLocationView.a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/view/PreviewLocationView$Companion;", "", "()V", "DISTANCE_ACCESS_LOCATION", "", "INTERVAL_ACCESS_LOCATION", "", "TAG", "", "cacheLocationView", "Lcom/bytedance/android/livesdk/broadcast/view/PreviewLocationView;", "getCacheLocationView", "()Lcom/bytedance/android/livesdk/broadcast/view/PreviewLocationView;", "setCacheLocationView", "(Lcom/bytedance/android/livesdk/broadcast/view/PreviewLocationView;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final PreviewLocationView a() {
            return PreviewLocationView.n;
        }

        public final void a(PreviewLocationView previewLocationView) {
            PreviewLocationView.n = previewLocationView;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreviewLocationView(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r0 = 0
            r2.<init>(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.view.PreviewLocationView.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreviewLocationView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r0 = 0
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.view.PreviewLocationView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreviewLocationView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            java.lang.String r3 = ""
            r2.c = r3
            r3 = 1
            r2.j = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.view.PreviewLocationView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.open_broadcast_module_location_city_show_layout, "layout", "open_broadcast_module_location_city_show_layout");
    }

    public final void setBundle(Bundle bundle) {
        this.i = bundle;
    }

    public final View getContentView() {
        View view = this.a;
        if (view == null) {
            kotlin.jvm.internal.l.c("contentView");
        }
        return view;
    }

    public final void setContentView(View view) {
        kotlin.jvm.internal.l.d(view, "<set-?>");
        this.a = view;
    }

    public final void f() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), getLayoutId(), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), true, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(cont…etLayoutId(), this, true)");
        this.a = inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0101  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.view.PreviewLocationView.onAttachedToWindow():void");
    }

    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        final /* synthetic */ PreviewLocationView a;
        final /* synthetic */ com.bytedance.android.live.base.model.user.h b;

        f(PreviewLocationView previewLocationView, com.bytedance.android.live.base.model.user.h hVar) {
            com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
            this.a = previewLocationView;
            this.b = hVar2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.log.h.a().a("location_mode_click", ak.a(new kotlin.n[]{t.a("live_type", "video_live"), t.a("button", "open")}), new Object[0]);
            PreviewLocationView.a(this.a, this.b);
        }
    }

    private final void a(com.bytedance.android.live.base.model.user.h hVar) {
        com.bytedance.android.live.base.model.user.h hVar2 = (com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite");
        if (!((IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite")).hostIsLogin()) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context");
            au.c(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.open_broadcast_location_view_need_auth, "string", "open_broadcast_location_view_need_auth")));
        } else if (!this.h) {
            if (ZeusTransformUtils.instanceOf(hVar2, User.class)) {
                ((ac) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(((User) ZeusTransformUtils.preCheckCast(hVar2, User.class, "com.byted.broadcast.lite")).getId()).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite")), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"));
            }
        } else if (this.g) {
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context2, "context");
            au.c(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.open_broadcast_location_forbid_for_secret_hint, "string", "open_broadcast_location_forbid_for_secret_hint")));
        } else {
            com.bytedance.android.livesdk.broadcast.dialog.h hVar3 = new com.bytedance.android.livesdk.broadcast.dialog.h((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.broadcast.api.c.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.broadcast.api.c.b.class, "com.byted.broadcast.lite"));
            hVar3.a(true);
            hVar3.show();
        }
    }

    private final void a(boolean z) {
        if (z) {
            if (com.bytedance.android.livesdk.ad.d.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.ACCESS_FINE_LOCATION")) {
                this.f = true;
                j();
                return;
            } else {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.app.Activity");
                }
                com.bytedance.android.livesdk.ad.f.a((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).a((Runnable) ZeusTransformUtils.preCheckCast(g.a, Runnable.class, "com.byted.broadcast.lite")).b((Runnable) ZeusTransformUtils.preCheckCast(h.a, Runnable.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.ad.b_.f) ZeusTransformUtils.preCheckCast(new i(), com.bytedance.android.livesdk.ad.b_.f.class, "com.byted.broadcast.lite"), "android.permission.ACCESS_FINE_LOCATION");
                return;
            }
        }
        k();
    }

    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0016¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/broadcast/view/PreviewLocationView$onLocationSelect$3", "Lcom/bytedance/android/livesdk/permission/interfaces/IPermissionRequestListener;", "onPermissionDenied", "", "permissions", "", "", "([Ljava/lang/String;)V", "onPermissionGrant", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements com.bytedance.android.livesdk.ad.b_.f {
        @Override // com.bytedance.android.livesdk.ad.b_.f
        public void b(String... strArr) {
            kotlin.jvm.internal.l.d(strArr, "permissions");
        }

        i() {
        }

        @Override // com.bytedance.android.livesdk.ad.b_.f
        public void a(String... strArr) {
            kotlin.jvm.internal.l.d(strArr, "permissions");
            PreviewLocationView.this.f = true;
            PreviewLocationView.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        Object systemService = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("location");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.location.LocationManager");
        }
        LocationManager locationManager = (LocationManager) ZeusTransformUtils.preCheckCast(systemService, LocationManager.class, "com.byted.broadcast.lite");
        List<String> providers = locationManager.getProviders(true);
        String str = "network";
        if (!providers.contains("network")) {
            if (!providers.contains("gps")) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                au.c(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.open_broadcast_prompt_location_setting, "string", "open_broadcast_prompt_location_setting")));
                ZeusTransformUtils.startActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), "com.byted.broadcast.lite");
                return;
            }
            str = "gps";
        }
        if (com.bytedance.android.livesdk.ad.d.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "android.permission.ACCESS_FINE_LOCATION")) {
            Location lastKnownLocation = locationManager.getLastKnownLocation(str);
            if (lastKnownLocation != null) {
                a(lastKnownLocation);
            } else {
                locationManager.requestLocationUpdates(str, 3000L, 3000.0f, (LocationListener) ZeusTransformUtils.preCheckCast(new j(), LocationListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J$\u0010\n\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/bytedance/android/livesdk/broadcast/view/PreviewLocationView$readLocation$1", "Landroid/location/LocationListener;", "onLocationChanged", "", "location", "Landroid/location/Location;", "onProviderDisabled", "provider", "", "onProviderEnabled", "onStatusChanged", "status", "", "extras", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements LocationListener {
        @Override // android.location.LocationListener
        public void onProviderDisabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String provider, int status, Bundle extras) {
        }

        j() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                PreviewLocationView.this.a(location);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Location location) {
        y yVar;
        Double[] a2 = com.bytedance.android.livesdk.utils.m.a(Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()));
        Double d2 = a2[0];
        kotlin.jvm.internal.l.b(d2, "gcj02[0]");
        this.d = d2.doubleValue();
        Double d3 = a2[1];
        kotlin.jvm.internal.l.b(d3, "gcj02[1]");
        this.e = d3.doubleValue();
        Observable compose = ((LocationApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(LocationApi.class), LocationApi.class, "com.byted.broadcast.lite")).getLightRoomLocation(String.valueOf(a2[0].doubleValue()), String.valueOf(a2[1].doubleValue())).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite"));
        if (compose == null || (yVar = (y) ZeusTransformUtils.preCheckCast(compose.as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        yVar.a((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(l.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public void a() {
        com.bytedance.android.livesdk.log.h.a().a("location_click", ak.a(new kotlin.n[]{t.a("live_type", "video_live"), t.a("button", "show")}), new Object[0]);
        a(true);
    }

    public void b() {
        com.bytedance.android.livesdk.log.h.a().a("location_click", ak.a(new kotlin.n[]{t.a("live_type", "video_live"), t.a("button", "hidden")}), new Object[0]);
        a(false);
    }

    public void c() {
        com.bytedance.android.livesdk.log.h.a().a("location_click", ak.a(new kotlin.n[]{t.a("live_type", "video_live"), t.a("button", "cancel")}), new Object[0]);
    }

    public void d() {
        com.bytedance.android.livesdk.log.h.a().a("location_show", ak.a(t.a("live_type", "video_live")), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        if (z) {
            View view = this.a;
            if (view == null) {
                kotlin.jvm.internal.l.c("contentView");
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.turn_on_location, "id", "turn_on_location")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "contentView.turn_on_location");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.c, CharSequence.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.V;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_LOCATION_VIEW_SHOW_STATE");
            cVar.setValue(1);
            return;
        }
        View view2 = this.a;
        if (view2 == null) {
            kotlin.jvm.internal.l.c("contentView");
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.turn_on_location, "id", "turn_on_location")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "contentView.turn_on_location");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.open_broadcast_show_location_text, "string", "open_broadcast_show_location_text")), CharSequence.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.ao.c<Integer> cVar2 = com.bytedance.android.livesdk.ao.b.V;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_LOCATION_VIEW_SHOW_STATE");
        cVar2.setValue(0);
    }

    /* renamed from: getContainerView, reason: from getter */
    public final RoundCornerFrameLayout getK() {
        return this.k;
    }

    public final void setContainerView(RoundCornerFrameLayout roundCornerFrameLayout) {
        this.k = roundCornerFrameLayout;
    }

    /* renamed from: getIvLocation, reason: from getter */
    public final ImageView getL() {
        return this.l;
    }

    public final void setIvLocation(ImageView imageView) {
        this.l = imageView;
    }

    /* renamed from: getTvLocation, reason: from getter */
    public final TextView getM() {
        return this.m;
    }

    public final void setTvLocation(TextView textView) {
        this.m = textView;
    }

    private final void a(Bundle bundle) {
        String string;
        String string2;
        View view = this.a;
        if (view == null) {
            kotlin.jvm.internal.l.c("contentView");
        }
        this.k = (RoundCornerFrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rcfl_container_broadcast_view, "id", "rcfl_container_broadcast_view")), RoundCornerFrameLayout.class, "com.byted.broadcast.lite");
        View view2 = this.a;
        if (view2 == null) {
            kotlin.jvm.internal.l.c("contentView");
        }
        this.l = (ImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.iv_location, "id", "iv_location")), ImageView.class, "com.byted.broadcast.lite");
        View view3 = this.a;
        if (view3 == null) {
            kotlin.jvm.internal.l.c("contentView");
        }
        this.m = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.turn_on_location, "id", "turn_on_location")), TextView.class, "com.byted.broadcast.lite");
        String str = "#0D161823";
        String str2 = "#161823";
        if (!(bundle != null ? bundle.getBoolean("disable_standard_mode", false) : false)) {
            int i2 = bundle != null ? bundle.getInt("mode_size") : 1;
            int i3 = bundle != null ? bundle.getInt("mode_color") : 1;
            float a2 = ay.a(112);
            float a3 = ay.a(28);
            float a4 = ay.a(4);
            float a5 = ay.a(12);
            int i4 = 15;
            if (i2 == 2) {
                a2 = ay.a(138);
                a3 = ay.a(36);
                a4 = ay.a(8);
                a5 = ay.a(16);
            } else if (i2 == 3) {
                a2 = ay.a(142);
                a3 = ay.a(44);
                a4 = ay.a(8);
                a5 = ay.a(16);
            } else {
                i4 = 13;
            }
            a((int) a2, (int) a3, (int) a4, i4, (int) a5);
            int parseColor = Color.parseColor("#0D161823");
            int parseColor2 = Color.parseColor("#161823");
            if (i3 == 2) {
                parseColor = Color.parseColor("#161823");
                parseColor2 = Color.parseColor("#FFFFFF");
            } else if (i3 == 3) {
                parseColor = Color.parseColor("#FFFFFF");
                parseColor2 = Color.parseColor("#161823");
            }
            a(parseColor, parseColor2);
            return;
        }
        int i5 = bundle != null ? bundle.getInt("view_width", 112) : 112;
        int i6 = bundle != null ? bundle.getInt("view_height", 28) : 28;
        int i7 = bundle != null ? bundle.getInt("view_corner", 4) : 4;
        int i8 = bundle != null ? bundle.getInt("view_font_size", 13) : 13;
        int i9 = bundle != null ? bundle.getInt("view_icon_size", 12) : 12;
        if (bundle != null && (string2 = bundle.getString("view_bg_color", "#0D161823")) != null) {
            str = string2;
        }
        if (bundle != null && (string = bundle.getString("view_font_color", "#161823")) != null) {
            str2 = string;
        }
        a((int) ay.a(i5), (int) ay.a(i6), (int) ay.a(i7), i8, (int) ay.a(i9));
        a(Color.parseColor(str), Color.parseColor(str2));
    }

    private final void a(int i2, int i3, int i4, int i5, int i6) {
        RoundCornerFrameLayout roundCornerFrameLayout = this.k;
        ViewGroup.LayoutParams layoutParams = roundCornerFrameLayout != null ? roundCornerFrameLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = i2;
        }
        if (layoutParams != null) {
            layoutParams.height = i3;
        }
        RoundCornerFrameLayout roundCornerFrameLayout2 = this.k;
        if (roundCornerFrameLayout2 != null) {
            roundCornerFrameLayout2.setLayoutParams(layoutParams);
        }
        RoundCornerFrameLayout roundCornerFrameLayout3 = this.k;
        if (roundCornerFrameLayout3 != null) {
            roundCornerFrameLayout3.a(i4, i4, i4, i4);
        }
        TextView textView = this.m;
        if (textView != null) {
            textView.setTextSize(2, i5);
        }
        ImageView imageView = this.l;
        ViewGroup.LayoutParams layoutParams2 = imageView != null ? imageView.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.width = i6;
        }
        if (layoutParams2 != null) {
            layoutParams2.height = i6;
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            imageView2.setLayoutParams(layoutParams2);
        }
    }

    private final void a(int i2, int i3) {
        RoundCornerFrameLayout roundCornerFrameLayout = this.k;
        if (roundCornerFrameLayout != null) {
            roundCornerFrameLayout.setBackgroundColor(i2);
        }
        TextView textView = this.m;
        if (textView != null) {
            textView.setTextColor(i3);
        }
        Drawable c2 = an.c(ZeusTransformUtils.mapRes(R.drawable.open_broadcast_module_location_icon, "drawable", "open_broadcast_module_location_icon"));
        if (c2 != null) {
            DrawableCompat.setTint(c2, i3);
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.setImageDrawable(c2);
            }
        }
    }

    private final void k() {
        new b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(ZeusTransformUtils.mapRes(R.string.open_broadcast_preview_close_location_hint, "string", "open_broadcast_preview_close_location_hint")).b(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(m.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(ZeusTransformUtils.mapRes(R.string.ttlive_confirm, "string", "ttlive_confirm"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new n(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b();
        com.bytedance.android.livesdk.log.h.a().a("location_cancel_page_show", ak.a(t.a("live_type", "video_live")), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m implements DialogInterface.OnClickListener {
        public static final m a = new m();

        m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            com.bytedance.android.livesdk.log.h.a().a("location_cancel_page_button_click", ak.a(new kotlin.n[]{t.a("live_type", "video_live"), t.a("button", "keep_on")}), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreviewLocationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.view.c$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n implements DialogInterface.OnClickListener {
        n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            PreviewLocationView.this.f = false;
            PreviewLocationView.this.b(false);
            com.bytedance.android.livesdk.log.h.a().a("location_cancel_page_button_click", ak.a(new kotlin.n[]{t.a("live_type", "video_live"), t.a("button", "off")}), new Object[0]);
            com.bytedance.android.livesdk.ao.c<Integer> cVar = com.bytedance.android.livesdk.ao.b.Z;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…E_LOCATION_EXPOSURE_COUNT");
            cVar.setValue(0);
        }
    }

    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite");
    }

    public void g() {
        com.bytedance.android.livesdk.user.f user;
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        a((iUserService == null || (user = iUserService.user()) == null) ? null : user.a());
    }

    public void h() {
        this.c = "";
        this.d = 0.0d;
        this.e = 0.0d;
        n = (PreviewLocationView) ZeusTransformUtils.preCheckCast((Object) null, PreviewLocationView.class, "com.byted.broadcast.lite");
    }

    public Bundle getCurrentLocation() {
        Bundle bundle = new Bundle();
        bundle.putString("city", this.c);
        bundle.putDouble("longitude", this.d);
        bundle.putDouble("latitude", this.e);
        return bundle;
    }
}
