package com.bytedance.android.livesdk.official.feed.b;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.recommenddialog.RecommendUserHelper;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.message.model.dm;
import com.bytedance.android.livesdk.official.feed.d;
import com.bytedance.android.livesdk.official.feed.helper.RecommendUiHelper;
import com.bytedance.android.livesdk.utils.bl;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.concurrent.TimeUnit;
import me.a.a.e;

/* compiled from: RecommendLiveFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.live.core.f.a {
    private RecyclerView b;
    private HSImageView c;
    private e d;
    private dm e;
    private com.bytedance.ies.sdk.widgets.a f;
    private TextView g;
    private Disposable i;
    private final CompositeDisposable a = new CompositeDisposable();
    private boolean h = true;

    public static b a(com.bytedance.ies.sdk.widgets.a aVar, dm dmVar, boolean z) {
        b bVar = new b();
        bVar.e = dmVar;
        bVar.f = aVar;
        bVar.h = z;
        return bVar;
    }

    private int a() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_fragment_recommend_live_layout, "layout", "ttlive_fragment_recommend_live_layout");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return ZeusTransformUtils.inflate(layoutInflater, a(), viewGroup, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.b = (RecyclerView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.rv_recommend, "id", "rv_recommend")), RecyclerView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, "com.byted.broadcast.lite");
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.recommend_user_dialog_bg_hiv, "id", "recommend_user_dialog_bg_hiv")), HSImageView.class, "com.byted.broadcast.lite");
        this.b.setLayoutManager(new LinearLayoutManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        if (this.e == null) {
            return;
        }
        b();
        a(this.e);
        com.bytedance.android.livesdk.official.feed.helper.a.a(this.f);
        this.a.add(RecommendUserHelper.a(this.e).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$b$RL60vbHqVkzHhxpn1u3hsieBhnQ
            public final void accept(Object obj) {
                b.this.a((List) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$b$9HY1dcRYvxdT9qrp8WnxUdiKoZ0
            public final void accept(Object obj) {
                b.c((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) throws Exception {
        e eVar = new e((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
        this.d = eVar;
        eVar.a(d.class, new com.bytedance.android.livesdk.official.feed.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), this.f));
        this.b.setAdapter(this.d);
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
        Logger.e("RecommendLiveFragment", th.toString());
    }

    private void b() {
        this.a.add(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().m().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$b$h6CSZAqf7-0aqGWV9zsVKLH0jx0
            public final void accept(Object obj) {
                b.this.b((FollowPair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$b$mP2sfoLu3ngN1XAwQdbtJyamc8s
            public final void accept(Object obj) {
                b.b((Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
        Logger.e("RecommendLiveFragment", th.getMessage());
    }

    private void a(dm dmVar) {
        if (dmVar != null) {
            c();
            this.g.setText(dmVar.a);
            l.a((ImageView) this.c, this.h ? dmVar.c : dmVar.d);
        }
    }

    private void c() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.f.b("data_abs_bottom_to_video_height", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (this.h) {
            ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
            layoutParams.height = RecommendUiHelper.a(this.e, intValue);
            layoutParams.width = -1;
            getView().setLayoutParams(layoutParams);
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || !bl.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            getView().setPadding(0, bl.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), 0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(FollowPair followPair) {
        try {
            if (this.d == null || followPair == null) {
                return;
            }
            Logger.d("RecommendLiveFragment", "onEvent->followPair: " + followPair.getUserId());
            List a = this.d.a();
            d a2 = RecommendUserHelper.a((List<d>) a, followPair.getUserId());
            Logger.d("RecommendLiveFragment", "onEvent->关注的名字: " + a2.c.getNickName());
            a2.c.getFollowInfo().setFollowStatus((long) followPair.followStatus);
            int indexOf = a.indexOf(a2);
            if (indexOf >= 0) {
                this.d.notifyItemChanged(indexOf);
            }
        } catch (Exception e) {
            Logger.e("RecommendLiveFragment", e.getMessage());
        }
    }

    private void d() {
        if (this.e != null) {
            Disposable disposable = this.i;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable subscribe = Observable.timer(this.e.e, TimeUnit.SECONDS).take(1L).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$b$2Dt7kxHu4SQc2Xa4I8AvfXy6V38
                public final void accept(Object obj) {
                    b.a((Long) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.b.-$$Lambda$b$IzO6OKonsw-jBVd6aoE0Uh43xT4
                public final void accept(Object obj) {
                    b.a((Throwable) obj);
                }
            });
            this.i = subscribe;
            this.a.add(subscribe);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Long l) throws Exception {
        Logger.d("RecommendLiveFragment", "startTimer->accept" + l);
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.official.feed.a.a(true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e("RecommendLiveFragment", th.toString());
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.a.clear();
    }
}
