package com.bytedance.android.livesdk.official.feed;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.recommenddialog.RecommendUserHelper;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdkapi.depend.event.FollowStateChangeEvent;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* compiled from: LiveRecommendViewBinder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends me.a.a.c<d, C0173a> {
    private Activity a;
    private com.bytedance.ies.sdk.widgets.a b;
    private Disposable c;

    public /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        a((C0173a) ZeusTransformUtils.preCheckCast(viewHolder, C0173a.class, "com.byted.broadcast.lite"), (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public a(Activity activity, com.bytedance.ies.sdk.widgets.a aVar) {
        this.a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = aVar;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0173a onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new C0173a(ZeusTransformUtils.inflate(layoutInflater, ZeusTransformUtils.mapRes(R.layout.ttlive_item_recommend_anchor, "layout", "ttlive_item_recommend_anchor"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    private void b(C0173a c0173a, d dVar) {
        Room room = dVar.b;
        if (room == null) {
            return;
        }
        User user = dVar.c;
        c0173a.e.cancelAnimation();
        c0173a.e.setVisibility(0);
        c0173a.f.setVisibility(0);
        c0173a.h.setVisibility(0);
        com.bytedance.android.livesdk.official.feed.helper.a.a(room);
        if (user != null) {
            a(c0173a, dVar, user);
            com.bytedance.android.livesdk.official.feed.helper.a.a(this.b, true, user.getId());
        }
    }

    private void c(C0173a c0173a, d dVar) {
        User user = dVar.c;
        c0173a.e.cancelAnimation();
        c0173a.e.setVisibility(8);
        c0173a.f.setVisibility(8);
        c0173a.h.setVisibility(8);
        if (user != null) {
            a(c0173a, dVar, user);
            com.bytedance.android.livesdk.official.feed.helper.a.a(this.b, false, user.getId());
        }
    }

    private void a(final C0173a c0173a, final d dVar, final User user) {
        if (user != null) {
            l.a(c0173a.a, user.getAvatarThumb());
            UIUtils.setText(c0173a.b, user.getNickName());
            if (user.getFollowInfo() == null) {
                return;
            }
            d(c0173a, dVar);
            Logger.i("LiveRecommendViewBinder", "follow Status: " + user.getFollowInfo().getFollowStatus());
            if (user.getFollowInfo().getFollowStatus() == 1 || user.getFollowInfo().getFollowStatus() == 2) {
                a(false, c0173a, dVar);
            } else {
                a(true, c0173a, dVar);
            }
            c0173a.a.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.official.feed.-$$Lambda$a$EzZpX7TnQjL84Pn35JBzehc-6ZQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(dVar, view);
                }
            });
            c0173a.i.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.official.feed.-$$Lambda$a$csF29AJ-XBrfkolemqk84RrdY-E
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(user, c0173a, dVar, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar, View view) {
        com.bytedance.android.livesdk.official.feed.helper.a.a(this.b, String.valueOf(dVar.c.getId()));
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.official.feed.a.b(dVar, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final User user, final C0173a c0173a, final d dVar, View view) {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = RecommendUserHelper.a(user.getId()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.-$$Lambda$a$N5Z5x528rJ23hLgMiAzPVQxTXvU
            public final void accept(Object obj) {
                a.this.a(c0173a, dVar, user, (FollowPair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.official.feed.-$$Lambda$a$X4PWIJGhQNvt--b0iwH6Nybw3Ao
            public final void accept(Object obj) {
                a.a(user, (Throwable) obj);
            }
        });
        com.bytedance.android.livesdk.official.feed.helper.a.b(this.b, String.valueOf(user.getId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(C0173a c0173a, d dVar, User user, FollowPair followPair) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new FollowStateChangeEvent(followPair));
        a(false, c0173a, dVar);
        if (user.getFollowInfo().getFollowStatus() == 3) {
            user.getFollowInfo().setFollowStatus(2L);
        } else {
            user.getFollowInfo().setFollowStatus(1L);
        }
        com.bytedance.android.live.core.b.a.c("LiveRecommendViewBinder", "关注成功,id=" + user.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(User user, Throwable th) throws Exception {
        com.bytedance.android.live.core.b.a.c("LiveRecommendViewBinder", "关注失败,id=" + user.getId());
        com.bytedance.android.live.core.b.a.c("LiveRecommendViewBinder", "关注失败, 原因：" + th.getMessage());
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class) && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).c());
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_recommend_user_follow_failure, "string", "ttlive_recommend_user_follow_failure"));
        }
    }

    private void d(C0173a c0173a, d dVar) {
        if (dVar == null || dVar.d == null) {
            c0173a.c.setVisibility(8);
            c0173a.j.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(dVar.d.c) && !TextUtils.isEmpty(dVar.d.d)) {
            UIUtils.setText(c0173a.c, dVar.d.c);
            UIUtils.setText(c0173a.j, dVar.d.d);
            c0173a.c.setVisibility(0);
            c0173a.j.setVisibility(0);
            return;
        }
        if (!TextUtils.isEmpty(dVar.d.c)) {
            UIUtils.setText(c0173a.c, dVar.d.c);
            c0173a.c.setVisibility(0);
            c0173a.j.setVisibility(8);
        } else if (!TextUtils.isEmpty(dVar.d.d)) {
            UIUtils.setText(c0173a.c, dVar.d.d);
            c0173a.c.setVisibility(0);
            c0173a.j.setVisibility(8);
        } else {
            c0173a.c.setVisibility(8);
            c0173a.j.setVisibility(8);
        }
    }

    private void a(boolean z, C0173a c0173a, d dVar) {
        if (z) {
            c0173a.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_follow_btn, "drawable", "ttlive_bg_follow_btn"));
            UIUtils.setText(c0173a.d, dVar.d.a);
        } else {
            c0173a.d.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_follow_press_btn, "drawable", "ttlive_bg_follow_press_btn"));
            UIUtils.setText(c0173a.d, dVar.d.b);
        }
        c0173a.i.setEnabled(z);
        c0173a.d.setEnabled(z);
    }

    public void a(C0173a c0173a, d dVar) {
        if (dVar == null) {
            return;
        }
        long j = dVar.a;
        if (j == 1) {
            b(c0173a, dVar);
        } else if (j == 2) {
            c(c0173a, dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecommendViewBinder.java */
    /* renamed from: com.bytedance.android.livesdk.official.feed.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class C0173a extends RecyclerView.ViewHolder {
        public HSImageView a;
        public TextView b;
        public TextView c;
        public TextView d;
        public LottieAnimationView e;
        public ViewGroup f;
        public ProgressBar g;
        public View h;
        public ViewGroup i;
        private TextView j;

        public C0173a(View view) {
            super(view);
            this.a = (HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar")), HSImageView.class, "com.byted.broadcast.lite");
            this.b = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_username, "id", "tv_username")), TextView.class, "com.byted.broadcast.lite");
            this.c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_secend_cell_info, "id", "tv_secend_cell_info")), TextView.class, "com.byted.broadcast.lite");
            this.j = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tv_item_third_cell_info, "id", "tv_item_third_cell_info")), TextView.class, "com.byted.broadcast.lite");
            this.d = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_follow, "id", "btn_follow")), TextView.class, "com.byted.broadcast.lite");
            this.e = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_animation, "id", "live_animation")), LottieAnimationView.class, "com.byted.broadcast.lite");
            this.f = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.living_view, "id", "living_view")), ViewGroup.class, "com.byted.broadcast.lite");
            this.g = (ProgressBar) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.follow_progress, "id", "follow_progress")), ProgressBar.class, "com.byted.broadcast.lite");
            this.h = view.findViewById(ZeusTransformUtils.mapRes(R.id.avatar_border_view, "id", "avatar_border_view"));
            this.i = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_follow_container, "id", "btn_follow_container")), ViewGroup.class, "com.byted.broadcast.lite");
        }
    }
}
