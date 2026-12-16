package com.bytedance.android.livesdk.authorize;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: AuthorizeGuideService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010(\u001a\u00020)H&J\u0016\u0010*\u001a\u00020)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0004J\u001d\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0019H\u0000¢\u0006\u0002\b3J\u0010\u00104\u001a\u00020)2\u0006\u00105\u001a\u00020-H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u0012\u0010\u0016\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\fR\u0012\u0010!\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u001c\u0010#\u001a\u0004\u0018\u00010\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'\u0082\u0001\u0003678¨\u00069"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/BaseAuthorizeGuideItem;", "", "viewModel", "Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;Landroid/arch/lifecycle/LifecycleOwner;)V", "button", "Landroid/widget/TextView;", "getButton", "()Landroid/widget/TextView;", "setButton", "(Landroid/widget/TextView;)V", "buttonDoneStringId", "", "getButtonDoneStringId", "()I", "buttonStringId", "getButtonStringId", "content", "getContent", "setContent", "contentStringId", "getContentStringId", "itemView", "Landroid/view/ViewGroup;", "getItemView", "()Landroid/view/ViewGroup;", "setItemView", "(Landroid/view/ViewGroup;)V", IHostAction.BUNDLE_TITLE, "getTitle", "setTitle", "titleStringId", "getTitleStringId", "unavailableText", "getUnavailableText", "setUnavailableText", "getViewModel", "()Lcom/bytedance/android/livesdk/authorize/AuthorizeGuideViewModel;", "apply", "", "bindState", "observable", "Lio/reactivex/Observable;", "", "createItemView", "Landroid/view/View;", "layoutInflater", "Landroid/view/LayoutInflater;", "container", "createItemView$livesdk_release", "setItemDone", "done", "Lcom/bytedance/android/livesdk/authorize/NameVerifyItem;", "Lcom/bytedance/android/livesdk/authorize/ContentAuthorizeItem;", "Lcom/bytedance/android/livesdk/authorize/RelationshipAuthorizeItem;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class BaseAuthorizeGuideItem {
    private ViewGroup a;
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private final AuthorizeGuideViewModel f;
    private final LifecycleOwner g;

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract void i();

    /* compiled from: AuthorizeGuideService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<Boolean> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            BaseAuthorizeGuideItem baseAuthorizeGuideItem = BaseAuthorizeGuideItem.this;
            kotlin.jvm.internal.l.b(bool, "it");
            baseAuthorizeGuideItem.a(bool.booleanValue());
        }
    }

    private BaseAuthorizeGuideItem(AuthorizeGuideViewModel authorizeGuideViewModel, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        this.f = authorizeGuideViewModel;
        this.g = lifecycleOwner2;
    }

    public /* synthetic */ BaseAuthorizeGuideItem(AuthorizeGuideViewModel authorizeGuideViewModel, LifecycleOwner lifecycleOwner, kotlin.jvm.internal.g gVar) {
        this(authorizeGuideViewModel, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: j, reason: from getter */
    public final AuthorizeGuideViewModel getF() {
        return this.f;
    }

    /* renamed from: a, reason: from getter */
    public final TextView getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final TextView getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final TextView getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final TextView getE() {
        return this.e;
    }

    public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kotlin.jvm.internal.l.d(layoutInflater, "layoutInflater");
        kotlin.jvm.internal.l.d(viewGroup, "container");
        View inflate = ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_authorize_guide, "layout", "ttlive_item_authorize_guide"), viewGroup, false, "com.byted.broadcast.lite");
        if (inflate != null) {
            this.a = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate, ViewGroup.class, "com.byted.broadcast.lite");
            View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE));
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(e()), CharSequence.class, "com.byted.broadcast.lite"));
            this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
            View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.content, "id", "content"));
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(f()), CharSequence.class, "com.byted.broadcast.lite"));
            this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
            View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.button, "id", "button"));
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(g()), CharSequence.class, "com.byted.broadcast.lite"));
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.unavailable_text, "id", "unavailable_text")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(inflate, "layoutInflater.inflate(R…lable_text)\n            }");
            return inflate;
        }
        throw new u("null cannot be cast to non-null type android.view.ViewGroup");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthorizeGuideService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/authorize/BaseAuthorizeGuideItem$createItemView$1$3$1", "com/bytedance/android/livesdk/authorize/BaseAuthorizeGuideItem$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseAuthorizeGuideItem.this.i();
        }
    }

    public void a(boolean z) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setEnabled(!z);
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(!z ? g() : h()), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(Observable<Boolean> observable) {
        kotlin.jvm.internal.l.d(observable, "observable");
        ((y) ZeusTransformUtils.preCheckCast(observable.as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.g), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
    }
}
