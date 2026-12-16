package com.bytedance.android.live.liveinteract.pk.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.pk.ui.PkRandomPageTransformer;
import com.bytedance.android.live.liveinteract.pk.ui.PkRandomPagerAdapter;
import com.bytedance.android.live.liveinteract.pk.ui.RandomPkViewPager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.ap;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;

/* compiled from: PkRandomMatchDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J \u00101\u001a\u0002022\u0006\u00103\u001a\u00020.2\u0006\u00104\u001a\u00020.2\u0006\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u000208H\u0002J\u0012\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0012\u0010<\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0012\u0010=\u001a\u00020>2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J&\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010E\u001a\u000208H\u0016J\u001a\u0010F\u001a\u0002082\u0006\u0010G\u001a\u00020@2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u000e\u0010H\u001a\u0002082\u0006\u0010I\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\t¨\u0006J"}, d2 = {"Lcom/bytedance/android/live/liveinteract/pk/dialog/PkRandomMatchDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "MINUTE", "", "currentPage", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "disposables", "Lio/reactivex/disposables/CompositeDisposable;", "getDisposables", "()Lio/reactivex/disposables/CompositeDisposable;", "setDisposables", "(Lio/reactivex/disposables/CompositeDisposable;)V", "linkAutoMatchModel", "Lcom/bytedance/android/live/liveinteract/api/data/LinkAutoMatchModel;", "getLinkAutoMatchModel", "()Lcom/bytedance/android/live/liveinteract/api/data/LinkAutoMatchModel;", "setLinkAutoMatchModel", "(Lcom/bytedance/android/live/liveinteract/api/data/LinkAutoMatchModel;)V", "mName", "Landroid/widget/TextView;", "mPkRandomFlashChoiceDialog", "Lcom/bytedance/android/live/liveinteract/pk/dialog/PkRandomFlashChoiceDialog;", "getMPkRandomFlashChoiceDialog", "()Lcom/bytedance/android/live/liveinteract/pk/dialog/PkRandomFlashChoiceDialog;", "setMPkRandomFlashChoiceDialog", "(Lcom/bytedance/android/live/liveinteract/pk/dialog/PkRandomFlashChoiceDialog;)V", "mQuit", "mRandomPkViewPager", "Lcom/bytedance/android/live/liveinteract/pk/ui/RandomPkViewPager;", "mSubTitle", "mTitle", "mWait", "waitingTime", "getWaitingTime", "setWaitingTime", "formatDuration", "", "second", "", "getSpannable", "Landroid/text/SpannableString;", IHostAction.BUNDLE_TITLE, "value", "overTime", "", "hideKeyBoard", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDetach", "onViewCreated", "view", "updateWaitTime", "count", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.pk.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkRandomMatchDialog extends LiveDialogFragment {
    private LinkAutoMatchModel a;
    private int b;
    private int c = 60;
    private CompositeDisposable d = new CompositeDisposable();
    private int e = 2;
    private com.bytedance.ies.sdk.widgets.a f;
    private PkRandomFlashChoiceDialog g;
    private TextView h;
    private TextView i;
    private RandomPkViewPager j;
    private TextView k;
    private TextView l;
    private TextView m;
    private HashMap n;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this.n == null) {
            this.n = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.n.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: PkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            PkRandomMatchDialog pkRandomMatchDialog = PkRandomMatchDialog.this;
            pkRandomMatchDialog.b(pkRandomMatchDialog.getE() + 1);
            RandomPkViewPager b = PkRandomMatchDialog.b(PkRandomMatchDialog.this);
            if (b != null) {
                b.setCurrentItem(PkRandomMatchDialog.this.getE());
            }
        }
    }

    public static final /* synthetic */ RandomPkViewPager b(PkRandomMatchDialog pkRandomMatchDialog) {
        RandomPkViewPager randomPkViewPager = pkRandomMatchDialog.j;
        if (randomPkViewPager == null) {
            l.c("mRandomPkViewPager");
        }
        return randomPkViewPager;
    }

    public static final /* synthetic */ TextView c(PkRandomMatchDialog pkRandomMatchDialog) {
        TextView textView = pkRandomMatchDialog.k;
        if (textView == null) {
            l.c("mName");
        }
        return textView;
    }

    /* renamed from: a, reason: from getter */
    public final LinkAutoMatchModel getA() {
        return this.a;
    }

    public final void a(LinkAutoMatchModel linkAutoMatchModel) {
        this.a = linkAutoMatchModel;
    }

    public final void a(int i) {
        this.b = i;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final void b(int i) {
        this.e = i;
    }

    /* renamed from: c, reason: from getter */
    public final int getE() {
        return this.e;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.f = aVar;
    }

    /* renamed from: d, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getF() {
        return this.f;
    }

    public final void a(PkRandomFlashChoiceDialog pkRandomFlashChoiceDialog) {
        this.g = pkRandomFlashChoiceDialog;
    }

    /* renamed from: e, reason: from getter */
    public final PkRandomFlashChoiceDialog getG() {
        return this.g;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    /* compiled from: PkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            PkRandomMatchDialog.this.f();
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new a(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setGravity(80);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View inflate;
        l.d(inflater, "inflater");
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_PK_RANDOM_ENABLE_HIGH_SPEED_MATCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_PK_…M_ENABLE_HIGH_SPEED_MATCH");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_random_match, "layout", "ttlive_dialog_pk_random_match"), container, false, "com.byted.broadcast.lite");
        } else {
            inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_random_match_v2, "layout", "ttlive_dialog_pk_random_match_v2"), container, false, "com.byted.broadcast.lite");
        }
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", IHostAction.BUNDLE_TITLE));
        l.b(findViewById, "root.findViewById(R.id.title)");
        this.h = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.sub_title, "id", "sub_title"));
        l.b(findViewById2, "root.findViewById(R.id.sub_title)");
        this.i = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.vp, "id", "vp"));
        l.b(findViewById3, "root.findViewById(R.id.vp)");
        this.j = (RandomPkViewPager) ZeusTransformUtils.preCheckCast(findViewById3, RandomPkViewPager.class, "com.byted.broadcast.lite");
        View findViewById4 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name"));
        l.b(findViewById4, "root.findViewById(R.id.name)");
        this.k = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        View findViewById5 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.quit, "id", "quit"));
        l.b(findViewById5, "root.findViewById(R.id.quit)");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        View findViewById6 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.wait, "id", "wait"));
        l.b(findViewById6, "root.findViewById(R.id.wait)");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById6, TextView.class, "com.byted.broadcast.lite");
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "view.context");
        LayoutInflater from = LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        l.b(from, "LayoutInflater.from(context)");
        PkRandomPagerAdapter pkRandomPagerAdapter = new PkRandomPagerAdapter(context, from);
        LinkAutoMatchModel linkAutoMatchModel = this.a;
        if (linkAutoMatchModel != null) {
            pkRandomPagerAdapter.a(linkAutoMatchModel != null ? linkAutoMatchModel.getPreviewUserList() : null);
            RandomPkViewPager randomPkViewPager = this.j;
            if (randomPkViewPager == null) {
                l.c("mRandomPkViewPager");
            }
            randomPkViewPager.setClickable(false);
            RandomPkViewPager randomPkViewPager2 = this.j;
            if (randomPkViewPager2 == null) {
                l.c("mRandomPkViewPager");
            }
            randomPkViewPager2.setPageMargin(-((int) (an.b() / 1.25f)));
            RandomPkViewPager randomPkViewPager3 = this.j;
            if (randomPkViewPager3 == null) {
                l.c("mRandomPkViewPager");
            }
            randomPkViewPager3.setOffscreenPageLimit(2);
            RandomPkViewPager randomPkViewPager4 = this.j;
            if (randomPkViewPager4 == null) {
                l.c("mRandomPkViewPager");
            }
            RandomPkViewPager randomPkViewPager5 = this.j;
            if (randomPkViewPager5 == null) {
                l.c("mRandomPkViewPager");
            }
            randomPkViewPager4.setPageTransformer(false, (ViewPager.PageTransformer) ZeusTransformUtils.preCheckCast(new PkRandomPageTransformer((ViewPager) ZeusTransformUtils.preCheckCast(randomPkViewPager5, ViewPager.class, "com.byted.broadcast.lite")), ViewPager.PageTransformer.class, "com.byted.broadcast.lite"));
            RandomPkViewPager randomPkViewPager6 = this.j;
            if (randomPkViewPager6 == null) {
                l.c("mRandomPkViewPager");
            }
            randomPkViewPager6.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(pkRandomPagerAdapter, PagerAdapter.class, "com.byted.broadcast.lite"));
            RandomPkViewPager randomPkViewPager7 = this.j;
            if (randomPkViewPager7 == null) {
                l.c("mRandomPkViewPager");
            }
            randomPkViewPager7.setCurrentItem(this.e);
            c(this.b);
            if (linkAutoMatchModel.getPreviewUserList() != null && linkAutoMatchModel.getPreviewUserList().size() >= 3) {
                TextView textView = this.k;
                if (textView == null) {
                    l.c("mName");
                }
                if (textView != null) {
                    com.bytedance.android.live.liveinteract.api.data.a aVar = (com.bytedance.android.live.liveinteract.api.data.a) ZeusTransformUtils.preCheckCast(linkAutoMatchModel.getPreviewUserList().get(2), com.bytedance.android.live.liveinteract.api.data.a.class, "com.byted.broadcast.lite");
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(aVar != null ? aVar.a : null, CharSequence.class, "com.byted.broadcast.lite"));
                }
            }
        }
        Disposable subscribe = com.bytedance.android.livesdk.utils.c.b.a(2300L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        if (subscribe != null) {
            this.d.add(subscribe);
        }
        RandomPkViewPager randomPkViewPager8 = this.j;
        if (randomPkViewPager8 == null) {
            l.c("mRandomPkViewPager");
        }
        if (randomPkViewPager8 != null) {
            randomPkViewPager8.addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new c(), ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.l;
        if (textView2 == null) {
            l.c("mQuit");
        }
        textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        TextView textView3 = this.m;
        if (textView3 == null) {
            l.c("mWait");
        }
        textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: PkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/liveinteract/pk/dialog/PkRandomMatchDialog$onViewCreated$4", "Landroidx/viewpager/widget/ViewPager$SimpleOnPageChangeListener;", "onPageSelected", "", "position", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends ViewPager.SimpleOnPageChangeListener {
        c() {
        }

        public void onPageSelected(int position) {
            List previewUserList;
            TextView c;
            LinkAutoMatchModel a = PkRandomMatchDialog.this.getA();
            if (a == null || (previewUserList = a.getPreviewUserList()) == null || (c = PkRandomMatchDialog.c(PkRandomMatchDialog.this)) == null) {
                return;
            }
            com.bytedance.android.live.liveinteract.api.data.a aVar = (com.bytedance.android.live.liveinteract.api.data.a) ZeusTransformUtils.preCheckCast(previewUserList.get(position % previewUserList.size()), com.bytedance.android.live.liveinteract.api.data.a.class, "com.byted.broadcast.lite");
            c.setText((CharSequence) ZeusTransformUtils.preCheckCast(aVar != null ? aVar.a : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (com.bytedance.android.live.linkpk.c.h().bd) {
                SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_PK_RANDOM_ENABLE_HIGH_SPEED_MATCH;
                l.b(settingKey, "LiveSettingKeys.LIVE_PK_…M_ENABLE_HIGH_SPEED_MATCH");
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
                if (num != null && num.intValue() == 2) {
                    if (PkRandomMatchDialog.this.getA() != null) {
                        PkRandomMatchDialog.this.a(new PkRandomFlashChoiceDialog());
                        PkRandomFlashChoiceDialog g = PkRandomMatchDialog.this.getG();
                        if (g != null) {
                            g.a(PkRandomMatchDialog.this.getF());
                        }
                        PkRandomFlashChoiceDialog g2 = PkRandomMatchDialog.this.getG();
                        if (g2 != null) {
                            g2.a(PkRandomMatchDialog.this.getB());
                        }
                        PkRandomFlashChoiceDialog g3 = PkRandomMatchDialog.this.getG();
                        if (g3 != null) {
                            g3.a(PkRandomMatchDialog.this.getA());
                        }
                        PkRandomFlashChoiceDialog g4 = PkRandomMatchDialog.this.getG();
                        if (g4 != null) {
                            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PkRandomMatchDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                            g4.show(fragmentActivity != null ? fragmentActivity.getSupportFragmentManager() : null, "PkRandomFlashChoiceDialog");
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            HashMap hashMap = new HashMap();
            LinkAutoMatchModel a = PkRandomMatchDialog.this.getA();
            if (a != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("wait_time_left", String.valueOf(a.getExpectTime() - PkRandomMatchDialog.this.getB()));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("total_wait_time", String.valueOf(PkRandomMatchDialog.this.getB()));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("system_assign_wait_time", String.valueOf(a.getExpectTime()));
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("click_from", "wait_banner");
            h a2 = h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            a2.a("match_cancel_click", map, new Object[]{h.l(), Room.class, s.class, new com.bytedance.android.livesdk.u.c.i().a(300)});
            com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.a.a().b();
            PkRandomMatchDialog.this.dismiss();
        }
    }

    /* compiled from: PkRandomMatchDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.pk.a.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PkRandomMatchDialog.this.dismiss();
        }
    }

    public final void c(int i) {
        PkRandomFlashChoiceDialog pkRandomFlashChoiceDialog;
        this.b = i;
        LinkAutoMatchModel linkAutoMatchModel = this.a;
        if (linkAutoMatchModel != null) {
            if (linkAutoMatchModel.getExpectTime() >= this.b) {
                TextView textView = this.h;
                if (textView == null) {
                    l.c("mTitle");
                }
                SettingKey<ap> settingKey = LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG;
                l.b(settingKey, "LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG");
                String str = ((ap) ZeusTransformUtils.preCheckCast(settingKey.getValue(), ap.class, "com.byted.broadcast.lite")).b;
                l.b(str, "LiveConfigSettingKeys.LI…CONFIG.value.mWaitingTile");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a(str, a(linkAutoMatchModel.getExpectTime() - this.b), false), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView2 = this.i;
                if (textView2 == null) {
                    l.c("mSubTitle");
                }
                SettingKey<ap> settingKey2 = LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG;
                l.b(settingKey2, "LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((ap) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), ap.class, "com.byted.broadcast.lite")).c, CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                TextView textView3 = this.h;
                if (textView3 == null) {
                    l.c("mTitle");
                }
                SettingKey<ap> settingKey3 = LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG;
                l.b(settingKey3, "LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG");
                String str2 = ((ap) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), ap.class, "com.byted.broadcast.lite")).d;
                l.b(str2, "LiveConfigSettingKeys.LI…CONFIG.value.mWaitedTitle");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(a(str2, String.valueOf(this.b), true), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView4 = this.i;
                if (textView4 == null) {
                    l.c("mSubTitle");
                }
                SettingKey<ap> settingKey4 = LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG;
                l.b(settingKey4, "LiveConfigSettingKeys.LIVE_RANDOM_PK_TITLE_CONFIG");
                textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(((ap) ZeusTransformUtils.preCheckCast(settingKey4.getValue(), ap.class, "com.byted.broadcast.lite")).e, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        PkRandomFlashChoiceDialog pkRandomFlashChoiceDialog2 = this.g;
        if (pkRandomFlashChoiceDialog2 == null || !pkRandomFlashChoiceDialog2.isShowing() || (pkRandomFlashChoiceDialog = this.g) == null) {
            return;
        }
        pkRandomFlashChoiceDialog.a(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null) {
            return;
        }
        Dialog dialog2 = getDialog();
        l.b(dialog2, "getDialog()");
        View currentFocus = dialog2.getCurrentFocus();
        if (currentFocus == null || (inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public void onDetach() {
        super.onDetach();
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    private final String a(long j) {
        int i = this.c;
        long j2 = j / i;
        long j3 = j % i;
        z zVar = z.a;
        Locale locale = Locale.CHINA;
        l.b(locale, "Locale.CHINA");
        String format = String.format(locale, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j3)}, 2));
        l.c(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    private final SpannableString a(String str, String str2, boolean z) {
        z zVar = z.a;
        String format = String.format(str, Arrays.copyOf(new Object[]{str2}, 1));
        l.c(format, "java.lang.String.format(format, *args)");
        SpannableString spannableString = new SpannableString((CharSequence) ZeusTransformUtils.preCheckCast(format, CharSequence.class, "com.byted.broadcast.lite"));
        int b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(format, CharSequence.class, "com.byted.broadcast.lite"), str2, 0, false, 6, (Object) null);
        if (b2 >= 0) {
            if (z) {
                spannableString.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_std_brand, "color", "ttlive_std_brand"))), b2, str2.length() + b2 + 1, 33);
            } else {
                spannableString.setSpan(new ForegroundColorSpan(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_std_brand, "color", "ttlive_std_brand"))), b2, str2.length() + b2, 33);
            }
        }
        return spannableString;
    }
}
