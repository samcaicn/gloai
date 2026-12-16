package com.bytedance.android.livesdk.official.taskpacket;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.base.model.user.l;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.live.core.rxutils.autodispose.v;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.df;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OfficialTaskEntryWidget extends LiveRecyclableWidget implements Observer<d>, b {
    private ImageView a;
    private TextView b;
    private ObjectAnimator c;
    private View d;
    private a f;
    private Room h;
    private boolean j;
    private LiveDialogFragment k;
    private long e = Long.MAX_VALUE;
    private String g = (String) ZeusTransformUtils.preCheckCast(LiveSettingKeys.OFFICIAL_TASK_PACKET_URL.getValue(), String.class, "com.byted.broadcast.lite");
    private boolean i = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        this.i = ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cJ.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.a = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_douyin_official_task_entry_icon, "id", "ttlive_douyin_official_task_entry_icon")), ImageView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_official_task_entry_count, "id", "douyin_official_task_entry_count")), TextView.class, "com.byted.broadcast.lite");
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_douyin_official_task_entry_animate, "id", "ttlive_douyin_official_task_entry_animate"));
        this.f = new a();
        this.contentView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.official.taskpacket.OfficialTaskEntryWidget.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                    OfficialTaskEntryWidget.this.d();
                } else if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OfficialTaskEntryWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                    OfficialTaskEntryWidget.this.c();
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_no_network, "string", "ttlive_live_no_network"));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        LiveDialogFragment liveDialogFragment = this.k;
        if ((liveDialogFragment == null || !liveDialogFragment.isShowing()) && this.h != null) {
            int i = (int) (r0.widthPixels / ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDisplayMetrics().density);
            this.k = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(this.g).c(i).d(Math.max((int) (i * 1.44d), 540)).a(8, 8, 0, 0).e(0).h(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"))).g(80).a();
            if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
                LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) this.k);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setEnterFrom("official_room").setSource("red_package").build()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$OfficialTaskEntryWidget$iR-JBjdO_XdyssNe6RwyxteE7EM
            public final void accept(Object obj) {
                OfficialTaskEntryWidget.this.a((h) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$OfficialTaskEntryWidget$q7CLv-Y07_0Si9yAEBrHTeSE5ms
            public final void accept(Object obj) {
                OfficialTaskEntryWidget.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar) throws Exception {
        e();
        c();
    }

    private void e() {
        ((y) ZeusTransformUtils.preCheckCast(((DouyinOfficialTaskService) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(DouyinOfficialTaskService.class), DouyinOfficialTaskService.class, "com.byted.broadcast.lite")).queryTaskStatus("https://webcast-i.amemv.com/webcast/dtask/info/", true, this.h.getOwnerUserId()).filter(new Predicate() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$OfficialTaskEntryWidget$ReAHTKRoQl7KrwzYHo3SGGO4T7I
            public final boolean test(Object obj) {
                boolean b;
                b = OfficialTaskEntryWidget.b((com.bytedance.android.live.network.response.d) obj);
                return b;
            }
        }).map(new Function() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$OfficialTaskEntryWidget$FEjddaUAF0Zf3vJXSgNRaRVSTGo
            public final Object apply(Object obj) {
                df a;
                a = OfficialTaskEntryWidget.a((com.bytedance.android.live.network.response.d) obj);
                return a;
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$OfficialTaskEntryWidget$G03R4tghVt6Q3e-VQW06ximUwmw
            public final void accept(Object obj) {
                OfficialTaskEntryWidget.this.a((df) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$OfficialTaskEntryWidget$lJK7CIjd6WHgrKjVJScThssPjQk
            public final void accept(Object obj) {
                OfficialTaskEntryWidget.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(com.bytedance.android.live.network.response.d dVar) throws Exception {
        return (dVar == null || dVar.data == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ df a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        return (df) ZeusTransformUtils.preCheckCast(dVar.data, df.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(df dfVar) throws Exception {
        if (dfVar.f) {
            if (this.dataCenter != null) {
                this.dataCenter.a("data_official_task_count", Long.valueOf(dfVar.c));
                this.dataCenter.a("data_task_entry_visible", true);
            }
            f();
            return;
        }
        UIUtils.setViewVisibility(this.contentView, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        f.a("ttlive_dtask_info_all", 1, jSONObject);
        UIUtils.setViewVisibility(this.contentView, 8);
    }

    public void b(Object[] objArr) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.h = room;
        if (room == null) {
            return;
        }
        this.f.a2((b) this);
        if (this.dataCenter != null && this.dataCenter.e("data_task_entry_visible") != null && this.dataCenter.e("data_official_task_count") != null) {
            UIUtils.setViewVisibility(this.contentView, ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_task_entry_visible", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 0 : 8);
            a(((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_official_task_count", Long.MAX_VALUE), Long.class, "com.byted.broadcast.lite")).longValue());
        } else {
            UIUtils.setViewVisibility(this.contentView, 8);
        }
        this.j = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (this.dataCenter == null || this.dataCenter.b("data_room", (Object) null) == null) {
            return;
        }
        e();
        ((v) ZeusTransformUtils.preCheckCast(TTLiveSDKContext.getHostService().g().i().as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this)), v.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.official.taskpacket.-$$Lambda$OfficialTaskEntryWidget$wBK9CwNPcbfQ-ptR3RANLQZTiPc
            public final void accept(Object obj) {
                OfficialTaskEntryWidget.this.a((l) obj);
            }
        });
        this.dataCenter.a("data_official_task_count", this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(l lVar) throws Exception {
        if (lVar != null && ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            e();
        } else {
            a(0L);
        }
    }

    public void a_() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.c = null;
        }
        this.f.detachView();
        this.e = Long.MAX_VALUE;
        UIUtils.setViewVisibility(this.b, 8);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_douyin_official_task_entry_widget, "layout", "ttlive_douyin_official_task_entry_widget");
    }

    private void f() {
        if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.cM.setValue(true);
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.d, "rotation", 0.0f, 12.0f, -7.0f, 4.0f, 0.0f).setDuration(268L);
        this.c = duration;
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.official.taskpacket.OfficialTaskEntryWidget.2
            int a = 1;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                OfficialTaskEntryWidget.this.d.setRotation(0.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                int i = this.a + 1;
                this.a = i;
                if (i == 2) {
                    OfficialTaskEntryWidget.this.c.setStartDelay(732L);
                    OfficialTaskEntryWidget.this.c.start();
                }
            }
        });
        this.c.setStartDelay(1000L);
        this.c.start();
    }

    @Override // com.bytedance.android.livesdk.official.taskpacket.b
    public void a(long j) {
        int i;
        String str;
        if (this.e <= j) {
            return;
        }
        UIUtils.setViewVisibility(this.contentView, 0);
        this.e = j;
        ImageView imageView = this.a;
        if (j == 0) {
            i = R.drawable.ttlive_douyin_official_task_entry_done;
            str = "ttlive_douyin_official_task_entry_done";
        } else {
            i = R.drawable.ttlive_douyin_official_task_entry_progress;
            str = "ttlive_douyin_official_task_entry_progress";
        }
        imageView.setImageResource(ZeusTransformUtils.mapRes(i, "drawable", str));
        UIUtils.setViewVisibility(this.b, j == 0 ? 8 : 0);
        if (j != 0) {
            UIUtils.setText(this.b, String.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdk.official.taskpacket.b
    public void a(String str) {
        LiveDialogFragment liveDialogFragment = this.k;
        if (liveDialogFragment != null && liveDialogFragment.isShowing()) {
            this.k.dismiss();
        }
        com.bytedance.android.live.browser.webview.b.d a = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(str).c(this.j ? 274 : 178).d(this.j ? 500 : 325).f(0).e(0).d(true).b(true).h(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.transparent, "color", "transparent"))).g(17).f(false).a();
        if (ZeusTransformUtils.instanceOf(this.context, FragmentActivity.class)) {
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) a);
        }
    }

    @Override // com.bytedance.android.livesdk.official.taskpacket.b
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.g = str;
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_official_task_count") && dVar.b() != null) {
            a(((Long) ZeusTransformUtils.preCheckCast(dVar.b(), Long.class, "com.byted.broadcast.lite")).longValue());
        }
    }
}
