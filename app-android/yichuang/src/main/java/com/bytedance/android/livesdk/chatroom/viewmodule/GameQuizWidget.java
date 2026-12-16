package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Activity;
import android.graphics.Color;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.model.q;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.message.model.ay;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GameQuizWidget extends LiveWidget implements WeakHandler.IHandler, com.ss.ugc.live.b.a.c.g {
    private static int d = -1;
    private static int e = -1;
    private com.bytedance.android.livesdk.chatroom.widget.d a;
    private boolean b;
    private long c;
    private a f = new a();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface GameQuizApi {
        @GET("/live/gamb/_get")
        Observable<com.bytedance.android.live.network.response.d<List<q>>> checkQuizState(@Query("room_id") long j);
    }

    public void handleMsg(Message message) {
    }

    public GameQuizWidget() {
        if (d == -1) {
            d = Color.parseColor("#FF2200");
            e = Color.parseColor("#404040");
        }
    }

    public void onCreate() {
        super.onCreate();
        WeakHandler weakHandler = new WeakHandler(this);
        this.b = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.c = ((Long) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room_id"), Long.class, "com.byted.broadcast.lite")).longValue();
        if (this.b) {
            if (!((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                weakHandler.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$GameQuizWidget$HnA-XSsq2PGGYM-iudZ08j6dreQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        GameQuizWidget.this.e();
                    }
                }, 2000L);
            }
        } else if (((Activity) ZeusTransformUtils.preCheckCast(this.context, Activity.class, "com.byted.broadcast.lite")).getRequestedOrientation() == 1) {
            a();
            if (ba.a() != null) {
                ba.a().a(MessageType.GAME_QUIZ.getIntType(), this);
            }
        }
        al.a().a(ToolbarButton.GAME_QUIZ, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        if (isViewValid()) {
            b();
            com.bytedance.android.livesdk.ao.b.ar.setValue(true);
        }
    }

    public void onDestroy() {
        if (!this.b && ba.a() != null) {
            ba.a().a(this);
        }
        c();
        super.onDestroy();
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        q a2 = ((ay) ZeusTransformUtils.preCheckCast((com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite"), ay.class, "com.byted.broadcast.lite")).a();
        if (a2 != null && a2.b() == 1 && a2.a() == this.c) {
            b();
        }
    }

    private void a() {
        ((GameQuizApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(GameQuizApi.class), GameQuizApi.class, "com.byted.broadcast.lite")).checkQuizState(this.c).compose(getAutoUnbindTransformer()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$GameQuizWidget$EwTW53lTWq8GQwLW0DxEJNdFTpE
            public final void accept(Object obj) {
                GameQuizWidget.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$GameQuizWidget$9_y94t3mUlUx2HJyBnpQ2chhjqA
            public final void accept(Object obj) {
                GameQuizWidget.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (!isViewValid() || dVar == null || dVar.statusCode != 0 || dVar.data == 0 || ((List) ZeusTransformUtils.preCheckCast(dVar.data, List.class, "com.byted.broadcast.lite")).size() <= 0) {
            return;
        }
        Iterator it = ((List) ZeusTransformUtils.preCheckCast(dVar.data, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            if (((q) ZeusTransformUtils.preCheckCast(it.next(), q.class, "com.byted.broadcast.lite")).b() == 1) {
                b();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        th.printStackTrace();
        Logger.e(th.toString());
    }

    private void b() {
        SpannableString spannableString;
        if (this.b) {
            spannableString = new SpannableString(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_game_quiz_anchor_tip, "string", "ttlive_live_game_quiz_anchor_tip")));
            spannableString.setSpan(new ForegroundColorSpan(d), 0, spannableString.length(), 33);
        } else {
            String nickName = ((Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite")).getOwner().getNickName();
            if (TextUtils.isEmpty(nickName)) {
                nickName = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_anchor, "string", "ttlive_anchor"));
            }
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_game_quiz_audience_tip, "string", "ttlive_live_game_quiz_audience_tip"));
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(d);
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(e);
            SpannableString spannableString2 = new SpannableString(nickName + a2);
            spannableString2.setSpan(foregroundColorSpan, 0, nickName.length(), 33);
            spannableString2.setSpan(foregroundColorSpan2, nickName.length(), spannableString2.length(), 33);
            spannableString = spannableString2;
        }
        if (this.a == null) {
            this.a = new com.bytedance.android.livesdk.chatroom.widget.d(this.context, this.b, spannableString, this.f.a());
        }
        if (!this.a.isShowing()) {
            this.a.show();
        } else {
            this.a.a();
        }
    }

    private void c() {
        com.bytedance.android.livesdk.chatroom.widget.d dVar = this.a;
        if (dVar == null || !dVar.isShowing()) {
            return;
        }
        this.a.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        int i;
        int i2;
        int i3;
        String format = String.format(Locale.US, "https://hotsoon.snssdk.com/hotsoon/in_app/common_live/game_guess/?room_id=%s&anchor_id=%s&user_id=%s", Long.valueOf(this.c), ((Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite")).getOwner().getId(), TTLiveSDKContext.getHostService().g().b());
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite");
        DisplayMetrics displayMetrics = ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDisplayMetrics();
        if (fragmentActivity.getRequestedOrientation() == 0) {
            i = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i2 = i;
            i3 = 8388613;
        } else {
            i = (int) (displayMetrics.widthPixels / displayMetrics.density);
            i2 = 400;
            i3 = 80;
        }
        LiveDialogFragment.show(fragmentActivity, (DialogFragment) ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(format).c(i).d(i2).g(i3).a("button").a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class a implements n.b {
        private View b;

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            n.b.CC.$default$a(this, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
            n.b.CC.$default$a(this, newToolbarModel);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            n.b.CC.$default$b(this, view, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(boolean z) {
            n.b.CC.$default$b(this, z);
        }

        private a() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            this.b = view;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GameQuizWidget.this.d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int[] a() {
            int[] iArr = {0, 0};
            View view = this.b;
            if (view == null) {
                return iArr;
            }
            view.getLocationOnScreen(iArr);
            return iArr;
        }
    }
}
