package com.bytedance.android.livesdk.chatroom.ui.decoration;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.aq;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.model.RoomDecorationList;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.android.material.tabs.TabLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: StickerPickerDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0015\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/decoration/StickerPickerDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mRoomDecorationList", "Lcom/bytedance/android/livesdk/chatroom/model/RoomDecorationList;", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "setupViewPager", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StickerPickerDialogFragment extends LiveDialogFragment {
    public static final a a = new a(null);
    private com.bytedance.ies.sdk.widgets.a c;
    private HashMap e;
    private RoomDecorationList b = new RoomDecorationList();
    private final CompositeDisposable d = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: StickerPickerDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/SelectDecorationEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<aq> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((aq) ZeusTransformUtils.preCheckCast(obj, aq.class, "com.byted.broadcast.lite"));
        }

        public final void a(aq aqVar) {
            StickerPickerDialogFragment.this.dismiss();
        }
    }

    /* compiled from: StickerPickerDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<y> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
        }

        public final void a(y yVar) {
            l.b(yVar, "event");
            if (yVar.b() == 7 && StickerPickerDialogFragment.this.isShowing()) {
                StickerPickerDialogFragment.this.dismissAllowingStateLoss();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        int i;
        String str;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        setVertical(arguments != null ? arguments.getBoolean("data_is_portrait", true) : true);
        if (getIsVertical()) {
            i = R.style.ttlive_decorate_dialog;
            str = "ttlive_decorate_dialog";
        } else {
            i = R.style.ttlive_decorate_dialog_land;
            str = "ttlive_decorate_dialog_land";
        }
        setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
        setBottomSheetSlideProcessor((g.c) ZeusTransformUtils.preCheckCast(new b(), g.c.class, "com.byted.broadcast.lite"));
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(aq.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        this.d.add(com.bytedance.android.livesdk.ak.a.a().a(y.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* compiled from: StickerPickerDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/decoration/StickerPickerDialogFragment$onCreate$1", "Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetSlideProcessor;", "disableDragDown", "", "shouldInterceptSlide", "touchY", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements g.c {
        public boolean a(int i) {
            return false;
        }

        public boolean disableDragDown() {
            return true;
        }

        b() {
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_decoration_list_vcd, "layout", "ttlive_dialog_room_decoration_list_vcd"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(savedInstanceState);
        Dialog dialog2 = getDialog();
        l.b(dialog2, "getDialog()");
        Window window = dialog2.getWindow();
        if (window != null) {
            window.setGravity(getIsVertical() ? 80 : 8388613);
            window.setSoftInputMode(32);
            window.setLayout(-1, -2);
        }
        a();
    }

    public void onDestroy() {
        super.onDestroy();
        this.d.clear();
    }

    /* compiled from: StickerPickerDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/decoration/StickerPickerDialogFragment$setupViewPager$1", "Landroidx/fragment/app/FragmentPagerAdapter;", "getCount", "", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getPageTitle", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends FragmentPagerAdapter {
        public int getCount() {
            return 2;
        }

        e(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        public Fragment getItem(int position) {
            StickerPageFragment a = StickerPageFragment.a.a(StickerPickerDialogFragment.this.b, position == 0 ? 0 : 1, StickerPickerDialogFragment.this.c);
            if (a.getArguments() == null) {
                a.setArguments(new Bundle());
            }
            Bundle arguments = a.getArguments();
            if (arguments == null) {
                l.a();
            }
            arguments.putAll(StickerPickerDialogFragment.this.getArguments());
            return (Fragment) ZeusTransformUtils.preCheckCast(a, Fragment.class, "com.byted.broadcast.lite");
        }

        public CharSequence getPageTitle(int position) {
            if (position == 0) {
                return (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_text_title, "string", "ttlive_decoration_text_title")), CharSequence.class, "com.byted.broadcast.lite");
            }
            if (position == 1) {
                return (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_title, "string", "ttlive_decoration_title")), CharSequence.class, "com.byted.broadcast.lite");
            }
            return (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite");
        }
    }

    private final void a() {
        ViewPager viewPager = (ViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.stickerViewPager, "id", "stickerViewPager")), ViewPager.class, "com.byted.broadcast.lite");
        l.b(viewPager, "stickerViewPager");
        viewPager.setAdapter((PagerAdapter) ZeusTransformUtils.preCheckCast(new e(getChildFragmentManager()), PagerAdapter.class, "com.byted.broadcast.lite"));
        ((ViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.stickerViewPager, "id", "stickerViewPager")), ViewPager.class, "com.byted.broadcast.lite")).addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new f(), ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
        ((TabLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.stickerTabLayout, "id", "stickerTabLayout")), TabLayout.class, "com.byted.broadcast.lite")).setupWithViewPager((ViewPager) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.stickerViewPager, "id", "stickerViewPager")), ViewPager.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: StickerPickerDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/decoration/StickerPickerDialogFragment$setupViewPager$pageChangeListener$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "p1", "", "p2", "onPageSelected", "position", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements ViewPager.OnPageChangeListener {
        public void onPageScrollStateChanged(int p0) {
        }

        public void onPageScrolled(int p0, float p1, int p2) {
        }

        f() {
        }

        public void onPageSelected(int position) {
            CharSequence charSequence;
            String idStr;
            k a;
            ViewPager viewPager = (ViewPager) ZeusTransformUtils.preCheckCast(StickerPickerDialogFragment.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.stickerViewPager, "id", "stickerViewPager")), ViewPager.class, "com.byted.broadcast.lite");
            l.b(viewPager, "stickerViewPager");
            PagerAdapter adapter = viewPager.getAdapter();
            String str = "";
            if (adapter == null || (charSequence = adapter.getPageTitle(position)) == null) {
                charSequence = (CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite");
            }
            l.b(charSequence, "stickerViewPager.adapter…PageTitle(position) ?: \"\"");
            com.bytedance.ies.sdk.widgets.a aVar = StickerPickerDialogFragment.this.c;
            Room a2 = (aVar == null || (a = com.bytedance.android.live.core.utils.l.a(aVar)) == null) ? null : a.a();
            h a3 = h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("event_page", "live_take_detail");
            if (a2 != null && (idStr = a2.getIdStr()) != null) {
                str = idStr;
            }
            map.put(DefaultLivePlayerActivity.ROOM_ID, str);
            String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
            l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
            map.put("anchor_id", b);
            map.put("tab", charSequence.toString());
            map.put("live_type", com.bytedance.android.live.core.utils.l.d(StickerPickerDialogFragment.this.c) ? "voice_live" : "video_live");
            a3.a("livesdk_pm_live_prop_tab_change", map, new Object[0]);
        }
    }

    /* compiled from: StickerPickerDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/decoration/StickerPickerDialogFragment$Companion;", "", "()V", "EXTRA_STRING_COMPOSE_CONTENT", "", "EXTRA_STRING_COMPOSE_TITLE", "show", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "roomDecorationList", "Lcom/bytedance/android/livesdk/chatroom/model/RoomDecorationList;", "bundle", "Landroid/os/Bundle;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.b.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(FragmentManager fragmentManager, com.bytedance.ies.sdk.widgets.a aVar, RoomDecorationList roomDecorationList, Bundle bundle) {
            l.d(fragmentManager, "fragmentManager");
            l.d(aVar, "dataCenter");
            l.d(bundle, "bundle");
            StickerPickerDialogFragment stickerPickerDialogFragment = new StickerPickerDialogFragment();
            bundle.putBoolean("data_is_portrait", com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null));
            if (roomDecorationList != null) {
                stickerPickerDialogFragment.b = roomDecorationList;
            }
            stickerPickerDialogFragment.c = aVar;
            stickerPickerDialogFragment.setArguments(bundle);
            stickerPickerDialogFragment.show(fragmentManager, "sticker-picker");
        }
    }
}
