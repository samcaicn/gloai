package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.m;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.InteractDialogPkPrecisionMatchPresenter;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleConverter;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: InteractPkPrecisionMatchFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00012B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\rH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00102\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020)H\u0016J\u0012\u0010*\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010+\u001a\u00020\u001bH\u0016J\u001a\u0010,\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010-\u001a\u00020\u001b2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\tH\u0002J\b\u00101\u001a\u00020\u001bH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/InteractDialogPkPrecisionMatchContract$View;", "Landroid/view/View$OnClickListener;", "()V", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mPrecisionMatchCloseDialog", "Lcom/bytedance/android/livesdk/widget/LiveDialog;", "mPrecisionMatchOn", "", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mRootView", "Landroid/view/View;", "mSupportBack", "mTopView", "Landroid/view/ViewGroup;", "presenter", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/presenter/InteractDialogPkPrecisionMatchPresenter;", "getHeight", "", "getSettingFrequency", "", "getSettingSex", "getTitle", "getTopView", "initTopView", "", "onClick", "view", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "savedInstanceState", "Landroid/os/Bundle;", "onGetPrecisionMatchSettingFailed", "exception", "", "onGetPrecisionMatchSettingSuccess", "anchorPrecisionMatchSettings", "Lcom/bytedance/android/livesdk/chatroom/interact/model/AnchorPrecisionMatchSettings;", "onUpdatePrecisionMatchSettingFailed", "onUpdatePrecisionMatchSettingSuccess", "onViewCreated", "setTagSelected", "textView", "Landroid/widget/TextView;", "isSelected", "updatePrecisionMatchSetting", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractPkPrecisionMatchFragment extends InteractDialogPkPrecisionMatchContract.b implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4949a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f4950b;

    /* renamed from: c, reason: collision with root package name */
    private InteractDialogPkPrecisionMatchPresenter f4951c;
    private Room d;
    private ViewGroup e;
    private View f;
    private com.bytedance.android.livesdk.widget.j h;
    private HashMap j;
    private boolean g = true;
    private boolean i = true;

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract.b
    public View a(int i2) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.j.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.j.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract.b
    public void a() {
        HashMap hashMap = this.j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract.b
    public void a(Throwable th) {
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public float getHeight() {
        return 432.0f;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public String getTitle() {
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract.b, com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$1$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4960a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4961b;

        d(HashMap hashMap, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4960a = hashMap;
            this.f4961b = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
            cVar.setValue(true);
            com.bytedance.ies.sdk.widgets.a aVar = this.f4961b.f4950b;
            if (aVar != null) {
                aVar.a("cmd_pk_precision_match_switch_change", 0);
            }
            this.f4961b.e();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$5$2", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$10"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4962a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4963b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4964c;

        e(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4962a = hashMap;
            this.f4963b = num;
            this.f4964c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eR;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
            cVar.setValue(this.f4963b);
            this.f4964c.e();
            th.printStackTrace();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$6$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$11"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4965a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4966b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4967c;

        f(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4965a = hashMap;
            this.f4966b = num;
            this.f4967c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eR;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
            cVar.setValue(2);
            this.f4967c.e();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$6$2", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$12"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4968a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4969b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4970c;

        g(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4968a = hashMap;
            this.f4969b = num;
            this.f4970c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eR;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
            cVar.setValue(this.f4969b);
            this.f4970c.e();
            th.printStackTrace();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$7$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$13"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4971a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4972b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4973c;

        h(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4971a = hashMap;
            this.f4972b = num;
            this.f4973c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eR;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
            cVar.setValue(3);
            this.f4973c.e();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$7$2", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$14"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4974a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4975b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4976c;

        i(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4974a = hashMap;
            this.f4975b = num;
            this.f4976c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eR;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
            cVar.setValue(this.f4975b);
            this.f4976c.e();
            th.printStackTrace();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$1$2", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4977a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4978b;

        j(HashMap hashMap, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4977a = hashMap;
            this.f4978b = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
            cVar.setValue(false);
            this.f4978b.e();
            th.printStackTrace();
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_open_bells_failure, "string", "ttlive_interact_pk_precision_match_open_bells_failure"));
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$2$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$3"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4979a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4980b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4981c;

        k(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4979a = hashMap;
            this.f4980b = num;
            this.f4981c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eQ;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
            cVar.setValue(1);
            this.f4981c.e();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$2$2", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$4"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4982a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4983b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4984c;

        l(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4982a = hashMap;
            this.f4983b = num;
            this.f4984c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eQ;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
            cVar.setValue(this.f4983b);
            this.f4984c.e();
            th.printStackTrace();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$3$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$5"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class m<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4985a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4986b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4987c;

        m(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4985a = hashMap;
            this.f4986b = num;
            this.f4987c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eQ;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
            cVar.setValue(2);
            this.f4987c.e();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$3$2", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$6"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class n<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4988a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4989b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4990c;

        n(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4988a = hashMap;
            this.f4989b = num;
            this.f4990c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eQ;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
            cVar.setValue(this.f4989b);
            this.f4990c.e();
            th.printStackTrace();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$4$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$7"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class o<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4991a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4992b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4993c;

        o(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4991a = hashMap;
            this.f4992b = num;
            this.f4993c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eQ;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
            cVar.setValue(3);
            this.f4993c.e();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$4$2", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$8"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class p<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4994a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4995b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4996c;

        p(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4994a = hashMap;
            this.f4995b = num;
            this.f4996c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eQ;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
            cVar.setValue(this.f4995b);
            this.f4996c.e();
            th.printStackTrace();
        }
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$onClick$1$5$1", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$$special$$inlined$let$lambda$9"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class q<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ HashMap f4997a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f4998b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InteractPkPrecisionMatchFragment f4999c;

        q(HashMap hashMap, Integer num, InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
            this.f4997a = hashMap;
            this.f4998b = num;
            this.f4999c = interactPkPrecisionMatchFragment;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eR;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
            cVar.setValue(1);
            this.f4999c.e();
        }
    }

    public static final /* synthetic */ void a(InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment, m.b bVar) {
        interactPkPrecisionMatchFragment.mDialog = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ com.bytedance.android.livesdk.widget.j b(InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment) {
        com.bytedance.android.livesdk.widget.j jVar = interactPkPrecisionMatchFragment.h;
        if (jVar == null) {
            kotlin.jvm.internal.l.c("mPrecisionMatchCloseDialog");
        }
        return jVar;
    }

    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$Companion;", "", "()V", "EFFECT_FIELD_ACCEPT_PRECISION_MATCH", "", "EFFECT_FIELD_PRECISION_MATCH_FREQUENCY", "EFFECT_FIELD_PRECISION_MATCH_PREFER_GENDER", "PK_PRECISION_MATCH_DIALOG_HEIGHT", "", "PRECISION_MATCH_FREQUENCY_HIGH", "PRECISION_MATCH_FREQUENCY_LOW", "PRECISION_MATCH_FREQUENCY_NORMAL", "PRECISION_MATCH_PREFER_GENDER_BOTH", "PRECISION_MATCH_PREFER_GENDER_FEMALE", "PRECISION_MATCH_PREFER_GENDER_MALE", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment;", "view", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/contract/LinkDialogContract$View;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "supportBack", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final InteractPkPrecisionMatchFragment a(m.b bVar, com.bytedance.ies.sdk.widgets.a aVar, boolean z) {
            m.b bVar2 = (m.b) ZeusTransformUtils.wrapperContextForParams(bVar, m.b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(aVar, "dataCenter");
            InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment = new InteractPkPrecisionMatchFragment();
            interactPkPrecisionMatchFragment.setPresenter((b.a) ZeusTransformUtils.preCheckCast(new InteractDialogPkPrecisionMatchPresenter((InteractDialogPkPrecisionMatchContract.b) ZeusTransformUtils.preCheckCast(interactPkPrecisionMatchFragment, InteractDialogPkPrecisionMatchContract.b.class, "com.byted.broadcast.lite")), b.a.class, "com.byted.broadcast.lite"));
            interactPkPrecisionMatchFragment.f4951c = new InteractDialogPkPrecisionMatchPresenter((InteractDialogPkPrecisionMatchContract.b) ZeusTransformUtils.preCheckCast(interactPkPrecisionMatchFragment, InteractDialogPkPrecisionMatchContract.b.class, "com.byted.broadcast.lite"));
            InteractPkPrecisionMatchFragment.a(interactPkPrecisionMatchFragment, bVar2);
            interactPkPrecisionMatchFragment.f4950b = aVar;
            interactPkPrecisionMatchFragment.i = z;
            interactPkPrecisionMatchFragment.d = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            return interactPkPrecisionMatchFragment;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        d();
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_interact_pk_precision_match, "layout", "ttlive_fragment_interact_pk_precision_match"), container, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "inflater.inflate(R.layou…_match, container, false)");
        this.f = inflate;
        if (inflate == null) {
            kotlin.jvm.internal.l.c("mRootView");
        }
        return inflate;
    }

    @Override // com.bytedance.android.live.core.f.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        InteractDialogPkPrecisionMatchContract.a aVar;
        User owner;
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e();
        VHeadView vHeadView = (VHeadView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_avatar, "id", "view_avatar")), VHeadView.class, "com.byted.broadcast.lite");
        Room room = this.d;
        com.bytedance.android.livesdk.chatroom.utils.l.b(vHeadView, (room == null || (owner = room.getOwner()) == null) ? null : owner.getAvatarThumb());
        Room room2 = this.d;
        if (room2 != null && (aVar = (InteractDialogPkPrecisionMatchContract.a) ZeusTransformUtils.preCheckCast(this.mPresenter, InteractDialogPkPrecisionMatchContract.a.class, "com.byted.broadcast.lite")) != null) {
            aVar.a(room2);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_both, "id", "tv_gender_both")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_male, "id", "tv_gender_male")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_female, "id", "tv_gender_female")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.cl_frequency_normal, "id", "cl_frequency_normal")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.cl_frequency_low, "id", "cl_frequency_low")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.cl_frequency_high, "id", "cl_frequency_high")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_open_bells, "id", "tv_open_bells")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        HashMap hashMap = new HashMap();
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
        Object value = cVar.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.ANC…EPT_PRECISION_MATCH.value");
        hashMap.put("is_on", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        hashMap.put("sex", b());
        hashMap.put("frequency", c());
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_banner_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.InteractDialogPkPrecisionMatchContract.b
    public void a(com.bytedance.android.livesdk.chatroom.g_.a_.g gVar) {
        kotlin.jvm.internal.l.d(gVar, "anchorPrecisionMatchSettings");
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
        cVar.setValue(Boolean.valueOf(gVar.a));
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.eQ;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
        cVar2.setValue(Integer.valueOf(gVar.b));
        com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.b.eR;
        kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
        cVar3.setValue(Integer.valueOf(gVar.c));
        e();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b.AbstractC0119b
    public ViewGroup getTopView() {
        ViewGroup viewGroup = this.e;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.c("mTopView");
        }
        return viewGroup;
    }

    private final void d() {
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_pk_precision_match_top, "layout", "ttlive_dialog_interact_pk_precision_match_top"), (ViewGroup) null, "com.byted.broadcast.lite");
        if (inflate == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate, ViewGroup.class, "com.byted.broadcast.lite");
        this.e = viewGroup;
        if (viewGroup == null) {
            kotlin.jvm.internal.l.c("mTopView");
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_back, "id", "ttlive_iv_back")), ImageView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(imageView, "mTopView.ttlive_iv_back");
        imageView.setVisibility(this.i ? 0 : 8);
        ViewGroup viewGroup2 = this.e;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.l.c("mTopView");
        }
        ((ImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_iv_back, "id", "ttlive_iv_back")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.l.c("mTopView");
        }
        ((TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup3, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_close, "id", "tv_close")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractPkPrecisionMatchFragment.this.mDialog.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPkPrecisionMatchFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_close_click", new Object[]{Room.class, s.class});
            InteractPkPrecisionMatchFragment interactPkPrecisionMatchFragment = InteractPkPrecisionMatchFragment.this;
            com.bytedance.android.livesdk.widget.j a2 = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(interactPkPrecisionMatchFragment.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(7).b(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_close_bells_dialog_title, "string", "ttlive_interact_pk_precision_match_close_bells_dialog_title")).c(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_close_bells_dialog_message, "string", "ttlive_interact_pk_precision_match_close_bells_dialog_message")).a(false).b(true).a(0, ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_close_bells_dialog_cancel, "string", "ttlive_interact_pk_precision_match_close_bells_dialog_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j.c.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    HashMap hashMap = new HashMap();
                    hashMap.put("click_content", "0");
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_close_window_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                    dialogInterface2.dismiss();
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a(1, ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_close_bells_dialog_confirm, "string", "ttlive_interact_pk_precision_match_close_bells_dialog_confirm"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j.c.2

                /* compiled from: InteractPkPrecisionMatchFragment.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$initTopView$2$2$1$1"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$c$2$a */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ HashMap f4957b;

                    a(HashMap hashMap) {
                        this.f4957b = hashMap;
                    }

                    public /* synthetic */ void accept(Object obj) {
                        a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
                        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
                        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
                        cVar.setValue(false);
                        com.bytedance.ies.sdk.widgets.a aVar = InteractPkPrecisionMatchFragment.this.f4950b;
                        if (aVar != null) {
                            aVar.a("cmd_pk_precision_match_switch_change", 0);
                        }
                        InteractPkPrecisionMatchFragment.this.e();
                    }
                }

                /* compiled from: InteractPkPrecisionMatchFragment.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/interact/fragment/InteractPkPrecisionMatchFragment$initTopView$2$2$1$2"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.c.j$c$2$b */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class b<T> implements Consumer<Throwable> {

                    /* renamed from: b, reason: collision with root package name */
                    final /* synthetic */ HashMap f4959b;

                    b(HashMap hashMap) {
                        this.f4959b = hashMap;
                    }

                    public /* synthetic */ void accept(Object obj) {
                        a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(Throwable th) {
                        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
                        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
                        cVar.setValue(true);
                        InteractPkPrecisionMatchFragment.this.e();
                        th.printStackTrace();
                        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pk_precision_match_close_bells_failure, "string", "ttlive_interact_pk_precision_match_close_bells_failure"));
                    }
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    HashMap hashMap = new HashMap();
                    hashMap.put("click_content", "1");
                    com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_close_window_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                    dialogInterface2.dismiss();
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
                    kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
                    cVar.setValue(false);
                    InteractPkPrecisionMatchFragment.this.e();
                    HashMap hashMap2 = new HashMap();
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("accept_precision_match", false);
                    Room room = InteractPkPrecisionMatchFragment.this.d;
                    if (room != null) {
                        LinkPKApi linkPKApi = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                        long id = room.getId();
                        User owner = room.getOwner();
                        kotlin.jvm.internal.l.b(owner, "it.owner");
                        ((ac) ZeusTransformUtils.preCheckCast(linkPKApi.updateAnchorBattleSetting(id, owner.getSecUid(), 6, (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(InteractPkPrecisionMatchFragment.this.autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(hashMap2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(hashMap2), Consumer.class, "com.byted.broadcast.lite"));
                    }
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a();
            kotlin.jvm.internal.l.b(a2, "LiveDialog.Builder(conte…                .create()");
            interactPkPrecisionMatchFragment.h = a2;
            if (InteractPkPrecisionMatchFragment.b(InteractPkPrecisionMatchFragment.this).isShowing()) {
                return;
            }
            InteractPkPrecisionMatchFragment.b(InteractPkPrecisionMatchFragment.this).show();
            com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_close_window", new Object[]{Room.class, s.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        TextView textView;
        TextView textView2;
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
        Object value = cVar.getValue();
        kotlin.jvm.internal.l.b(value, "LivePluginProperties.ANC…EPT_PRECISION_MATCH.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            ScrollView scrollView = (ScrollView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_precision_match_on, "id", "view_precision_match_on")), ScrollView.class, "com.byted.broadcast.lite");
            if (scrollView != null) {
                scrollView.setVisibility(0);
            }
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_precision_match_off, "id", "view_precision_match_off")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            ViewGroup viewGroup = this.e;
            if (viewGroup == null) {
                kotlin.jvm.internal.l.c("mTopView");
            }
            if (viewGroup != null && (textView2 = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_close, "id", "tv_close")), TextView.class, "com.byted.broadcast.lite")) != null) {
                textView2.setVisibility(0);
            }
        } else {
            ScrollView scrollView2 = (ScrollView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_precision_match_on, "id", "view_precision_match_on")), ScrollView.class, "com.byted.broadcast.lite");
            if (scrollView2 != null) {
                scrollView2.setVisibility(8);
            }
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.view_precision_match_off, "id", "view_precision_match_off")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.l.c("mTopView");
            }
            if (viewGroup2 != null && (textView = (TextView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup2, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.tv_close, "id", "tv_close")), TextView.class, "com.byted.broadcast.lite")) != null) {
                textView.setVisibility(8);
            }
        }
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.eQ;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 1) {
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_both, "id", "tv_gender_both")), TextView.class, "com.byted.broadcast.lite"), true);
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_male, "id", "tv_gender_male")), TextView.class, "com.byted.broadcast.lite"), false);
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_female, "id", "tv_gender_female")), TextView.class, "com.byted.broadcast.lite"), false);
        } else if (num != null && num.intValue() == 2) {
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_both, "id", "tv_gender_both")), TextView.class, "com.byted.broadcast.lite"), false);
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_male, "id", "tv_gender_male")), TextView.class, "com.byted.broadcast.lite"), true);
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_female, "id", "tv_gender_female")), TextView.class, "com.byted.broadcast.lite"), false);
        } else if (num != null && num.intValue() == 3) {
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_both, "id", "tv_gender_both")), TextView.class, "com.byted.broadcast.lite"), false);
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_male, "id", "tv_gender_male")), TextView.class, "com.byted.broadcast.lite"), false);
            a((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_female, "id", "tv_gender_female")), TextView.class, "com.byted.broadcast.lite"), true);
        }
        com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.b.eR;
        kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num2 != null && num2.intValue() == 1) {
            AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_normal_frequency, "id", "rb_normal_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton != null) {
                appCompatRadioButton.setChecked(true);
            }
            AppCompatRadioButton appCompatRadioButton2 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_low_frequency, "id", "rb_low_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton2 != null) {
                appCompatRadioButton2.setChecked(false);
            }
            AppCompatRadioButton appCompatRadioButton3 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_high_frequency, "id", "rb_high_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton3 != null) {
                appCompatRadioButton3.setChecked(false);
                return;
            }
            return;
        }
        if (num2 != null && num2.intValue() == 2) {
            AppCompatRadioButton appCompatRadioButton4 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_normal_frequency, "id", "rb_normal_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton4 != null) {
                appCompatRadioButton4.setChecked(false);
            }
            AppCompatRadioButton appCompatRadioButton5 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_low_frequency, "id", "rb_low_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton5 != null) {
                appCompatRadioButton5.setChecked(true);
            }
            AppCompatRadioButton appCompatRadioButton6 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_high_frequency, "id", "rb_high_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton6 != null) {
                appCompatRadioButton6.setChecked(false);
                return;
            }
            return;
        }
        if (num2 != null && num2.intValue() == 3) {
            AppCompatRadioButton appCompatRadioButton7 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_normal_frequency, "id", "rb_normal_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton7 != null) {
                appCompatRadioButton7.setChecked(false);
            }
            AppCompatRadioButton appCompatRadioButton8 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_low_frequency, "id", "rb_low_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton8 != null) {
                appCompatRadioButton8.setChecked(false);
            }
            AppCompatRadioButton appCompatRadioButton9 = (AppCompatRadioButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.rb_high_frequency, "id", "rb_high_frequency")), AppCompatRadioButton.class, "com.byted.broadcast.lite");
            if (appCompatRadioButton9 != null) {
                appCompatRadioButton9.setChecked(true);
            }
        }
    }

    private final void a(TextView textView, boolean z) {
        if (z) {
            if (textView != null) {
                textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_select, "drawable", "ttlive_bg_tag_pk_feedback_select"));
            }
            if (textView != null) {
                textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_selected, "color", "ttlive_pk_feedback_tag_selected")));
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_tag_pk_feedback_unselect, "drawable", "ttlive_bg_tag_pk_feedback_unselect"));
        }
        if (textView != null) {
            textView.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_pk_feedback_tag_unselected, "color", "ttlive_pk_feedback_tag_unselected")));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            if (kotlin.jvm.internal.l.a(view, (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_open_bells, "id", "tv_open_bells")), TextView.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eP;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANCHOR_ACCEPT_PRECISION_MATCH");
                cVar.setValue(true);
                e();
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("accept_precision_match", true);
                Room room = this.d;
                if (room != null) {
                    LinkPKApi linkPKApi = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                    long id = room.getId();
                    User owner = room.getOwner();
                    kotlin.jvm.internal.l.b(owner, "it.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(linkPKApi.updateAnchorBattleSetting(id, owner.getSecUid(), 6, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(hashMap, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new j(hashMap, this), Consumer.class, "com.byted.broadcast.lite"));
                }
                com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_restart", new Object[]{Room.class, s.class});
            } else if (kotlin.jvm.internal.l.a(view, (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_both, "id", "tv_gender_both")), TextView.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num != null && num.intValue() == 1) {
                    return;
                }
                com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Integer.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ao.c cVar4 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar4, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                cVar4.setValue(1);
                e();
                HashMap hashMap2 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("precision_match_prefer_gender", 1);
                Room room2 = this.d;
                if (room2 != null) {
                    LinkPKApi linkPKApi2 = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                    long id2 = room2.getId();
                    User owner2 = room2.getOwner();
                    kotlin.jvm.internal.l.b(owner2, "it.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(linkPKApi2.updateAnchorBattleSetting(id2, owner2.getSecUid(), 7, (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new k(hashMap2, num2, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new l(hashMap2, num2, this), Consumer.class, "com.byted.broadcast.lite"));
                }
            } else if (kotlin.jvm.internal.l.a(view, (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_male, "id", "tv_gender_male")), TextView.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar5 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar5, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(cVar5.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num3 != null && num3.intValue() == 2) {
                    return;
                }
                com.bytedance.android.livesdk.ao.c cVar6 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar6, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                Integer num4 = (Integer) ZeusTransformUtils.preCheckCast(cVar6.getValue(), Integer.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ao.c cVar7 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar7, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                cVar7.setValue(2);
                e();
                HashMap hashMap3 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).put("precision_match_prefer_gender", 2);
                Room room3 = this.d;
                if (room3 != null) {
                    LinkPKApi linkPKApi3 = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                    long id3 = room3.getId();
                    User owner3 = room3.getOwner();
                    kotlin.jvm.internal.l.b(owner3, "it.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(linkPKApi3.updateAnchorBattleSetting(id3, owner3.getSecUid(), 7, (Map) ZeusTransformUtils.preCheckCast(hashMap3, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new m(hashMap3, num4, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new n(hashMap3, num4, this), Consumer.class, "com.byted.broadcast.lite"));
                }
            } else if (kotlin.jvm.internal.l.a(view, (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gender_female, "id", "tv_gender_female")), TextView.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar8 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar8, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                Integer num5 = (Integer) ZeusTransformUtils.preCheckCast(cVar8.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num5 != null && num5.intValue() == 3) {
                    return;
                }
                com.bytedance.android.livesdk.ao.c cVar9 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar9, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                Integer num6 = (Integer) ZeusTransformUtils.preCheckCast(cVar9.getValue(), Integer.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ao.c cVar10 = com.bytedance.android.livesdk.ao.b.eQ;
                kotlin.jvm.internal.l.b(cVar10, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
                cVar10.setValue(3);
                e();
                HashMap hashMap4 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap4, Map.class, "com.byted.broadcast.lite")).put("precision_match_prefer_gender", 3);
                Room room4 = this.d;
                if (room4 != null) {
                    LinkPKApi linkPKApi4 = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                    long id4 = room4.getId();
                    User owner4 = room4.getOwner();
                    kotlin.jvm.internal.l.b(owner4, "it.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(linkPKApi4.updateAnchorBattleSetting(id4, owner4.getSecUid(), 7, (Map) ZeusTransformUtils.preCheckCast(hashMap4, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new o(hashMap4, num6, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new p(hashMap4, num6, this), Consumer.class, "com.byted.broadcast.lite"));
                }
            } else if (kotlin.jvm.internal.l.a(view, (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.cl_frequency_normal, "id", "cl_frequency_normal")), ConstraintLayout.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar11 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar11, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                Integer num7 = (Integer) ZeusTransformUtils.preCheckCast(cVar11.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num7 != null && num7.intValue() == 1) {
                    return;
                }
                com.bytedance.android.livesdk.ao.c cVar12 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar12, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                Integer num8 = (Integer) ZeusTransformUtils.preCheckCast(cVar12.getValue(), Integer.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ao.c cVar13 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar13, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                cVar13.setValue(1);
                e();
                HashMap hashMap5 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap5, Map.class, "com.byted.broadcast.lite")).put("precision_match_frequency", 1);
                Room room5 = this.d;
                if (room5 != null) {
                    LinkPKApi linkPKApi5 = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                    long id5 = room5.getId();
                    User owner5 = room5.getOwner();
                    kotlin.jvm.internal.l.b(owner5, "it.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(linkPKApi5.updateAnchorBattleSetting(id5, owner5.getSecUid(), 8, (Map) ZeusTransformUtils.preCheckCast(hashMap5, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new q(hashMap5, num8, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(hashMap5, num8, this), Consumer.class, "com.byted.broadcast.lite"));
                }
            } else if (kotlin.jvm.internal.l.a(view, (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.cl_frequency_low, "id", "cl_frequency_low")), ConstraintLayout.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar14 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar14, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                Integer num9 = (Integer) ZeusTransformUtils.preCheckCast(cVar14.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num9 != null && num9.intValue() == 2) {
                    return;
                }
                com.bytedance.android.livesdk.ao.c cVar15 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar15, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                Integer num10 = (Integer) ZeusTransformUtils.preCheckCast(cVar15.getValue(), Integer.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ao.c cVar16 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar16, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                cVar16.setValue(2);
                e();
                HashMap hashMap6 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap6, Map.class, "com.byted.broadcast.lite")).put("precision_match_frequency", 2);
                Room room6 = this.d;
                if (room6 != null) {
                    LinkPKApi linkPKApi6 = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                    long id6 = room6.getId();
                    User owner6 = room6.getOwner();
                    kotlin.jvm.internal.l.b(owner6, "it.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(linkPKApi6.updateAnchorBattleSetting(id6, owner6.getSecUid(), 8, (Map) ZeusTransformUtils.preCheckCast(hashMap6, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new f(hashMap6, num10, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(hashMap6, num10, this), Consumer.class, "com.byted.broadcast.lite"));
                }
            } else if (kotlin.jvm.internal.l.a(view, (ConstraintLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.cl_frequency_high, "id", "cl_frequency_high")), ConstraintLayout.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.ao.c cVar17 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar17, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                Integer num11 = (Integer) ZeusTransformUtils.preCheckCast(cVar17.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num11 != null && num11.intValue() == 3) {
                    return;
                }
                com.bytedance.android.livesdk.ao.c cVar18 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar18, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                Integer num12 = (Integer) ZeusTransformUtils.preCheckCast(cVar18.getValue(), Integer.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ao.c cVar19 = com.bytedance.android.livesdk.ao.b.eR;
                kotlin.jvm.internal.l.b(cVar19, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
                cVar19.setValue(3);
                e();
                HashMap hashMap7 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap7, Map.class, "com.byted.broadcast.lite")).put("precision_match_frequency", 3);
                Room room7 = this.d;
                if (room7 != null) {
                    LinkPKApi linkPKApi7 = (LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite");
                    long id7 = room7.getId();
                    User owner7 = room7.getOwner();
                    kotlin.jvm.internal.l.b(owner7, "it.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(linkPKApi7.updateAnchorBattleSetting(id7, owner7.getSecUid(), 8, (Map) ZeusTransformUtils.preCheckCast(hashMap7, Map.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDisposeWithTransformer(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new h(hashMap7, num12, this), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new i(hashMap7, num12, this), Consumer.class, "com.byted.broadcast.lite"));
                }
            }
            if (!kotlin.jvm.internal.l.a(view, (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_open_bells, "id", "tv_open_bells")), TextView.class, "com.byted.broadcast.lite"))) {
                HashMap hashMap8 = new HashMap();
                hashMap8.put("sex", b());
                hashMap8.put("frequency", c());
                com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_match_bell_banner_click", (Map) ZeusTransformUtils.preCheckCast(hashMap8, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
            }
        }
    }

    public final String b() {
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eQ;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 2) {
            return "1";
        }
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.eQ;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.ANC…ISION_MATCH_PREFER_GENDER");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
        return (num2 != null && num2.intValue() == 3) ? "2" : "0";
    }

    public final String c() {
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.eR;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 2) {
            return "1";
        }
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.eR;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.ANC…PRECISION_MATCH_FREQUENCY");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
        return (num2 != null && num2.intValue() == 3) ? "2" : "0";
    }
}
