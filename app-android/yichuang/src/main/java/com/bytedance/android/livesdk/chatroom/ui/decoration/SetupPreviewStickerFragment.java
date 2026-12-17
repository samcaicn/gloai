package com.bytedance.android.livesdk.chatroom.ui.decoration;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.as;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.LiveEditText;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.aq;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.livesdkapi.util.KotlinExtsKt;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.w;
import kotlin.t;

/* compiled from: SetupPreviewStickerFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001f\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u00162\u0006\u0010!\u001a\u00020\u0004H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0003J\b\u0010#\u001a\u00020\u0014H\u0002J\b\u0010$\u001a\u00020\u0014H\u0002J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/decoration/SetupPreviewStickerFragment;", "Landroidx/fragment/app/Fragment;", "()V", "canEdit", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "selectedComposeText", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration$TextComposeOption;", FileUtils.STICKER, "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "textOptions", "", "textWatcher", "Landroid/text/TextWatcher;", "getTextWatcher", "()Landroid/text/TextWatcher;", "textWatcher$delegate", "Lkotlin/Lazy;", "initSelectionFromDraftOrDefault", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "setOptionTextSelected", "item", "selected", "updateEditTextCountIndicator", "updateInputLayoutVisibility", "updatePreviewHintTitle", "updateStickerPreview", "textCompose", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SetupPreviewStickerFragment extends Fragment {
    public static final a a = new a(null);
    private RoomDecoration b;
    private boolean e;
    private com.bytedance.ies.sdk.widgets.a f;
    private HashMap h;
    private List<? extends RoomDecoration.TextComposeOption> c = s.a();
    private RoomDecoration.TextComposeOption d = new RoomDecoration.TextComposeOption();
    private final kotlin.g g = KotlinExtsKt.mainThreadLazy((Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, "com.byted.broadcast.lite"));

    private final TextWatcher b() {
        return (TextWatcher) ZeusTransformUtils.preCheckCast(this.g.a(), TextWatcher.class, "com.byted.broadcast.lite");
    }

    public View a(int i) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.h.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    public static final /* synthetic */ void a(SetupPreviewStickerFragment setupPreviewStickerFragment, List list) {
        setupPreviewStickerFragment.c = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    /* compiled from: SetupPreviewStickerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/livesdk/chatroom/ui/decoration/SetupPreviewStickerFragment$textWatcher$2$1", "invoke", "()Lcom/bytedance/android/livesdk/chatroom/ui/decoration/SetupPreviewStickerFragment$textWatcher$2$1;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<AnonymousClass1> {
        f() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.livesdk.chatroom.ui.b.b$f$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new as() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.b.f.1
                public void afterTextChanged(Editable s) {
                    Editable editable = (Editable) ZeusTransformUtils.wrapperContextForParams(s, Editable.class, "com.byted.broadcast.lite");
                    if (editable != null) {
                        String obj = editable.toString();
                        int c = com.bytedance.android.livesdk.chatroom.presenter.b.c(SetupPreviewStickerFragment.this.b);
                        if (editable.length() > c) {
                            obj = ((CharSequence) ZeusTransformUtils.preCheckCast(editable, CharSequence.class, "com.byted.broadcast.lite")).subSequence(0, c).toString();
                            ((LiveEditText) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite")).setText((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, "com.byted.broadcast.lite"));
                        }
                        SetupPreviewStickerFragment.this.a(SetupPreviewStickerFragment.this.d);
                        SetupPreviewStickerFragment.this.e();
                        ((LiveEditText) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite")).setSelection(obj.length());
                    }
                }
            };
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        if (container != null) {
            return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_setup_preview_sticker, "layout", "ttlive_fragment_setup_preview_sticker"), container, false, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        GridView gridView = (GridView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gridTextCategories, "id", "gridTextCategories")), GridView.class, "com.byted.broadcast.lite");
        l.b(gridView, "gridTextCategories");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(requireContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.c, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(ak.a(t.a(IHostAction.BUNDLE_TITLE, ((RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite")).getTitle())));
        }
        gridView.setAdapter((ListAdapter) ZeusTransformUtils.preCheckCast(new SimpleAdapter(context, (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_item_sticker_text_category, "layout", "ttlive_item_sticker_text_category"), new String[]{IHostAction.BUNDLE_TITLE}, new int[]{android.R.id.text1}), ListAdapter.class, "com.byted.broadcast.lite"));
        ((GridView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gridTextCategories, "id", "gridTextCategories")), GridView.class, "com.byted.broadcast.lite")).setOnItemClickListener((AdapterView.OnItemClickListener) ZeusTransformUtils.preCheckCast(new c(), AdapterView.OnItemClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.stickerPreviousStep, "id", "stickerPreviousStep")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(view), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.stickerSetupComplete, "id", "stickerSetupComplete")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        c();
    }

    /* compiled from: SetupPreviewStickerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0002\b\u0003 \u0004*\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "parent", "Landroid/widget/AdapterView;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/View;", "position", "", "<anonymous parameter 3>", "", "onItemClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements AdapterView.OnItemClickListener {
        c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            SetupPreviewStickerFragment setupPreviewStickerFragment = SetupPreviewStickerFragment.this;
            setupPreviewStickerFragment.d = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(setupPreviewStickerFragment.c.get(i), RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
            l.b(adapterView, "parent");
            int childCount = adapterView.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                SetupPreviewStickerFragment.this.a(adapterView.getChildAt(i2), i2 == i);
                i2++;
            }
        }
    }

    /* compiled from: SetupPreviewStickerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        final /* synthetic */ View b;

        d(View view) {
            this.b = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.animate().translationX(this.b.getWidth()).setDuration(300L).withEndAction((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.b.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    SetupPreviewStickerFragment.this.getChildFragmentManager().beginTransaction().remove((Fragment) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this, Fragment.class, "com.byted.broadcast.lite")).commit();
                }
            }, Runnable.class, "com.byted.broadcast.lite")).start();
        }
    }

    /* compiled from: SetupPreviewStickerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RoomDecoration roomDecoration = SetupPreviewStickerFragment.this.b;
            if (roomDecoration != null) {
                if (SetupPreviewStickerFragment.this.d.isTimeText() || SetupPreviewStickerFragment.this.d.isCustomEdit()) {
                    if (SetupPreviewStickerFragment.this.d.isCustomEdit()) {
                        RoomDecoration.TextComposeOption textComposeOption = SetupPreviewStickerFragment.this.d;
                        LiveEditText liveEditText = (LiveEditText) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite");
                        l.b(liveEditText, "editTextInput");
                        textComposeOption.customText = String.valueOf(liveEditText.getText());
                    }
                } else {
                    roomDecoration.setContent(SetupPreviewStickerFragment.this.d.getContent());
                    SetupPreviewStickerFragment.this.d.customText = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
                }
                roomDecoration.selectedComposeOption = SetupPreviewStickerFragment.this.d;
                com.bytedance.android.livesdk.ak.a.a().a(new aq(roomDecoration));
                Fragment parentFragment = SetupPreviewStickerFragment.this.getParentFragment();
                DialogFragment dialogFragment = (DialogFragment) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parentFragment, DialogFragment.class) ? parentFragment : null, DialogFragment.class, "com.byted.broadcast.lite");
                if (dialogFragment != null) {
                    dialogFragment.dismiss();
                }
            }
        }
    }

    private final void c() {
        Object obj;
        Object obj2;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("extra_compose_title") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("extra_compose_content") : null;
        w.b bVar = new w.b();
        boolean z = false;
        bVar.a = 0;
        RoomDecoration roomDecoration = this.b;
        if (roomDecoration != null) {
            List list = roomDecoration.textComposeOptions;
            l.b(list, "options");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                RoomDecoration.TextComposeOption textComposeOption = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(obj, RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
                l.b(textComposeOption, "it");
                if (textComposeOption.isCustomEdit()) {
                    break;
                }
            }
            RoomDecoration.TextComposeOption textComposeOption2 = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(obj, RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                RoomDecoration.TextComposeOption textComposeOption3 = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(obj2, RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
                l.b(textComposeOption3, "it");
                if (textComposeOption3.isTimeText() && l.a(textComposeOption3.getTitle(), string)) {
                    break;
                }
            }
            RoomDecoration.TextComposeOption textComposeOption4 = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(obj2, RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
            if (textComposeOption4 != null) {
                bVar.a = list.indexOf(textComposeOption4);
            } else {
                int i = 0;
                for (Object obj3 : (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")) {
                    int i2 = i + 1;
                    if (i < 0) {
                        s.b();
                    }
                    RoomDecoration.TextComposeOption textComposeOption5 = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(obj3, RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
                    l.b(textComposeOption5, "option");
                    if (l.a(textComposeOption5.getContent(), string2)) {
                        bVar.a = i;
                        z = true;
                    }
                    i = i2;
                }
                if (!z && textComposeOption2 != null) {
                    bVar.a = list.indexOf(textComposeOption2);
                }
            }
        }
        int size = ((Collection) ZeusTransformUtils.preCheckCast(this.c, Collection.class, "com.byted.broadcast.lite")).size();
        int i3 = bVar.a;
        if (i3 >= 0 && size > i3) {
            w.d dVar = new w.d();
            dVar.a = (ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast((Object) null, ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite");
            dVar.a = (ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(new b(bVar, string2, dVar), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite");
            GridView gridView = (GridView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gridTextCategories, "id", "gridTextCategories")), GridView.class, "com.byted.broadcast.lite");
            l.b(gridView, "gridTextCategories");
            gridView.getViewTreeObserver().addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(dVar.a, ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SetupPreviewStickerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onGlobalLayout"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ w.b b;
        final /* synthetic */ String c;
        final /* synthetic */ w.d d;

        b(w.b bVar, String str, w.d dVar) {
            this.b = bVar;
            this.c = str;
            this.d = dVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            View childAt = ((GridView) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.gridTextCategories, "id", "gridTextCategories")), GridView.class, "com.byted.broadcast.lite")).getChildAt(this.b.a);
            if (childAt != null) {
                SetupPreviewStickerFragment setupPreviewStickerFragment = SetupPreviewStickerFragment.this;
                setupPreviewStickerFragment.d = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast(setupPreviewStickerFragment.c.get(this.b.a), RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
                SetupPreviewStickerFragment.this.f();
                if (SetupPreviewStickerFragment.this.d.isCustomEdit()) {
                    LiveEditText liveEditText = (LiveEditText) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite");
                    String str = this.c;
                    liveEditText.setText((CharSequence) (str != null ? ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite") : ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite")));
                }
                SetupPreviewStickerFragment.this.a(childAt, true);
                GridView gridView = (GridView) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.gridTextCategories, "id", "gridTextCategories")), GridView.class, "com.byted.broadcast.lite");
                l.b(gridView, "gridTextCategories");
                gridView.getViewTreeObserver().removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this.d.a, ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RoomDecoration.TextComposeOption textComposeOption) {
        String content;
        String g2;
        if (textComposeOption.isTimeText()) {
            com.bytedance.ies.sdk.widgets.a aVar = this.f;
            q qVar = aVar != null ? (q) ZeusTransformUtils.preCheckCast(aVar.b("data_live_scheduled_info", new q(false, false, 0, (String) null, 0, 0, (String) null, 127, (kotlin.jvm.internal.g) null)), q.class, "com.byted.broadcast.lite") : null;
            if (qVar != null && (g2 = qVar.g()) != null) {
                String str = ((CharSequence) ZeusTransformUtils.preCheckCast(g2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? g2 : null;
                if (str != null) {
                    textComposeOption.customText = str;
                }
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(textComposeOption.customText, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || n.a(charSequence)) {
                textComposeOption.customText = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_hint_sticker_streaming_time, "string", "ttlive_hint_sticker_streaming_time"));
            }
        }
        if (textComposeOption.isCustomEdit()) {
            LiveEditText liveEditText = (LiveEditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite");
            l.b(liveEditText, "editTextInput");
            content = String.valueOf(liveEditText.getText());
        } else {
            content = textComposeOption.isTimeText() ? textComposeOption.customText : textComposeOption.getContent();
        }
        if (content == null) {
            content = "";
        }
        ((FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.containerStickerPreview, "id", "containerStickerPreview")), FrameLayout.class, "com.byted.broadcast.lite")).removeAllViews();
        ((FrameLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.containerStickerPreview, "id", "containerStickerPreview")), FrameLayout.class, "com.byted.broadcast.lite")).post((Runnable) ZeusTransformUtils.preCheckCast(new g(content), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SetupPreviewStickerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements Runnable {
        final /* synthetic */ String b;

        g(String str) {
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int[] iArr = new int[2];
            ((FrameLayout) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.containerStickerPreview, "id", "containerStickerPreview")), FrameLayout.class, "com.byted.broadcast.lite")).getLocationInWindow(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.containerStickerPreview, "id", "containerStickerPreview")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "containerStickerPreview");
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.containerStickerPreview, "id", "containerStickerPreview")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout2, "containerStickerPreview");
            int[] iArr2 = {i2, i2 + frameLayout.getHeight(), i, i + frameLayout2.getWidth()};
            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.containerStickerPreview, "id", "containerStickerPreview")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout3, "containerStickerPreview");
            DecorationView decorationView = new DecorationView((ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout3, ViewGroup.class, "com.byted.broadcast.lite"), new RoomDecoration(SetupPreviewStickerFragment.this.b), false, true, iArr2, null);
            ((FrameLayout) ZeusTransformUtils.preCheckCast(SetupPreviewStickerFragment.this.a(ZeusTransformUtils.mapRes(R.id.containerStickerPreview, "id", "containerStickerPreview")), FrameLayout.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(decorationView, View.class, "com.byted.broadcast.lite"));
            decorationView.setText(this.b);
            decorationView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.b.b.g.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (SetupPreviewStickerFragment.this.d.isTimeText()) {
                        com.bytedance.ies.sdk.widgets.a aVar = SetupPreviewStickerFragment.this.f;
                        q qVar = aVar != null ? (q) ZeusTransformUtils.preCheckCast(aVar.b("data_live_scheduled_info", new q(false, false, 0, (String) null, 0, 0, (String) null, 127, (kotlin.jvm.internal.g) null)), q.class, "com.byted.broadcast.lite") : null;
                        String g = qVar != null ? qVar.g() : null;
                        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(g, CharSequence.class, "com.byted.broadcast.lite");
                        if ((charSequence == null || n.a(charSequence)) || l.a(g, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_hint_sticker_streaming_time, "string", "ttlive_hint_sticker_streaming_time")))) {
                            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_click_later, "string", "ttlive_decoration_click_later"));
                        }
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        CharSequence charSequence;
        boolean isTimeText = this.d.isTimeText();
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_sticker_preview, "string", "ttlive_text_sticker_preview"));
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.textStickerPreview, "id", "textStickerPreview")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "textStickerPreview");
        if (isTimeText) {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2 + an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_sticker_preview_suffix_time, "string", "ttlive_text_sticker_preview_suffix_time")), CharSequence.class, "com.byted.broadcast.lite");
        } else {
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite");
        }
        textView.setText(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        String str;
        int mapRes;
        Editable text;
        LiveEditText liveEditText = (LiveEditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite");
        if (liveEditText == null || (text = liveEditText.getText()) == null || (str = text.toString()) == null) {
            str = "";
        }
        int length = str.length();
        int c2 = com.bytedance.android.livesdk.chatroom.presenter.b.c(this.b);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.textInputIndicator, "id", "textInputIndicator")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            sb.append(length);
            sb.append('/');
            sb.append(c2);
            sb.append(')');
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (length < c2) {
            mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_white_50, "color", "ttlive_white_50");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_std_brand, "color", "ttlive_std_brand");
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.textInputIndicator, "id", "textInputIndicator")), TextView.class, "com.byted.broadcast.lite");
        if (textView2 != null) {
            textView2.setTextColor(an.b(mapRes));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        boolean isCustomEdit = this.d.isCustomEdit();
        LiveEditText liveEditText = (LiveEditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite");
        l.b(liveEditText, "editTextInput");
        ay.a((View) ZeusTransformUtils.preCheckCast(liveEditText, View.class, "com.byted.broadcast.lite"), isCustomEdit);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.textInputIndicator, "id", "textInputIndicator")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "textInputIndicator");
        ay.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), isCustomEdit);
        if (isCustomEdit) {
            ((LiveEditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite")).removeTextChangedListener(b());
            ((LiveEditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite")).addTextChangedListener(b());
            e();
            return;
        }
        ((LiveEditText) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.editTextInput, "id", "editTextInput")), LiveEditText.class, "com.byted.broadcast.lite")).removeTextChangedListener(b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, boolean z) {
        int mapRes;
        int mapRes2;
        Lifecycle lifecycle = getLifecycle();
        l.b(lifecycle, "lifecycle");
        if (lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (view != null) {
                if (z) {
                    mapRes2 = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_solid_gray_brand_stroke_corner2, "drawable", "ttlive_bg_solid_gray_brand_stroke_corner2");
                } else {
                    mapRes2 = ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_solid_grey6_corner2, "drawable", "ttlive_bg_solid_grey6_corner2");
                }
                view.setBackgroundResource(mapRes2);
            }
            if (!ZeusTransformUtils.instanceOf(view, TextView.class)) {
                view = null;
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                if (z) {
                    mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_sticker_text_category_selected, "color", "ttlive_sticker_text_category_selected");
                } else {
                    mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_sticker_text_category_unselected, "color", "ttlive_sticker_text_category_unselected");
                }
                textView.setTextColor(an.b(mapRes));
            }
            if (z) {
                a(this.d);
                d();
                f();
                e();
            }
        }
    }

    /* compiled from: SetupPreviewStickerFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/decoration/SetupPreviewStickerFragment$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/livesdk/chatroom/ui/decoration/SetupPreviewStickerFragment;", FileUtils.STICKER, "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "canEdit", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final SetupPreviewStickerFragment a(RoomDecoration roomDecoration, boolean z, com.bytedance.ies.sdk.widgets.a aVar) {
            l.d(roomDecoration, FileUtils.STICKER);
            SetupPreviewStickerFragment setupPreviewStickerFragment = new SetupPreviewStickerFragment();
            setupPreviewStickerFragment.b = roomDecoration;
            setupPreviewStickerFragment.e = z;
            setupPreviewStickerFragment.f = aVar;
            List list = roomDecoration.textComposeOptions;
            l.b(list, "sticker.textComposeOptions");
            SetupPreviewStickerFragment.a(setupPreviewStickerFragment, list);
            return setupPreviewStickerFragment;
        }
    }
}
