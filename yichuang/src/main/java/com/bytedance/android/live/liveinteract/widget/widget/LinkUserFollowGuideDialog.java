package com.bytedance.android.live.liveinteract.widget.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: LinkUserFollowGuideDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001eB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0014H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkUserFollowGuideDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "linkerFollowStringGuideContent", "Lcom/bytedance/android/livesdkapi/depend/model/live/linker/LinkerFollowStrongGuideContent;", "linkUserFollowGuideCallback", "Lcom/bytedance/android/live/liveinteract/api/LinkUserFollowGuideCallback;", "dismissCallback", "Lcom/bytedance/android/live/liveinteract/widget/widget/LinkUserFollowGuideDialog$DismissCallback;", "(Landroid/content/Context;Landroid/arch/lifecycle/LifecycleOwner;Lcom/bytedance/android/livesdkapi/depend/model/live/linker/LinkerFollowStrongGuideContent;Lcom/bytedance/android/live/liveinteract/api/LinkUserFollowGuideCallback;Lcom/bytedance/android/live/liveinteract/widget/widget/LinkUserFollowGuideDialog$DismissCallback;)V", "identityText", "", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mTimeDown", "", "autoDismiss", "", "bind", "dismiss", "getLayoutId", "logFollow", "onClickFollow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "DismissCallback", "liveinteract-impl_release"}, LinkUserFollowGuideDialog = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkUserFollowGuideDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    private String a;
    private final int b;
    private CompositeDisposable c;
    private final LifecycleOwner d;
    private final LinkerFollowStrongGuideContent e;
    private final com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog f;
    private final a g;

    /* compiled from: LinkUserFollowGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkUserFollowGuideDialog$DismissCallback;", "", "dismiss", "", "liveinteract-impl_release"}, LinkUserFollowGuideDialog = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserFollowGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "sec", "apply", "(Ljava/lang/Long;)J"}, LinkUserFollowGuideDialog = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T, R> implements Function<T, R> {
        b() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
        }

        public final long a(Long l) {
            kotlin.jvm.internal.l.d(l, "sec");
            return LinkUserFollowGuideDialog.this.b - l.longValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserFollowGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, LinkUserFollowGuideDialog = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            if (l != null && l.longValue() == 1) {
                LinkUserFollowGuideDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserFollowGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "kotlin.jvm.PlatformType", "accept"}, LinkUserFollowGuideDialog = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<FollowPair> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public final void a(FollowPair followPair) {
            com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog kVar = LinkUserFollowGuideDialog.this.f;
            String a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_follow_back_to_user, "string", "ttlive_interact_follow_back_to_user"), new Object[]{LinkUserFollowGuideDialog.c(LinkUserFollowGuideDialog.this)});
            kotlin.jvm.internal.l.b(a, "ResUtil.getString(R.stri…ck_to_user, identityText)");
            kVar.a(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinkUserFollowGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, LinkUserFollowGuideDialog = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
                com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog kVar = LinkUserFollowGuideDialog.this.f;
                String c = ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c();
                kotlin.jvm.internal.l.b(c, "it.prompt");
                kVar.a(c);
                return;
            }
            com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog kVar2 = LinkUserFollowGuideDialog.this.f;
            String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LinkUserFollowGuideDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_follow_failed, "string", "ttlive_interact_follow_failed"));
            kotlin.jvm.internal.l.b(string, "context.getString(R.stri…e_interact_follow_failed)");
            kVar2.a(string);
        }
    }

    public static final /* synthetic */ String c(LinkUserFollowGuideDialog linkUserFollowGuideDialog) {
        String str = linkUserFollowGuideDialog.a;
        if (str == null) {
            kotlin.jvm.internal.l.c("identityText");
        }
        return str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LinkUserFollowGuideDialog(android.content.Context r3, androidx.lifecycle.LifecycleOwner r4, com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent r5, com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog r6, com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog.a r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            androidx.lifecycle.LifecycleOwner r4 = (androidx.lifecycle.LifecycleOwner) r4
            java.lang.Class<com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog> r0 = com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog r6 = (com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog) r6
            java.lang.Class<com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$a> r0 = com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog.a.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$a r7 = (com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog.a) r7
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "linkerFollowStringGuideContent"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "linkUserFollowGuideCallback"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "dismissCallback"
            kotlin.jvm.internal.l.d(r7, r0)
            r2.<init>(r3)
            r2.d = r4
            r2.e = r5
            r2.f = r6
            r2.g = r7
            r3 = 10
            r2.b = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog.<init>(android.content.Context, androidx.lifecycle.LifecycleOwner, com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerFollowStrongGuideContent, com.bytedance.android.live.liveinteract.api.LinkUserFollowGuideDialog, com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$a):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCanceledOnTouchOutside(true);
        ((Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btn_follow, "id", "btn_follow")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        a();
        d();
    }

    /* compiled from: LinkUserFollowGuideDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, LinkUserFollowGuideDialog = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.widget.widget.LinkUserFollowGuideDialog$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LinkUserFollowGuideDialog.this.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        if (this.e.fromUserType == UserType.ANCHOR.getF()) {
            String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor, "string", "ttlive_interact_anchor"));
            kotlin.jvm.internal.l.b(string, "context.getString(R.string.ttlive_interact_anchor)");
            this.a = string;
        } else if (this.e.fromUserType == UserType.AUDIENCE.getF()) {
            String string2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience, "string", "ttlive_interact_audience"));
            kotlin.jvm.internal.l.b(string2, "context.getString(R.stri…ttlive_interact_audience)");
            this.a = string2;
        }
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        User user = this.e.user;
        kotlin.jvm.internal.l.b(user, "linkerFollowStringGuideContent.user");
        com.bytedance.android.livesdk.chatroom.utils.l.b(hSImageView, user.getAvatarThumb());
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_userName, "id", "tv_userName")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "tv_userName");
        User user2 = this.e.user;
        kotlin.jvm.internal.l.b(user2, "linkerFollowStringGuideContent.user");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(user2.getNickName(), CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_identity, "id", "tv_identity")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView2, "tv_identity");
        String str = this.a;
        if (str == null) {
            kotlin.jvm.internal.l.c("identityText");
        }
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        com.bytedance.android.livesdk.user.b bVar;
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("live").setFromType(1).build()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), Observer.class, "com.byted.broadcast.lite"));
            return;
        }
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (currentRoom != null) {
            long roomId = currentRoom.getRoomId();
            b.c cVar = new b.c();
            User user2 = this.e.user;
            kotlin.jvm.internal.l.b(user2, "linkerFollowStringGuideContent.user");
            b.a aVar = (b.a) ZeusTransformUtils.preCheckCast(cVar.a(user2.getId()), b.a.class, "com.byted.broadcast.lite");
            User user3 = this.e.user;
            kotlin.jvm.internal.l.b(user3, "linkerFollowStringGuideContent.user");
            bVar = ((b.c) ZeusTransformUtils.preCheckCast(((b.a) ZeusTransformUtils.preCheckCast(aVar.b(user3.getUnionId()), b.a.class, "com.byted.broadcast.lite")).a(roomId), b.c.class, "com.byted.broadcast.lite")).c();
        } else {
            bVar = null;
        }
        ((y) ZeusTransformUtils.preCheckCast(user.a(bVar).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.d), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
        c();
        dismiss();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_link_user_follow_guide, "layout", "ttlive_dialog_link_user_follow_guide");
    }

    public void dismiss() {
        super.dismiss();
        this.g.d();
        this.c.dispose();
    }

    private final void c() {
        HashMap hashMap = new HashMap();
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.b((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), this.e.fromUserType);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "link_user_popup");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String a3 = l.-CC.a("from_room_id", com.bytedance.android.livesdk.log.h.a().a(s.class));
        kotlin.jvm.internal.l.b(a3, "Mob.getValue(Mob.KEY.INN…geSourceLog::class.java))");
        map.put("from_room_id", a3);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_follow", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    private final void d() {
        this.c.add(com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).take(this.b).map((Function) ZeusTransformUtils.preCheckCast(new b(), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite")));
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.c.isDisposed()) {
            return;
        }
        this.c.dispose();
    }
}
