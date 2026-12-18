package com.bytedance.android.livesdk.chatroom.end;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.j;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.end.c;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.UserProfileUtil;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.TopFanTicket;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class TopFansLayout extends LinearLayout implements LifecycleObserver, c.a {
    private List<TopFanTicket> a;
    private List<b> b;
    private final CompositeDisposable c;
    private a d;
    private Activity e;
    private Fragment f;
    private Room g;
    private View.OnClickListener h;
    private c i;
    private String j;
    private View k;
    private com.bytedance.ies.sdk.widgets.a l;
    private boolean m;
    private View.OnClickListener n;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    public TopFansLayout(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.b = new ArrayList();
        this.c = new CompositeDisposable();
        this.k = null;
        this.m = true;
        this.n = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.end.TopFansLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TopFanTicket topFanTicket;
                User user;
                if (view.getId() == ZeusTransformUtils.mapRes(R.id.iv_follow, "id", "iv_follow") && (user = (topFanTicket = (TopFanTicket) ZeusTransformUtils.preCheckCast(view.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user")), TopFanTicket.class, "com.byted.broadcast.lite")).getUser()) != null) {
                    TopFansLayout.this.k = view;
                    if (TTLiveSDKContext.getHostService().g().d()) {
                        TopFansLayout.this.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TopFansLayout.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), user.getId(), TopFansLayout.this.g, TopFansLayout.this.j, TopFansLayout.this);
                        TopFansLayout.this.a("pm_live_take_anchor_follow_audience", topFanTicket);
                    } else {
                        TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TopFansLayout.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(1).build()).subscribe(new com.bytedance.android.livesdk.user.g<h>() { // from class: com.bytedance.android.livesdk.chatroom.end.TopFansLayout.3.1
                            public void onSubscribe(Disposable disposable) {
                                Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
                                super.onSubscribe(disposable2);
                                TopFansLayout.this.c.add(disposable2);
                            }
                        });
                    }
                }
            }
        };
    }

    public void setDataCenter(com.bytedance.ies.sdk.widgets.a aVar) {
        this.l = aVar;
    }

    public void a(Activity activity, final com.bytedance.android.live.core.f.a aVar, Room room, String str) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || aVar == null || room == null) {
            return;
        }
        this.g = room;
        this.a = room.getTopFanTickets();
        this.e = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        this.f = aVar;
        this.j = str;
        ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(Observable.fromIterable(this.a).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).b(new Function() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$TopFansLayout$CM9w3PIFQQkgbZKg-o1xEsVF_Io
            public final Object apply(Object obj) {
                String a2;
                a2 = TopFansLayout.a((TopFanTicket) obj);
                return a2;
            }
        }).toList().observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$TopFansLayout$6hX1c6HSFR0l9v-JK-nzmirQ3j8
            public final void accept(Object obj) {
                TopFansLayout.this.a(aVar, (List) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$TopFansLayout$x119nOBjMWv_in2X2iDsPrjbPPY
            public final void accept(Object obj) {
                TopFansLayout.b((Throwable) obj);
            }
        });
        this.h = new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.end.TopFansLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (view.getId() == ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")) {
                    TopFanTicket topFanTicket = (TopFanTicket) ZeusTransformUtils.preCheckCast(view.getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user")), TopFanTicket.class, "com.byted.broadcast.lite");
                    if (topFanTicket != null) {
                        TopFansLayout.this.a(topFanTicket.getUser());
                    }
                    TopFansLayout.this.a("pm_live_take_audience_pic_click", topFanTicket);
                }
            }
        };
        this.f.getLifecycle().addObserver(this);
        this.i = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(TopFanTicket topFanTicket) throws Exception {
        return topFanTicket.getUser().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.f.a aVar, List list) throws Exception {
        String string;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (aVar.isViewValid()) {
            if (!Lists.isEmpty(list2)) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    TopFanTicket topFanTicket = (TopFanTicket) ZeusTransformUtils.preCheckCast(it.next(), TopFanTicket.class, "com.byted.broadcast.lite");
                    if (topFanTicket == null || topFanTicket.getFanTicket() <= 0) {
                        it.remove();
                    }
                }
                if (Lists.isEmpty(list2)) {
                    a aVar2 = this.d;
                    if (aVar2 != null) {
                        aVar2.a();
                        return;
                    }
                    return;
                }
                TypedArray obtainTypedArray = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").obtainTypedArray(ZeusTransformUtils.mapRes(R.array.ttlive_contribution_background, "array", "ttlive_contribution_background"));
                this.b.clear();
                for (int i = 0; i < list2.size(); i++) {
                    if (i >= obtainTypedArray.length()) {
                        return;
                    }
                    User user = ((TopFanTicket) ZeusTransformUtils.preCheckCast(list2.get(i), TopFanTicket.class, "com.byted.broadcast.lite")).getUser();
                    if (user != null) {
                        b bVar = new b(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_live_end_contributors, "layout", "ttlive_item_live_end_contributors"), (ViewGroup) null, "com.byted.broadcast.lite"));
                        l.b(bVar.c(), user.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
                        if (!TextUtils.equals(user.getId(), TTLiveSDKContext.getHostService().g().b()) && !user.isFollowing() && this.m && user.isVcdContentAuthorized()) {
                            bVar.a().setVisibility(0);
                        } else {
                            bVar.a().setVisibility(8);
                        }
                        TopFanTicket topFanTicket2 = (TopFanTicket) ZeusTransformUtils.preCheckCast(list2.get(i), TopFanTicket.class, "com.byted.broadcast.lite");
                        topFanTicket2.setRank(i + 1);
                        bVar.a().setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user"), topFanTicket2);
                        bVar.a().setOnClickListener(this.n);
                        bVar.c().setBackgroundResource(obtainTypedArray.getResourceId(i, 0));
                        bVar.c().setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user"), topFanTicket2);
                        bVar.c().setOnClickListener(this.h);
                        if (topFanTicket2.getUser() != null) {
                            bVar.d().setText(topFanTicket2.getUser().getNickName());
                            if (user.isVcdContentAuthorized()) {
                                string = ZeusTransformUtils.getResources(this.e, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_end_top_user_contribution_v2, "string", "ttlive_end_top_user_contribution_v2"), ((IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")).getHostWalletSetting().get("vcd_point_mark"), j.b(topFanTicket2.getFanTicket()));
                            } else {
                                string = ZeusTransformUtils.getResources(this.e, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_end_top_user_contribution_v3, "string", "ttlive_end_top_user_contribution_v3"));
                            }
                            bVar.e().setText(string);
                        }
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                        layoutParams.weight = 1.0f;
                        bVar.b().setLayoutParams(layoutParams);
                        this.b.add(bVar);
                        addView(bVar.b());
                        if (i != list2.size() - 1) {
                            View view = new View(this.e);
                            view.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_divide_line_bg, "drawable", "ttlive_divide_line_bg"));
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(this.e, 0.5f), -1);
                            layoutParams2.topMargin = (int) UIUtils.dip2Px(this.e, 20.0f);
                            layoutParams2.bottomMargin = (int) UIUtils.dip2Px(this.e, 20.0f);
                            addView(view, layoutParams2);
                        }
                        if (i == 0 && list2.size() != 2) {
                            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(bVar.c().getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
                            layoutParams3.topMargin = 0;
                            layoutParams3.width = (int) UIUtils.dip2Px(this.e, 56.0f);
                            layoutParams3.height = (int) UIUtils.dip2Px(this.e, 56.0f);
                            bVar.d().setTextSize(2, 14.0f);
                            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(bVar.d().getLayoutParams(), RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = (int) UIUtils.dip2Px(this.e, 24.0f);
                        }
                    }
                }
                if (list2.size() == 3) {
                    int indexOfChild = indexOfChild(((b) ZeusTransformUtils.preCheckCast(this.b.get(1), b.class, "com.byted.broadcast.lite")).b());
                    removeView(((b) ZeusTransformUtils.preCheckCast(this.b.get(0), b.class, "com.byted.broadcast.lite")).b());
                    removeView(((b) ZeusTransformUtils.preCheckCast(this.b.get(1), b.class, "com.byted.broadcast.lite")).b());
                    addView(((b) ZeusTransformUtils.preCheckCast(this.b.get(1), b.class, "com.byted.broadcast.lite")).b(), 0);
                    addView(((b) ZeusTransformUtils.preCheckCast(this.b.get(0), b.class, "com.byted.broadcast.lite")).b(), indexOfChild);
                }
                obtainTypedArray.recycle();
                postInvalidate();
                a();
                return;
            }
            a aVar3 = this.d;
            if (aVar3 != null) {
                aVar3.a();
            }
        }
    }

    public void a(User user) {
        if (user == null || !user.isVcdContentAuthorized()) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("log_enter_live_source", this.j);
        hashMap.put("sec_user_id", user.getId());
        bu.a.a(hashMap, user);
        TTLiveSDKContext.getHostService().f().openUserProfilePage(user.getId(), hashMap);
    }

    public void a() {
        Iterator<b> it = this.b.iterator();
        while (it.hasNext()) {
            User user = ((TopFanTicket) ZeusTransformUtils.preCheckCast(((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).c().getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user")), TopFanTicket.class, "com.byted.broadcast.lite")).getUser();
            TTLiveSDKContext.getHostService().g().b(user.getId()).map(new Function() { // from class: com.bytedance.android.livesdk.chatroom.end.-$$Lambda$TopFansLayout$4N41hRB0fteO_l2Udh6hiO-TaNw
                public final Object apply(Object obj) {
                    User a2;
                    a2 = TopFansLayout.a((com.bytedance.android.live.network.response.b) obj);
                    return a2;
                }
            }).subscribe(new SingleObserver<h>(this, user) { // from class: com.bytedance.android.livesdk.chatroom.end.TopFansLayout.2
                final /* synthetic */ h a;
                final /* synthetic */ TopFansLayout b;

                public void onError(Throwable th) {
                }

                {
                    h hVar = (h) ZeusTransformUtils.wrapperContextForParams(user, h.class, "com.byted.broadcast.lite");
                    this.b = this;
                    this.a = hVar;
                }

                public /* synthetic */ void onSuccess(Object obj) {
                    a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
                }

                public void onSubscribe(Disposable disposable) {
                    this.b.c.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
                }

                public void a(h hVar) {
                    if (this.b.b.isEmpty()) {
                        return;
                    }
                    Iterator it2 = this.b.b.iterator();
                    while (it2.hasNext()) {
                        b bVar = (b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, "com.byted.broadcast.lite");
                        TopFanTicket topFanTicket = (TopFanTicket) ZeusTransformUtils.preCheckCast(bVar.c().getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user")), TopFanTicket.class, "com.byted.broadcast.lite");
                        User user2 = topFanTicket.getUser();
                        if (user2 != null && TextUtils.equals(user2.getId(), this.a.getId())) {
                            topFanTicket.setUser(User.from(this.a));
                            bVar.c().setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user"), topFanTicket);
                            bVar.a().setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_follow_user, "id", "ttlive_tag_follow_user"), topFanTicket);
                            if (!TextUtils.equals(this.a.getId(), TTLiveSDKContext.getHostService().g().b()) && !this.a.isFollowing() && this.b.m && this.a.isVcdContentAuthorized()) {
                                bVar.a().setVisibility(0);
                                return;
                            } else {
                                bVar.a().setVisibility(8);
                                return;
                            }
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ User a(com.bytedance.android.live.network.response.b bVar) throws Exception {
        return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.c.clear();
        this.i.a();
    }

    public void setTopFansCallBack(a aVar) {
        this.d = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void setFollowVisible(boolean z) {
        this.m = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, TopFanTicket topFanTicket) {
        String str2;
        if (TextUtils.isEmpty(str) || topFanTicket == null) {
            return;
        }
        if (topFanTicket.getRank() == 1) {
            str2 = "no.1";
        } else {
            str2 = topFanTicket.getRank() == 2 ? "no.2" : "no.3";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live_take");
        hashMap.put("event_type", "click");
        hashMap.put("event_page", "anchor_live_ending");
        hashMap.put("people", str2);
        com.bytedance.android.livesdk.log.h.a().a(str, hashMap, new Object[]{new v()});
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.c.a
    public void a(FollowPair followPair) {
        if (this.e == null) {
            return;
        }
        View view = this.k;
        if (view != null && view.getVisibility() == 0) {
            this.k.setVisibility(8);
        }
        com.bytedance.android.live.uikit.c.a.a(this.e, ZeusTransformUtils.mapRes(R.string.ttlive_live_follow_success, "string", "ttlive_live_follow_success"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.c.a
    public void a(Throwable th) {
        if (this.e == null || th == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            com.bytedance.android.live.uikit.c.a.a(this.e, ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
        } else {
            com.bytedance.android.live.uikit.c.a.a(this.e, ZeusTransformUtils.mapRes(R.string.ttlive_live_follow_failed, "string", "ttlive_live_follow_failed"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {
        private View a;
        private View b;
        private VHeadView c;
        private TextView d;
        private TextView e;

        private b(View view) {
            this.b = view;
            this.a = view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_follow, "id", "iv_follow"));
            this.c = (VHeadView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.head_view, "id", "head_view")), VHeadView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_user_name, "id", "top_user_name")), TextView.class, "com.byted.broadcast.lite");
            this.e = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.top_user_contribution, "id", "top_user_contribution")), TextView.class, "com.byted.broadcast.lite");
        }

        public View a() {
            return this.a;
        }

        public View b() {
            return this.b;
        }

        public VHeadView c() {
            return this.c;
        }

        public TextView d() {
            return this.d;
        }

        public TextView e() {
            return this.e;
        }
    }
}
