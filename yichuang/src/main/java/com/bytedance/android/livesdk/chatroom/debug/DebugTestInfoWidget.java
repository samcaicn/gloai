package com.bytedance.android.livesdk.chatroom.debug;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.ws.LiveWsManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DebugTestInfoWidget extends LiveRecyclableWidget {
    private TextView a;
    private TextView b;
    private TextView c;
    private TextView d;
    private TextView e;
    private Button f;
    private Button g;
    private ImageView h;
    private ViewGroup i;
    private String j;
    private String k;
    private String l;
    private String m;
    private boolean n = false;
    private LiveWsManager.OnLiveWsConnectListener o = new LiveWsManager.OnLiveWsConnectListener() { // from class: com.bytedance.android.livesdk.chatroom.debug.DebugTestInfoWidget.1
        public void onConnected() {
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.debug.DebugTestInfoWidget.1.1
                @Override // java.lang.Runnable
                public void run() {
                    DebugTestInfoWidget.this.e.setText("Message Fetch Strategy: WS");
                }
            });
        }

        public void onDisconnect() {
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.debug.DebugTestInfoWidget.1.2
                @Override // java.lang.Runnable
                public void run() {
                    DebugTestInfoWidget.this.e.setText("Message Fetch Strategy: HTTP");
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface SendLarkInterface {
        @GET
        Observable<d> sendLarkMessage(@Url String str, @Query("email") String str2, @Query("content") String str3);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_debug_test_info_view, "layout", "ttlive_debug_test_info_view");
    }

    public void a(Object[] objArr) {
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_uid, "id", "tv_uid")), TextView.class, "com.byted.broadcast.lite");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_did, "id", "tv_did")), TextView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_room_id, "id", "tv_room_id")), TextView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_anchor_id, "id", "tv_anchor_id")), TextView.class, "com.byted.broadcast.lite");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_message_fetch_mode, "id", "tv_message_fetch_mode")), TextView.class, "com.byted.broadcast.lite");
        this.f = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btn_copy, "id", "btn_copy")), Button.class, "com.byted.broadcast.lite");
        this.g = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btn_send_lark, "id", "btn_send_lark")), Button.class, "com.byted.broadcast.lite");
        this.h = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_close, "id", "iv_close")), ImageView.class, "com.byted.broadcast.lite");
        this.i = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_info_content, "id", "ttlive_info_content")), ViewGroup.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        ViewGroup viewGroup = this.i;
        this.n = (viewGroup == null || viewGroup.getVisibility() == 0) ? false : true;
        if (this.dataCenter != null) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            if (room != null) {
                this.l = String.valueOf(room.getId());
                this.m = room.getOwnerUserId();
            }
            this.j = TTLiveSDKContext.getHostService().g().b();
            this.k = TTLiveSDKContext.getHostService().a().getServerDeviceId();
            this.a.setText("UID: " + this.j);
            this.b.setText("DID: " + this.k);
            this.c.setText("Room ID: " + this.l);
            this.d.setText("Anchor ID: " + this.m);
            this.f.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.debug.-$$Lambda$DebugTestInfoWidget$qX10w2NvOt5XGmDIE63u6tz83Nw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DebugTestInfoWidget.this.c(view);
                }
            });
            this.g.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.debug.-$$Lambda$DebugTestInfoWidget$Mq3y1MtMc4NMCTYpC1kqfZljQdc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DebugTestInfoWidget.this.b(view);
                }
            });
            this.h.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.debug.-$$Lambda$DebugTestInfoWidget$dmsHdehfQtMjNKWsjxb4w9x3r3M
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DebugTestInfoWidget.this.a(view);
                }
            });
            LiveWsManager.getInstance().setLiveWsConnectListener(this.o);
            String str = LiveWsManager.getInstance().isWsConnected() ? "WS" : "HTTP";
            this.e.setText("Message Fetch Strategy: " + str);
            Logger.d("DebugTestInfoWidget", "is virtual env:" + com.bytedance.android.live.m.b.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (!this.n) {
            UIUtils.setViewVisibility(this.i, 8);
            this.h.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_debug_more, "drawable", "ttlive_ic_debug_more"));
        } else {
            UIUtils.setViewVisibility(this.i, 0);
            this.h.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_close, "drawable", "ttlive_ic_close"));
        }
        this.n = !this.n;
    }

    private void b() {
        if (this.context == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.context);
        builder.setTitle("输入邮箱前缀(例如zhuyifan.2019)");
        final EditText editText = new EditText(this.context);
        builder.setView(editText);
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.debug.-$$Lambda$DebugTestInfoWidget$SqMLOuxXE_nLjEXmwT4KeKgYVvU
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DebugTestInfoWidget.this.a(editText, dialogInterface, i);
            }
        });
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.debug.-$$Lambda$DebugTestInfoWidget$4nlL4edAk0GWlfB08dHnQATrIUM
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DebugTestInfoWidget.a(dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(EditText editText, DialogInterface dialogInterface, int i) {
        final DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
        ((y) ZeusTransformUtils.preCheckCast(((SendLarkInterface) ZeusTransformUtils.preCheckCast(h.k().b().a(SendLarkInterface.class), SendLarkInterface.class, "com.byted.broadcast.lite")).sendLarkMessage("https://cloudapi.bytedance.net/faas/services/tt9128t2acv5z2sx85/invoke/sendMsgToPeople", editText.getText().toString().toLowerCase().trim() + "@bytedance.com", "房间调试信息:\nUID: " + this.j + "\nDID: " + this.k + "\nRoom ID: " + this.l + "\nAnchor ID: " + this.m + "\nMessage Fetch Strategy: " + (LiveWsManager.getInstance().isWsConnected() ? "WS" : "HTTP")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.debug.-$$Lambda$DebugTestInfoWidget$IZ4KWXqCIuvzxw-szObuCnSqYMY
            public final void accept(Object obj) {
                DebugTestInfoWidget.a(dialogInterface2, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.debug.-$$Lambda$DebugTestInfoWidget$rS9-x3t3hIf3Wdkds5xm4nT4H5w
            public final void accept(Object obj) {
                DebugTestInfoWidget.a(dialogInterface2, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, d dVar) throws Exception {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, Throwable th) throws Exception {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).cancel();
    }

    private void c() {
        au.a("据抖音要求，剪贴板为敏感权限，不允许复制。请使用发送lark替代");
    }

    public void a_() {
        LiveWsManager.getInstance().setLiveWsConnectListener((LiveWsManager.OnLiveWsConnectListener) null);
    }
}
