package com.bytedance.android.livesdk.broadcast;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;

/* compiled from: OpenTransparentHybridActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\u0007\u001a\u00020\u0004H\u0014¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenTransparentHybridActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenTransparentHybridActivity extends AppCompatActivity {
    public static final a a = new a(null);
    private static Room b;
    private static int c;
    private static String d;

    /* compiled from: OpenTransparentHybridActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<ab> {
        final /* synthetic */ OpenTransparentHybridActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(OpenTransparentHybridActivity openTransparentHybridActivity) {
            super(0);
            this.a = (OpenTransparentHybridActivity) ZeusTransformUtils.wrapperContextForParams(openTransparentHybridActivity, OpenTransparentHybridActivity.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            this.a.finish();
        }
    }

    /* compiled from: OpenTransparentHybridActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J6\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001e2\b\b\u0002\u0010\t\u001a\u00020\nJ\u001e\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenTransparentHybridActivity$Companion;", "", "()V", "curRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getCurRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setCurRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "currUserCount", "", "getCurrUserCount", "()I", "setCurrUserCount", "(I)V", "schemaUrl", "", "getSchemaUrl", "()Ljava/lang/String;", "setSchemaUrl", "(Ljava/lang/String;)V", "handleSchema", "", "context", "Landroid/content/Context;", "showUserDialog", "activity", "Landroid/app/Activity;", "room", "errCallback", "Lkotlin/Function0;", "start", "userCount", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: OpenTransparentHybridActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "rankType", "", "invoke", "(Ljava/lang/Integer;)Ljava/lang/Void;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.broadcast.OpenTransparentHybridActivity$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0044a extends m implements Function1 {
            final /* synthetic */ Activity a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0044a(Activity activity) {
                super(1);
                this.a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            }

            public /* synthetic */ Object invoke(Object obj) {
                return a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
            }

            public final Void a(Integer num) {
                if (!k.a()) {
                    return null;
                }
                Toast.makeText((Context) ZeusTransformUtils.preCheckCast(this.a, Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("在线观众列表打开失败", CharSequence.class, "com.byted.broadcast.lite"), 0).show();
                return null;
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final void a(Room room) {
            OpenTransparentHybridActivity.b = room;
        }

        public final void a(int i) {
            OpenTransparentHybridActivity.c = i;
        }

        public final void a(String str) {
            OpenTransparentHybridActivity.d = str;
        }

        public final void a(Context context, Room room, int i) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(room, "room");
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a((String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite"));
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(room);
            ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a(i);
            ZeusTransformUtils.startActivity(context2, new Intent(context2, (Class<?>) OpenTransparentHybridActivity.class), "com.byted.broadcast.lite");
        }

        public final void a(Activity activity, Room room, Function0<ab> function0, int i) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            if (activity2 == null || room == null) {
                return;
            }
            h.a().a("livesdk_rd_live_user_rank_click_enter", ak.a(new n[]{t.a("live_type", "video_live"), t.a("function_type", "")}), new Object[]{new s(), Room.class});
            long currentTimeMillis = System.currentTimeMillis();
            IRankService iRankService = (IRankService) ZeusTransformUtils.preCheckCast(e.a(IRankService.class), IRankService.class, "com.byted.broadcast.lite");
            if (iRankService != null) {
                iRankService.showAnnieRankDialog((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), IHostAction.IBeautyValueChangeService.GENDER_MALE, -1, room, String.valueOf(i), currentTimeMillis, (Function1) ZeusTransformUtils.preCheckCast(new C0044a(activity2), Function1.class, "com.byted.broadcast.lite"), (DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new b(function02), DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"), true);
            }
            if (k.a() && e.a(IRankService.class) == null) {
                Toast.makeText((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("service is null", CharSequence.class, "com.byted.broadcast.lite"), 0).show();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: OpenTransparentHybridActivity.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements DialogInterface.OnDismissListener {
            final /* synthetic */ Function0 a;

            b(Function0 function0) {
                this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Function0 function0 = this.a;
                if (function0 != null) {
                }
            }
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        ILiveService liveService;
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(67108864);
        }
        super.onCreate(savedInstanceState);
        setContentView((View) ZeusTransformUtils.preCheckCast(new FrameLayout((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite")), View.class, "com.byted.broadcast.lite"));
        String str = d;
        if (str != null) {
            if (str != null && (liveService = TTLiveService.getLiveService()) != null) {
                liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), Uri.parse(d));
            }
            d = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            return;
        }
        a.a((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"), b, (Function0) ZeusTransformUtils.preCheckCast(new b(this), Function0.class, "com.byted.broadcast.lite"), c);
    }

    public void onDestroy() {
        super.onDestroy();
        b = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
    }
}
