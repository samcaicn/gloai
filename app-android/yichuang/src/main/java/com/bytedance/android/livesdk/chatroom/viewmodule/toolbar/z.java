package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveAdUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.InteractDividerViewBinder;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarAudioCommentBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarRoomIntroBehavior;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.commerce.ICommerceEntranceData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* compiled from: LiveToolbarMoreDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class z extends com.bytedance.android.livesdk.widget.CommonBottomDialog implements View.OnClickListener, Observer<com.bytedance.ies.sdk.widgets.d>, InteractGameIconListener, com.bytedance.android.livesdk.utils.ab {
    private CompositeDisposable A;
    private PublishSubject<kotlin.ab> B;
    private List<ToolbarButton> a;
    private List<ExtendedToolbarButton.NetworkIcon> b;
    private Map<ExtendedToolbarButton.NetworkIcon, com.bytedance.android.live.broadcast.api.model.InteractItem> c;
    private Map<ExtendedToolbarButton.NetworkIcon, Integer> d;
    private List<ToolbarButton> e;
    private Map<ExtendedToolbarButton, View> f;
    private List<String> g;
    private GridLayout h;
    private GridLayout i;
    private RecyclerView j;
    private int[] k;
    private ArrayList<Object> l;
    private final int[] m;
    private View n;
    private TextView o;
    private ImageView p;
    private ConstraintLayout q;
    private ak r;
    private boolean s;
    private boolean t;
    private Room u;
    private LiveMode v;
    private String w;
    private boolean x;
    private boolean y;
    private com.bytedance.ies.sdk.widgets.a z;

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public z(Context context, List<ToolbarButton> list, boolean z) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), "", z, false, LiveMode.VIDEO);
    }

    public z(Context context, List<ToolbarButton> list, String str, boolean z, boolean z2, LiveMode liveMode) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), null, null, str, z, z2, liveMode);
    }

    public z(Context context, List<ToolbarButton> list, List<ExtendedToolbarButton.NetworkIcon> list2, String str, boolean z, boolean z2, LiveMode liveMode) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), Collections.emptyList(), (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), str, z, z2, liveMode);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public z(android.content.Context r5, java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton> r6, java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton> r7, java.util.List<com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.NetworkIcon> r8, java.lang.String r9, boolean r10, boolean r11, com.bytedance.android.livesdkapi.depend.model.live.LiveMode r12) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.List r6 = (java.util.List) r6
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            java.util.List r7 = (java.util.List) r7
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            java.util.List r8 = (java.util.List) r8
            r4.<init>(r5)
            r5 = 2
            int[] r0 = new int[r5]
            r4.k = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.l = r0
            r0 = 6
            int[] r0 = new int[r0]
            com.bytedance.android.live.broadcast.api.model.j r1 = com.bytedance.android.live.broadcast.api.model.j.d
            int r1 = r1.a()
            r2 = 0
            r0[r2] = r1
            com.bytedance.android.live.broadcast.api.model.j r1 = com.bytedance.android.live.broadcast.api.model.j.f
            int r1 = r1.a()
            r3 = 1
            r0[r3] = r1
            com.bytedance.android.live.broadcast.api.model.j r1 = com.bytedance.android.live.broadcast.api.model.j.h
            int r1 = r1.a()
            r0[r5] = r1
            com.bytedance.android.live.broadcast.api.model.j r5 = com.bytedance.android.live.broadcast.api.model.j.i
            int r5 = r5.a()
            r1 = 3
            r0[r1] = r5
            com.bytedance.android.live.broadcast.api.model.j r5 = com.bytedance.android.live.broadcast.api.model.j.j
            int r5 = r5.a()
            r1 = 4
            r0[r1] = r5
            com.bytedance.android.live.broadcast.api.model.j r5 = com.bytedance.android.live.broadcast.api.model.j.k
            int r5 = r5.a()
            r1 = 5
            r0[r1] = r5
            r4.m = r0
            r4.t = r2
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r5 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            r4.v = r5
            java.lang.String r5 = ""
            r4.w = r5
            r4.x = r3
            r4.y = r2
            io.reactivex.disposables.CompositeDisposable r5 = new io.reactivex.disposables.CompositeDisposable
            r5.<init>()
            r4.A = r5
            io.reactivex.subjects.PublishSubject r5 = io.reactivex.subjects.PublishSubject.create()
            r4.B = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ak r5 = com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.b()
            r4.r = r5
            r4.a = r6
            r4.e = r7
            r4.b = r8
            java.util.Map r5 = r5.c()
            r4.f = r5
            r4.t = r11
            r4.v = r12
            r4.s = r10
            r4.w = r9
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.d = r5
            java.util.Arrays.sort(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.z.<init>(android.content.Context, java.util.List, java.util.List, java.util.List, java.lang.String, boolean, boolean, com.bytedance.android.livesdkapi.depend.model.live.LiveMode):void");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ConstraintLayout.class, "com.byted.broadcast.lite");
        this.q = constraintLayout;
        constraintLayout.setOnClickListener(this);
        this.p = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.more_dialog_help, "id", "more_dialog_help")), ImageView.class, "com.byted.broadcast.lite");
        this.h = (GridLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.grid_layout, "id", "grid_layout")), GridLayout.class, "com.byted.broadcast.lite");
        this.n = findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
        this.i = (GridLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.interact_grid_layout, "id", "interact_grid_layout")), GridLayout.class, "com.byted.broadcast.lite");
        this.j = (RecyclerView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.game_icon_content, "id", "game_icon_content")), RecyclerView.class, "com.byted.broadcast.lite");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.more_dialog_title, "id", "more_dialog_title")), TextView.class, "com.byted.broadcast.lite");
        getWindow();
        if (this.t) {
            return;
        }
        HashMap hashMap = new HashMap();
        ICommerceEntranceData iCommerceEntranceData = (ICommerceEntranceData) ZeusTransformUtils.preCheckCast(this.z.e("cmd_douyin_commerce_ready"), ICommerceEntranceData.class, "com.byted.broadcast.lite");
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        if (iCommerceEntranceData != null) {
            hashMap.put("is_cart_show", iCommerceEntranceData.isShowEntrance() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        } else {
            hashMap.put("is_cart_show", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        }
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.z.b("data_more_dialog_is_show_interact_more", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("is_connection_button", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_more_page_show", hashMap, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
    }

    public void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        int b = com.bytedance.android.live.core.utils.an.b();
        if (this.s) {
            i = (int) (UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 375.0f) / 4.0f);
        } else {
            i = b / 4;
        }
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(this.w);
        }
        this.h.removeAllViews();
        LayoutInflater from = LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        Iterator<ToolbarButton> it = this.a.iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite");
            if (!b(toolbarButton)) {
                a(i, from, ExtendedToolbarButton.a(toolbarButton), this.h, false);
            }
        }
        if (this.j != null) {
            c();
        }
        if (CollectionUtils.isEmpty(this.e)) {
            return;
        }
        Iterator<ToolbarButton> it2 = this.e.iterator();
        while (it2.hasNext()) {
            a(i, from, ExtendedToolbarButton.a((ToolbarButton) ZeusTransformUtils.preCheckCast(it2.next(), ToolbarButton.class, "com.byted.broadcast.lite")), this.i, false);
        }
    }

    private boolean b(ToolbarButton toolbarButton) {
        if (toolbarButton == ToolbarButton.AUDIO_COMMENT) {
            return !((Boolean) ZeusTransformUtils.preCheckCast(this.z.b("data_room_audio_comment_anchor_show", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        if (toolbarButton == ToolbarButton.AUDIENCE_RESOLUTION) {
            return !AudienceVideoResolutionManager.a();
        }
        return false;
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.z = aVar;
        this.u = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
    }

    public void a(List<ExtendedToolbarButton.NetworkIcon> list) {
        this.b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public void a(Map<ExtendedToolbarButton.NetworkIcon, com.bytedance.android.live.broadcast.api.model.InteractItem> map) {
        this.c = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    private void c() {
        ImageView imageView;
        this.j.removeAllViews();
        UIUtils.setViewVisibility(this.j, 8);
        if (CollectionUtils.isEmpty(this.b)) {
            return;
        }
        UIUtils.setViewVisibility(this.j, 0);
        if (this.t && (imageView = this.p) != null) {
            UIUtils.setViewVisibility(imageView, 0);
            this.p.setOnClickListener(this);
        }
        if (!CollectionUtils.isEmpty(this.a)) {
            UIUtils.setViewVisibility(this.n, 0);
        } else {
            UIUtils.setViewVisibility(this.h, 8);
            UIUtils.setViewVisibility(this.i, 8);
            UIUtils.setViewVisibility(this.n, 8);
        }
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d() {
        this.j.setOverScrollMode(2);
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.q.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4);
        this.j.setLayoutManager(sSGridLayoutManager);
        me.a.a.e eVar = new me.a.a.e();
        eVar.a(ExtendedToolbarButton.NetworkIcon.class, new InteractGameIconViewBinder(this, this));
        eVar.a(InteractDividerViewBinder.a.class, new InteractDividerViewBinder());
        HashMap hashMap = new HashMap(2);
        if (!CollectionUtils.isEmpty(this.b)) {
            Iterator<ExtendedToolbarButton.NetworkIcon> it = this.b.iterator();
            while (it.hasNext()) {
                ExtendedToolbarButton.NetworkIcon networkIcon = (ExtendedToolbarButton.NetworkIcon) ZeusTransformUtils.preCheckCast(it.next(), ExtendedToolbarButton.NetworkIcon.class, "com.byted.broadcast.lite");
                a((ExtendedToolbarButton) networkIcon);
                if (!hashMap.containsKey(Integer.valueOf(networkIcon.getC()))) {
                    hashMap.put(Integer.valueOf(networkIcon.getC()), new ArrayList());
                }
                ((List) ZeusTransformUtils.preCheckCast(hashMap.get(Integer.valueOf(networkIcon.getC())), List.class, "com.byted.broadcast.lite")).add(networkIcon);
            }
        }
        $$Lambda$z$kudY35TqxCQtP410jJBWuKyKqw __lambda_z_kudy35tqxcqtp410jjbwukykqw = new Comparator() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$z$kudY35TqxCQtP410-jJBWuKyKqw
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a;
                a = z.a((ExtendedToolbarButton.NetworkIcon) obj, (ExtendedToolbarButton.NetworkIcon) obj2);
                return a;
            }
        };
        Iterator it2 = hashMap.values().iterator();
        while (it2.hasNext()) {
            Collections.sort((List) ZeusTransformUtils.preCheckCast(it2.next(), List.class, "com.byted.broadcast.lite"), __lambda_z_kudy35tqxcqtp410jjbwukykqw);
        }
        TreeSet treeSet = new TreeSet(hashMap.keySet());
        this.l.clear();
        Iterator it3 = treeSet.iterator();
        int i = 0;
        while (it3.hasNext()) {
            List list = (List) ZeusTransformUtils.preCheckCast(hashMap.get((Integer) ZeusTransformUtils.preCheckCast(it3.next(), Integer.class, "com.byted.broadcast.lite")), List.class, "com.byted.broadcast.lite");
            if (list != null && !list.isEmpty()) {
                if (i > 0) {
                    this.l.add(new InteractDividerViewBinder.a());
                }
                this.l.addAll(list);
                for (int i2 = 0; i2 < list.size(); i2++) {
                    this.d.put(list.get(i2), Integer.valueOf(i2));
                }
                i++;
            }
        }
        eVar.a(this.l);
        this.j.setAdapter(eVar);
        eVar.notifyDataSetChanged();
        sSGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.z.1
            public int getSpanSize(int i3) {
                return ZeusTransformUtils.instanceOf(z.this.l.get(i3), InteractDividerViewBinder.a.class) ? 4 : 1;
            }
        });
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(ExtendedToolbarButton.NetworkIcon networkIcon, ExtendedToolbarButton.NetworkIcon networkIcon2) {
        if (networkIcon.getD() < networkIcon2.getD()) {
            return -1;
        }
        return networkIcon.getD() > networkIcon2.getD() ? 1 : 0;
    }

    private void e() {
        RecyclerView recyclerView = this.j;
        if (recyclerView != null && recyclerView.isShown() && this.j.getVisibility() == 0) {
            int[] iArr = this.k;
            iArr[0] = 0;
            iArr[1] = 0;
            this.j.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.z.2
                public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    super.onScrollStateChanged(recyclerView2, i);
                    if (i == 0 || i == 1 || i == 2) {
                        z.this.f();
                    }
                }

                public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                    super.onScrolled(recyclerView2, i, i2);
                    z.this.f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        int min;
        int max;
        RecyclerView.LayoutManager layoutManager = this.j.getLayoutManager();
        if (ZeusTransformUtils.instanceOf(layoutManager, SSGridLayoutManager.class)) {
            int[] iArr = {((SSGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, SSGridLayoutManager.class, "com.byted.broadcast.lite")).findFirstVisibleItemPosition(), ((SSGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, SSGridLayoutManager.class, "com.byted.broadcast.lite")).findLastVisibleItemPosition()};
            int[] iArr2 = this.k;
            if (iArr2[0] == 0 && iArr2[1] == 0) {
                min = iArr[0];
                max = iArr[1];
            } else if (iArr2[0] < iArr[0]) {
                min = Math.min(iArr2[1] + 1, iArr[1]);
                max = Math.max(this.k[1] + 1, iArr[1]);
            } else {
                if (iArr2[0] <= iArr[0]) {
                    return;
                }
                min = Math.min(iArr2[0] - 1, iArr[0]);
                max = Math.max(this.k[0] - 1, iArr[0]);
            }
            int[] iArr3 = this.k;
            iArr3[0] = iArr[0];
            iArr3[1] = iArr[1];
            while (min <= max && min < this.l.size()) {
                Object obj = this.l.get(min);
                if (ZeusTransformUtils.instanceOf(obj, ExtendedToolbarButton.NetworkIcon.class) && a(layoutManager.findViewByPosition(min), ((SSGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, SSGridLayoutManager.class, "com.byted.broadcast.lite")).getOrientation())) {
                    a((ExtendedToolbarButton.NetworkIcon) ZeusTransformUtils.preCheckCast(obj, ExtendedToolbarButton.NetworkIcon.class, "com.byted.broadcast.lite"));
                }
                min++;
            }
        }
    }

    private boolean a(View view, int i) {
        if (view == null || view.getVisibility() != 0 || !view.isShown() || !view.getGlobalVisibleRect(new Rect())) {
            return false;
        }
        Rect rect = new Rect();
        return view.getGlobalVisibleRect(rect) && ((i == 1 && rect.height() > view.getMeasuredHeight() / 2) || (i == 0 && rect.width() > view.getMeasuredWidth() / 2));
    }

    private void a(int i, LayoutInflater layoutInflater, ExtendedToolbarButton extendedToolbarButton, GridLayout gridLayout, boolean z) {
        int i2;
        String str;
        n.b f = this.r.f(extendedToolbarButton);
        if (f == null) {
            return;
        }
        a(extendedToolbarButton);
        if (!com.bytedance.android.live.core.utils.l.c(this.z) && !com.bytedance.android.live.core.utils.l.d(this.z) && !com.bytedance.android.live.core.utils.l.e(this.z) && !com.bytedance.android.live.core.utils.l.f(this.z) && (!this.t || !ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class) || ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() != ToolbarButton.MINI_APP)) {
            i2 = R.layout.ttlive_view_cn_more_action_item;
            str = "ttlive_view_cn_more_action_item";
        } else if (z) {
            i2 = R.layout.ttlive_view_broadcast_more_game_action_item;
            str = "ttlive_view_broadcast_more_game_action_item";
        } else {
            i2 = R.layout.ttlive_view_broadcast_more_action_item;
            str = "ttlive_view_broadcast_more_action_item";
        }
        int mapRes = ZeusTransformUtils.mapRes(i2, "layout", str);
        if (extendedToolbarButton.a().equals(ToolbarButton.ANCHOR_BACKTRACK.name())) {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_view_broadcast_backtrack_item, "layout", "ttlive_view_broadcast_backtrack_item");
        }
        View inflate = ZeusTransformUtils.inflate(layoutInflater, mapRes, gridLayout, false, "com.byted.broadcast.lite");
        inflate.setLayoutParams(new ViewGroup.LayoutParams(i, -2));
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        final TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
        View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.action_area, "id", "action_area"));
        if (findViewById3 != null) {
            findViewById3.setAlpha(1.0f);
            if (extendedToolbarButton.getD() == ExtendedToolbarButton.b.FALSE) {
                findViewById3.setAlpha(0.5f);
            }
        }
        if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class)) {
            a(((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon(), findViewById, textView);
        } else if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.NetworkIcon.class)) {
            b((ExtendedToolbarButton.NetworkIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.NetworkIcon.class, "com.byted.broadcast.lite"), findViewById, textView);
        }
        if (ZeusTransformUtils.instanceOf(f, n.a.class)) {
            n.a aVar = (n.a) ZeusTransformUtils.preCheckCast(f, n.a.class, "com.byted.broadcast.lite");
            Maybe<String> a = aVar.a();
            CompositeDisposable compositeDisposable = this.A;
            textView.getClass();
            compositeDisposable.add(a.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$fInqAhnDG_lux-5GgAcro7gbmgk
                public final void accept(Object obj) {
                    textView.setText((String) obj);
                }
            }));
            Maybe<Drawable> b = aVar.b();
            CompositeDisposable compositeDisposable2 = this.A;
            Maybe observeOn = b.observeOn(AndroidSchedulers.mainThread());
            findViewById.getClass();
            compositeDisposable2.add(observeOn.subscribe(new $$Lambda$PLhIOt1bA9Iv2w0Pttis6J8WrI0(findViewById)));
        }
        b(findViewById2, extendedToolbarButton);
        if (this.r.d(extendedToolbarButton)) {
            findViewById.setAlpha(0.64f);
            textView.setAlpha(0.64f);
            findViewById2.setAlpha(0.0f);
        }
        inflate.setTag(extendedToolbarButton);
        gridLayout.addView(inflate);
        this.f.put(extendedToolbarButton, inflate);
        this.r.a(extendedToolbarButton, inflate);
        inflate.setOnClickListener(this);
    }

    private void a(ToolbarButton toolbarButton, View view, TextView textView) {
        if (com.bytedance.android.live.core.utils.l.c(this.z) || com.bytedance.android.live.core.utils.l.d(this.z) || com.bytedance.android.live.core.utils.l.e(this.z) || com.bytedance.android.live.core.utils.l.f(this.z)) {
            view.setBackgroundResource(toolbarButton.getBroadcastDrawableFolded());
            textView.setText(toolbarButton.getBroadcastTitleId());
        } else {
            view.setBackgroundResource(toolbarButton.getDrawableFolded());
            textView.setText(toolbarButton.getTitleId());
        }
        if (this.t && toolbarButton.equals(ToolbarButton.MINI_APP)) {
            view.setBackgroundResource(toolbarButton.getBroadcastDrawableFolded());
        }
        if (this.t && toolbarButton.equals(ToolbarButton.TRANSFORM_WIDGET_MORE)) {
            view.setBackgroundResource(toolbarButton.getBroadcastDrawableFolded());
        }
        if (ToolbarButton.VIP_IM.equals(toolbarButton)) {
            String b = com.bytedance.android.livesdk.vipim.a.a.a().b();
            if (TextUtils.isEmpty(b)) {
                return;
            }
            textView.setText(b);
        }
    }

    private void b(ExtendedToolbarButton.NetworkIcon networkIcon, final View view, TextView textView) {
        view.setBackgroundResource(networkIcon.getB());
        this.A.add(com.bytedance.android.livesdk.utils.ah.a((String) ZeusTransformUtils.preCheckCast(networkIcon.j().get(0), String.class, "com.byted.broadcast.lite")).toMaybe().observeOn(AndroidSchedulers.mainThread()).doOnError(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        }).onErrorComplete().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.-$$Lambda$z$Q4DwqdXyPhxvj20g4AUp6hK2ikA
            public final void accept(Object obj) {
                z.this.a(view, (Bitmap) obj);
            }
        }));
        textView.setText(networkIcon.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, Bitmap bitmap) throws Exception {
        view.setBackgroundDrawable(new BitmapDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), bitmap));
    }

    private void b(View view, ExtendedToolbarButton extendedToolbarButton) {
        if (view == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.NetworkIcon.class)) {
            ExtendedToolbarButton.NetworkIcon networkIcon = (ExtendedToolbarButton.NetworkIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.NetworkIcon.class, "com.byted.broadcast.lite");
            view.setVisibility((!networkIcon.getIsNew() || ToolbarGameRedDotManager.a(networkIcon.a())) ? 8 : 0);
        } else {
            if (TextUtils.isEmpty(extendedToolbarButton.a())) {
                return;
            }
            view.setVisibility(am.a().a(extendedToolbarButton, this.z, this.t) ? 0 : 8);
        }
    }

    public void onDetachedFromWindow() {
        this.A.clear();
        this.r.a(false);
        this.g = null;
        com.bytedance.ies.sdk.widgets.a aVar = this.z;
        if (aVar != null) {
            aVar.a(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.bytedance.ies.sdk.widgets.a aVar;
        ExtendedToolbarButton extendedToolbarButton = (ExtendedToolbarButton) ZeusTransformUtils.preCheckCast(view.getTag(), ExtendedToolbarButton.class, "com.byted.broadcast.lite");
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.more_dialog_help, "id", "more_dialog_help")) {
            LiveToolbarHelpDialog liveToolbarHelpDialog = new LiveToolbarHelpDialog(this);
            dismiss();
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) liveToolbarHelpDialog);
        }
        if (extendedToolbarButton != null) {
            am.a().b(extendedToolbarButton.a());
            if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.NetworkIcon.class)) {
                ToolbarGameRedDotManager.b(extendedToolbarButton.a());
            }
            if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class) && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() == ToolbarButton.INTERACTION_MORE && (aVar = this.z) != null) {
                aVar.a("data_interact_dot_show", true);
            }
            if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class) && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() == ToolbarButton.TRANSFORM_WIDGET_MORE && this.t) {
                LiveAdUtils.e(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a().getId()).setValue(false);
            }
            if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class) && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() == ToolbarButton.ANCHOR_BACKTRACK && com.bytedance.android.livesdk.utils.b.g()) {
                com.bytedance.android.livesdk.utils.b.k();
                al.a().a(ToolbarButton.MORE, new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(false));
            }
            b(view.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot")), extendedToolbarButton);
        }
        n.b f = this.r.f(extendedToolbarButton);
        if (extendedToolbarButton != null && this.r.d(extendedToolbarButton)) {
            String e = this.r.e(extendedToolbarButton);
            if (TextUtils.isEmpty(e)) {
                return;
            }
            au.a(e);
            return;
        }
        if (f != null) {
            glide.onClick(view);
            if (ZeusTransformUtils.instanceOf(f, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.f.class)) {
                if (((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.f) ZeusTransformUtils.preCheckCast(f, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.f.class, "com.byted.broadcast.lite")).a()) {
                    dismiss();
                }
            } else if (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.NetworkIcon.class) || (ZeusTransformUtils.instanceOf(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class) && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() != ToolbarButton.REVERSE_CAMERA && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() != ToolbarButton.REVERSE_MIRROR && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() != ToolbarButton.AUDIO_TOGGLE && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() != ToolbarButton.ANCHOR_BACKTRACK && ((ExtendedToolbarButton.LocalIcon) ZeusTransformUtils.preCheckCast(extendedToolbarButton, ExtendedToolbarButton.LocalIcon.class, "com.byted.broadcast.lite")).getIcon() != ToolbarButton.AUDIENCE_RECORD && ((!ZeusTransformUtils.instanceOf(f, ToolbarAudioCommentBehavior.class) || ((ToolbarAudioCommentBehavior) ZeusTransformUtils.preCheckCast(f, ToolbarAudioCommentBehavior.class, "com.byted.broadcast.lite")).getD()) && this.x))) {
                dismiss();
            }
        }
        this.B.onNext(kotlin.ab.a);
    }

    public int getLayoutId() {
        int i;
        String str;
        if (com.bytedance.android.live.core.utils.l.c(this.z) || com.bytedance.android.live.core.utils.l.d(this.z) || com.bytedance.android.live.core.utils.l.e(this.z) || com.bytedance.android.live.core.utils.l.f(this.z) || g()) {
            i = R.layout.ttlive_dialog_broadcast_more_action;
            str = "ttlive_dialog_broadcast_more_action";
        } else {
            i = R.layout.ttlive_dialog_cn_more_action;
            str = "ttlive_dialog_cn_more_action";
        }
        return ZeusTransformUtils.mapRes(i, "layout", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void show() {
        if (Build.VERSION.SDK_INT >= 21 && getWindow() != null) {
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setNavigationBarColor(-16777216);
        }
        super.show();
        com.bytedance.android.livesdk.c_.a().a("MORE", this);
        this.y = false;
        if (this.a.contains(ToolbarButton.ROOM_INTRO)) {
            n.b c = this.r.c(ToolbarButton.ROOM_INTRO);
            if (ZeusTransformUtils.instanceOf(c, ToolbarRoomIntroBehavior.class)) {
                ((ToolbarRoomIntroBehavior) ZeusTransformUtils.preCheckCast(c, ToolbarRoomIntroBehavior.class, "com.byted.broadcast.lite")).a();
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.z;
        if (aVar != null) {
            aVar.a("cmd_live_toolbarmore_dialog_dismiss", this);
        }
    }

    public void dismiss() {
        super.dismiss();
        com.bytedance.android.livesdk.c_.a().a("MORE");
    }

    public void a() {
        show();
        this.y = true;
    }

    private boolean g() {
        return !this.t;
    }

    public Observable<kotlin.ab> b() {
        return this.B;
    }

    public boolean a(ToolbarButton toolbarButton) {
        return this.a.contains(toolbarButton);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.InteractGameIconListener
    public void a(ExtendedToolbarButton.NetworkIcon networkIcon, View view, TextView textView) {
        b(networkIcon, view, textView);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.InteractGameIconListener
    public void a(View view, ExtendedToolbarButton extendedToolbarButton) {
        b(view, extendedToolbarButton);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.InteractGameIconListener
    public void a(ExtendedToolbarButton.NetworkIcon networkIcon, View view) {
        this.f.put(networkIcon, view);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.InteractGameIconListener
    public void b(ExtendedToolbarButton.NetworkIcon networkIcon, View view) {
        this.r.a(networkIcon, view);
    }

    private void a(ExtendedToolbarButton.NetworkIcon networkIcon) {
        String str;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar = (com.bytedance.android.live.broadcast.api.model.InteractItem) ZeusTransformUtils.preCheckCast(this.c.get(networkIcon), com.bytedance.android.live.broadcast.api.model.InteractItem.class, "com.byted.broadcast.lite");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(this.d.get(networkIcon), Integer.class, "com.byted.broadcast.lite");
        if (this.u == null || kVar == null) {
            return;
        }
        if (kVar.a() != null) {
            str = String.valueOf(kVar.a().d());
        } else {
            str = kVar.c().equals("你画我猜") ? "4000001" : IHostAction.IBeautyValueChangeService.GENDER_MALE;
            if (kVar.c().equals("眼睛眨眨")) {
                str = "4000002";
            }
        }
        if (!a(kVar.b())) {
            str = "-1";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("anchor_id", this.u.getOwnerUserId());
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, this.u.getIdStr());
        hashMap.put("game_name", kVar.c());
        hashMap.put("game_id", str);
        hashMap.put("position", String.valueOf(num));
        hashMap.put("section", String.valueOf(networkIcon.getC()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_game_icon_show", hashMap, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.InteractGameIconListener
    public void a(ExtendedToolbarButton.NetworkIcon networkIcon, View view, TextView textView, View view2) {
        if (this.r.d(networkIcon)) {
            view.setAlpha(0.64f);
            textView.setAlpha(0.64f);
            view2.setAlpha(0.0f);
        }
    }

    private void a(ExtendedToolbarButton extendedToolbarButton) {
        List<String> list = this.g;
        if (list != null) {
            if (list.contains(extendedToolbarButton.b())) {
                extendedToolbarButton.a(ExtendedToolbarButton.b.TRUE);
                this.g.remove(extendedToolbarButton.b());
                return;
            } else {
                extendedToolbarButton.a(ExtendedToolbarButton.b.FALSE);
                return;
            }
        }
        extendedToolbarButton.a(ExtendedToolbarButton.b.DISABLE);
    }

    public void b(List<String> list) {
        this.g = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    private boolean a(int i) {
        return Arrays.binarySearch(this.m, i) >= 0;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || !TextUtils.equals(dVar.a(), "cmd_live_toolbarmore_dialog_dismiss")) {
            return;
        }
        dismiss();
    }
}
