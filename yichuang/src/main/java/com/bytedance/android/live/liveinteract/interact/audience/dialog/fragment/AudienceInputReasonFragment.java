package com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.aa;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.as;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestAppliedDialogV2;
import com.bytedance.android.live.liveinteract.interact.audience.log.InteractAudienceGuestLog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: AudienceInputReasonFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020!H\u0016J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001fH\u0002J\b\u0010)\u001a\u00020!H\u0002R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/fragment/AudienceInputReasonFragment;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "toast", "", "kotlin.jvm.PlatformType", "getToast", "()Ljava/lang/String;", "setToast", "(Ljava/lang/String;)V", "getLayoutId", "", "onAttachedToWindow", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onEnter", "", NotificationCompat.CATEGORY_EVENT, "submit", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudienceInputReasonFragment extends com.bytedance.android.livesdk.widget.CommonBottomDialog {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5407a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private CompositeDisposable f5408b;

    /* renamed from: c, reason: collision with root package name */
    private String f5409c;
    private com.bytedance.ies.sdk.widgets.a d;
    private Room e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceInputReasonFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5418b;

        f(int i) {
            this.f5418b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            aa.a((EditText) ZeusTransformUtils.preCheckCast(AudienceInputReasonFragment.this.findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite"));
            au.a(AudienceInputReasonFragment.this.getF5409c());
            AudienceInputReasonFragment.this.dismiss();
            if (this.f5418b == 4) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AudienceInputReasonFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "context");
                new InteractAudienceGuestAppliedDialogV2(context, AudienceInputReasonFragment.this.getD()).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceInputReasonFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AudienceInputReasonFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                InteractAudienceGuestLog interactAudienceGuestLog = InteractAudienceGuestLog.f5494a;
                String c2 = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c();
                l.b(c2, "it.prompt");
                interactAudienceGuestLog.d(c2);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AudienceInputReasonFragment(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, com.bytedance.android.livesdkapi.depend.model.live.Room r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "room"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3)
            r2.d = r4
            r2.e = r5
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.f5408b = r3
            int r3 = com.byted.broadcast.lite.R.string.ttlive_interact_reason_submit_success
            java.lang.String r4 = "string"
            java.lang.String r5 = "ttlive_interact_reason_submit_success"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r4, r5)
            java.lang.String r3 = com.bytedance.android.live.core.utils.an.a(r3)
            r2.f5409c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.AudienceInputReasonFragment.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getD() {
        return this.d;
    }

    /* compiled from: AudienceInputReasonFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/fragment/AudienceInputReasonFragment$Companion;", "", "()V", "MAX_COUNT", "", "MIN_COUNT", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* renamed from: a, reason: from getter */
    public final String getF5409c() {
        return this.f5409c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        String m = h.m();
        if (m == null) {
            m = "";
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(m, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0)) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "btnSubmit");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_submit_change, "string", "ttlive_interact_submit_change")), CharSequence.class, "com.byted.broadcast.lite"));
            this.f5409c = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_reason_change_success, "string", "ttlive_interact_reason_change_success"));
        }
        ((EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(m, CharSequence.class, "com.byted.broadcast.lite"));
        ((EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite")).setSelection(m.length());
        InputFilter inputFilter = (InputFilter) ZeusTransformUtils.preCheckCast(e.f5416a, InputFilter.class, "com.byted.broadcast.lite");
        EditText editText = (EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
        l.b(editText, "et");
        EditText editText2 = (EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
        l.b(editText2, "et");
        editText.setFilters(new InputFilter[]{editText2.getFilters()[0], inputFilter});
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tvCount, "id", "tvCount")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "tvCount");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_edit_reason_count, "string", "ttlive_interact_edit_reason_count"), String.valueOf(m.length())), CharSequence.class, "com.byted.broadcast.lite"));
        ((EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite")).addTextChangedListener((TextWatcher) ZeusTransformUtils.preCheckCast(new b(), TextWatcher.class, "com.byted.broadcast.lite"));
        ((EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite")).setOnKeyListener((View.OnKeyListener) ZeusTransformUtils.preCheckCast(new c(), View.OnKeyListener.class, "com.byted.broadcast.lite"));
        if (m.length() >= 5) {
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), TextView.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
        } else {
            ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), TextView.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_grey_btn, "drawable", "ttlive_bg_live_grey_btn"));
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        aa.b((EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AudienceInputReasonFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n \u0003*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "source", "kotlin.jvm.PlatformType", "start", "", "end", "dest", "Landroid/text/Spanned;", "dstart", "dend", "filter"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements InputFilter {

        /* renamed from: a, reason: collision with root package name */
        public static final e f5416a = new e();

        e() {
        }

        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
            String obj;
            String a2;
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            return (CharSequence) ((charSequence2 == null || (obj = charSequence2.toString()) == null || (a2 = n.a(obj, "\n", "", false, 4, (Object) null)) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: AudienceInputReasonFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/dialog/fragment/AudienceInputReasonFragment$onCreate$1", "Lcom/bytedance/android/live/core/utils/TextWatcherAdapter;", "onTextChanged", "", "s", "", "start", "", "before", "count", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends as {
        b() {
        }

        @Override // com.bytedance.android.live.core.utils.as, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            super.onTextChanged((CharSequence) ZeusTransformUtils.wrapperContextForParams(s, CharSequence.class, "com.byted.broadcast.lite"), start, before, count);
            EditText editText = (EditText) ZeusTransformUtils.preCheckCast(AudienceInputReasonFragment.this.findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
            l.b(editText, "et");
            Editable text = editText.getText();
            int length = text != null ? text.length() : 0;
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(AudienceInputReasonFragment.this.findViewById(ZeusTransformUtils.mapRes(R.id.tvCount, "id", "tvCount")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tvCount");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_edit_reason_count, "string", "ttlive_interact_edit_reason_count"), Integer.valueOf(length)), CharSequence.class, "com.byted.broadcast.lite"));
            if (length >= 25) {
                ((TextView) ZeusTransformUtils.preCheckCast(AudienceInputReasonFragment.this.findViewById(ZeusTransformUtils.mapRes(R.id.tvCount, "id", "tvCount")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#FFFE3824"));
            } else {
                ((TextView) ZeusTransformUtils.preCheckCast(AudienceInputReasonFragment.this.findViewById(ZeusTransformUtils.mapRes(R.id.tvCount, "id", "tvCount")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor("#57161823"));
            }
            if (length >= 5) {
                ((TextView) ZeusTransformUtils.preCheckCast(AudienceInputReasonFragment.this.findViewById(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), TextView.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_red_btn, "drawable", "ttlive_bg_live_red_btn"));
            } else {
                ((TextView) ZeusTransformUtils.preCheckCast(AudienceInputReasonFragment.this.findViewById(ZeusTransformUtils.mapRes(R.id.btnSubmit, "id", "btnSubmit")), TextView.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_grey_btn, "drawable", "ttlive_bg_live_grey_btn"));
            }
        }
    }

    /* compiled from: AudienceInputReasonFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n \u0004*\u0004\u0018\u00010\b0\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "keyCode", "", "<anonymous parameter 2>", "Landroid/view/KeyEvent;", "onKey"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnKeyListener {
        c() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            return AudienceInputReasonFragment.this.a(i);
        }
    }

    /* compiled from: AudienceInputReasonFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AudienceInputReasonFragment.this.c();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_inroom_guest_input_reason_v2, "layout", "ttlive_dialog_interact_inroom_guest_input_reason_v2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(int i) {
        if (i != 66) {
            return false;
        }
        c();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        EditText editText = (EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
        l.b(editText, "et");
        if (editText.getText().length() < 5) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_reason_too_short, "string", "ttlive_interact_reason_too_short"));
            InteractAudienceGuestLog interactAudienceGuestLog = InteractAudienceGuestLog.f5494a;
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_reason_too_short, "string", "ttlive_interact_reason_too_short"));
            l.b(a2, "ResUtil.getString(R.stri…nteract_reason_too_short)");
            interactAudienceGuestLog.d(a2);
            return;
        }
        InteractAudienceGuestLog.f5494a.d();
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        EditText editText2 = (EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
        l.b(editText2, "et");
        h.e(editText2.getText().toString());
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite");
        Room room = this.e;
        long longValue = (room != null ? Long.valueOf(room.getId()) : null).longValue();
        EditText editText3 = (EditText) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.et, "id", "et")), EditText.class, "com.byted.broadcast.lite");
        l.b(editText3, "et");
        Editable text = editText3.getText();
        Disposable subscribe = linkAudienceApi.updateApplyReason(longValue, currentScene, 1, text != null ? text.toString() : null).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(currentScene), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"));
        if (subscribe != null) {
            this.f5408b.add(subscribe);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getWindow() != null) {
            Window window = getWindow();
            l.b(window, "window");
            window.getDecorView().setPadding(0, 0, 0, 0);
            getWindow().setLayout(-1, -1);
            getWindow().setGravity(80);
            getWindow().setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            getWindow().setSoftInputMode(16);
            getWindow().clearFlags(1024);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.f5408b;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }
}
