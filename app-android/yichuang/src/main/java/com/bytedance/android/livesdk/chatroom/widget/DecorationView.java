package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.api.AppointmentApi;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Reservation;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DecorationView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\r\b\u0007\u0018\u0000 b2\u00020\u0001:\u0002abB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\b\u00105\u001a\u000206H\u0002J\u001a\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u000f2\b\u00109\u001a\u0004\u0018\u00010\u000fH\u0002J\u0006\u0010:\u001a\u00020;J\u0010\u0010<\u001a\u0002062\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u0002062\u0006\u0010@\u001a\u00020\u0007H\u0002J\b\u0010A\u001a\u000206H\u0002J\u0010\u0010B\u001a\u00020\u00072\u0006\u0010=\u001a\u00020>H\u0002J\b\u0010C\u001a\u000206H\u0002J\"\u0010D\u001a\u0002062\b\u0010E\u001a\u0004\u0018\u00010\u000f2\u0006\u0010F\u001a\u00020)2\u0006\u0010G\u001a\u00020\nH\u0002J\b\u0010H\u001a\u000206H\u0002J\u0018\u0010I\u001a\u0002062\u0006\u0010J\u001a\u00020K2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001a\u0010L\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u000f2\b\u00109\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010M\u001a\u000206H\u0002J\u0010\u0010N\u001a\u0002062\u0006\u0010O\u001a\u00020\u0007H\u0002J\b\u0010P\u001a\u000206H\u0014J\u0010\u0010Q\u001a\u00020\u00072\u0006\u0010R\u001a\u00020>H\u0016J\u0010\u0010S\u001a\u00020\u00072\u0006\u0010=\u001a\u00020>H\u0016J\u0018\u0010T\u001a\u0002062\u0006\u0010U\u001a\u00020V2\u0006\u0010O\u001a\u00020\u0007H\u0003J\u0006\u0010W\u001a\u000206J\b\u0010X\u001a\u000206H\u0002J\u0010\u0010Y\u001a\u0002062\u0006\u0010Z\u001a\u00020\u0007H\u0002J\b\u0010[\u001a\u000206H\u0002J\u0010\u0010\\\u001a\u0002062\b\u0010]\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010^\u001a\u0002062\u0006\u0010_\u001a\u00020\u0014H\u0002J\u000e\u0010`\u001a\u0002062\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00020\u00058F¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00100\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b1\u00102R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/DecorationView;", "Landroid/widget/FrameLayout;", "parent", "Landroid/view/ViewGroup;", "roomDecoration", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "isAnchor", "", "previewOnly", "validArea", "", "callback", "Lcom/bytedance/android/livesdk/chatroom/widget/DecorationView$Callback;", "(Landroid/view/ViewGroup;Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;ZZ[ILcom/bytedance/android/livesdk/chatroom/widget/DecorationView$Callback;)V", "bottomRegionV", "Landroid/view/View;", "deleteRegionV", "imageView", "Landroid/widget/ImageView;", "mDownX", "", "mDownY", "mHalfHeight", "", "mHalfWidth", "mHeight", "mLastX", "mLastY", "mNeedUpdatePosition", "mText", "", "mWidth", "msgRegionV", "reserveButton", "Landroid/widget/TextView;", "getRoomDecoration", "()Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "screenHeight", "screenWidth", "sourcePos", "sourceRect", "Landroid/graphics/Rect;", "stickerDeleteBtn", "Landroid/widget/Button;", "targetPos", "targetRect", "textView", "touchSlop", "type", "getType", "()I", "warnRegionLayout", "withinRect", "deleteSticker", "", "detectDeleteRegion", "source", "target", "getDecorationInfo", "Lorg/json/JSONObject;", "handleClick", "event", "Landroid/view/MotionEvent;", "hideTopWidget", "isHide", "hideWarnRegion", "inButtonRegion", "initDecorationLayout", "initRect", "view", "rect", "pos", "initView", "initWarnRegionLayout", "context", "Landroid/content/Context;", "isWithin", "logReservationClick", "logReservationShow", "isReserved", "onAttachedToWindow", "onInterceptTouchEvent", "ev", "onTouchEvent", "reserve", "appointmentId", "", "resetText", "setCancelReserveStatus", "setDecorationLayout", "updateRoomDecoration", "setReservedStatus", "setText", "text", "showWarnRegion", "alpha", "updateValidArea", "Callback", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.widget.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DecorationView extends FrameLayout {
    public static final b a = new b(null);
    private final boolean A;
    private boolean B;
    private int[] C;
    private int[] D;
    private final Rect E;
    private final Rect F;
    private final RoomDecoration b;
    private final ImageView c;
    private final TextView d;
    private final TextView e;
    private Button f;
    private View g;
    private View h;
    private View i;
    private View j;
    private int[] k;
    private int l;
    private int m;
    private int n;
    private int o;
    private final int p;
    private final int q;
    private float r;
    private float s;
    private float t;
    private float u;
    private boolean v;
    private String w;
    private final boolean x;
    private final a y;
    private final int z;

    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/DecorationView$Callback;", "", "deleteDecoration", "", "roomDecoration", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "hideTitleLayout", "isHide", "", "onDecorationUpdate", "showKeyboard", "text", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a(RoomDecoration roomDecoration);

        void a(String str, RoomDecoration roomDecoration);

        void a(boolean z);

        void e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        final /* synthetic */ long b;
        final /* synthetic */ boolean c;

        d(long j, boolean z) {
            this.b = j;
            this.c = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
            DecorationView.this.a(this.b, this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_reserve_success, "string", "ttlive_reserve_success"));
            DecorationView.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_reserve_fail, "string", "ttlive_reserve_fail"));
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel_reserve_success, "string", "ttlive_cancel_reserve_success"));
            DecorationView.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Throwable> {
        public static final i a = new i();

        i() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_reserve_fail, "string", "ttlive_reserve_fail"));
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends m implements Function1<Integer, ab> {
        final /* synthetic */ GradientDrawable a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(GradientDrawable gradientDrawable) {
            super(1);
            this.a = gradientDrawable;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(int i) {
            this.a.setColor(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k extends m implements Function1<Integer, ab> {
        k() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
            return ab.a;
        }

        public final void a(int i) {
            DecorationView.this.e.setTextColor(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecorationView(ViewGroup viewGroup, RoomDecoration roomDecoration, boolean z, boolean z2, int[] iArr, a aVar) {
        super((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(viewGroup, "parent");
        kotlin.jvm.internal.l.d(roomDecoration, "roomDecoration");
        kotlin.jvm.internal.l.d(iArr, "validArea");
        this.C = new int[2];
        this.D = new int[2];
        this.E = new Rect();
        this.F = new Rect();
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_decoration_view, "layout", "ttlive_decoration_view"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.b = roomDecoration;
        this.x = z;
        this.k = iArr;
        this.y = aVar2;
        this.p = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.q = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.room_decoration_image, "id", "room_decoration_image"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.room_decoration_image)");
        this.c = (ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.room_decoration_text, "id", "room_decoration_text"));
        kotlin.jvm.internal.l.b(findViewById2, "findViewById(R.id.room_decoration_text)");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.room_decoration_button, "id", "room_decoration_button"));
        kotlin.jvm.internal.l.b(findViewById3, "findViewById(R.id.room_decoration_button)");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        ViewConfiguration viewConfiguration = ViewConfiguration.get((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(viewConfiguration, "ViewConfiguration.get(context)");
        this.z = viewConfiguration.getScaledTouchSlop();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "parent.context");
        a(context, viewGroup);
        this.A = z2;
    }

    public final RoomDecoration getRoomDecoration() {
        if (this.x) {
            this.b.setScreenWidth(this.p);
            this.b.setScreenHeight(this.q);
        }
        return this.b;
    }

    private final void a(Context context, ViewGroup viewGroup) {
        ZeusTransformUtils.inflate((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.ttlive_decoration_sticker_region_warn, "layout", "ttlive_decoration_sticker_region_warn"), viewGroup, "com.byted.broadcast.lite");
        this.g = viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.layout_region_v, "id", "layout_region_v"));
        this.h = viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.delete_region_v, "id", "delete_region_v"));
        this.i = viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.message_region_v, "id", "message_region_v"));
        this.j = viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.bottom_region_v, "id", "bottom_region_v"));
        this.f = (Button) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.delete_sticker_btn, "id", "delete_sticker_btn")), Button.class, "com.byted.broadcast.lite");
    }

    public final void a(int[] iArr) {
        kotlin.jvm.internal.l.d(iArr, "validArea");
        this.k = iArr;
        float x = getX();
        int[] iArr2 = this.k;
        if (x < iArr2[2]) {
            setX(iArr2[2]);
        } else {
            float x2 = getX() + this.l;
            int[] iArr3 = this.k;
            if (x2 > iArr3[3]) {
                setX(iArr3[3]);
            }
        }
        float y = getY();
        int[] iArr4 = this.k;
        if (y < iArr4[0]) {
            setY(iArr4[0]);
            return;
        }
        float y2 = getY();
        int i2 = this.m;
        float f2 = y2 + i2;
        int[] iArr5 = this.k;
        if (f2 > iArr5[1]) {
            setY(iArr5[1] - i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    private final void b() {
        List urls;
        ImageModel image = getRoomDecoration().getImage();
        if (image == null || (urls = image.getUrls()) == null) {
            return;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(urls, Iterable.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(iterable, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                kotlin.jvm.internal.l.b((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), "it");
                if (!(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(r1, CharSequence.class, "com.byted.broadcast.lite")))) {
                    break;
                }
            }
        }
        d();
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.c, getRoomDecoration().getImage(), (z.a) ZeusTransformUtils.preCheckCast(new c(), z.a.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/DecorationView$initView$2", "Lcom/bytedance/android/live/core/utils/ImageUtil$ImageLoadListener;", "isFirstInvoke", "", "onLoadFailed", "", "imageModel", "Lcom/bytedance/android/live/base/model/ImageModel;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onLoadStarted", "onLoadSuccess", "width", "", "height", "fromNetwork", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements z.a {
        private boolean b;

        public void a(ImageModel imageModel) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
        }

        public void a(ImageModel imageModel, Exception exc) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            kotlin.jvm.internal.l.d(exc, "e");
        }

        /* compiled from: DecorationView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends m implements Function1<Integer, ab> {
            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
                return ab.a;
            }

            public final void a(int i) {
                DecorationView.this.d.setTextColor(i);
            }
        }

        c() {
        }

        public void a(ImageModel imageModel, int i, int i2, boolean z) {
            kotlin.jvm.internal.l.d(imageModel, "imageModel");
            if (this.b) {
                return;
            }
            this.b = true;
            DecorationView decorationView = DecorationView.this;
            decorationView.l = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(decorationView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i / 2.0f);
            DecorationView decorationView2 = DecorationView.this;
            decorationView2.m = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(decorationView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i2 / 2.0f);
            DecorationView decorationView3 = DecorationView.this;
            decorationView3.n = decorationView3.l / 2;
            DecorationView decorationView4 = DecorationView.this;
            decorationView4.o = decorationView4.m / 2;
            DecorationView.this.setDecorationLayout(true);
            if (DecorationView.this.x && DecorationView.this.y != null) {
                DecorationView.this.y.e();
            }
            if (1 == DecorationView.this.getRoomDecoration().getType()) {
                ViewGroup.LayoutParams layoutParams = DecorationView.this.d.getLayoutParams();
                if (layoutParams == null) {
                    throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (DecorationView.this.getRoomDecoration().getInputRect() != null && DecorationView.this.getRoomDecoration().getInputRect().length == 4) {
                    layoutParams2.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), DecorationView.this.getRoomDecoration().getInputRect()[0] / 2.0f);
                    layoutParams2.topMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), DecorationView.this.getRoomDecoration().getInputRect()[1] / 2.0f);
                    layoutParams2.width = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), DecorationView.this.getRoomDecoration().getInputRect()[2] / 2.0f);
                    layoutParams2.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), DecorationView.this.getRoomDecoration().getInputRect()[3] / 2.0f);
                }
                DecorationView.this.d.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                DecorationView.this.d.setTextSize(1, DecorationView.this.getRoomDecoration().getTextSize() / 2);
                b bVar = DecorationView.a;
                String textColor = DecorationView.this.getRoomDecoration().getTextColor();
                kotlin.jvm.internal.l.b(textColor, "roomDecoration.textColor");
                bVar.a(textColor, (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"));
                String str = DecorationView.this.w;
                if (str == null) {
                    str = DecorationView.this.getRoomDecoration().getContent();
                }
                if (str == null) {
                    str = "";
                }
                DecorationView.this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
                if (!DecorationView.this.A) {
                    DecorationView.this.d.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
                }
                DecorationView.this.d.setVisibility(0);
                if (DecorationView.this.getRoomDecoration().isReserveDecoration()) {
                    ViewGroup.LayoutParams layoutParams3 = DecorationView.this.e.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    }
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    Reservation reservation = DecorationView.this.getRoomDecoration().getReservation();
                    if ((reservation != null ? reservation.buttonRect : null) != null && reservation.buttonRect.size() == 4) {
                        layoutParams4.leftMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(reservation.buttonRect.get(0), Number.class, "com.byted.broadcast.lite")).floatValue() / 2.0f);
                        layoutParams4.topMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(reservation.buttonRect.get(1), Number.class, "com.byted.broadcast.lite")).floatValue() / 2.0f);
                        layoutParams4.width = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(reservation.buttonRect.get(2), Number.class, "com.byted.broadcast.lite")).floatValue() / 2.0f);
                        layoutParams4.height = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(DecorationView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ((Number) ZeusTransformUtils.preCheckCast(reservation.buttonRect.get(3), Number.class, "com.byted.broadcast.lite")).floatValue() / 2.0f);
                        DecorationView.this.e.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                        if (reservation.isReserved) {
                            DecorationView.this.g();
                        } else {
                            DecorationView.this.h();
                        }
                        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(DecorationView.this.e, View.class, "com.byted.broadcast.lite"), 0);
                        DecorationView.this.e.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new ViewOnClickListenerC0090c(reservation), View.OnClickListener.class, "com.byted.broadcast.lite"));
                    }
                    DecorationView decorationView5 = DecorationView.this;
                    if (reservation == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    decorationView5.a(reservation.isReserved);
                } else {
                    UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(DecorationView.this.e, View.class, "com.byted.broadcast.lite"), 8);
                }
            } else {
                DecorationView.this.d.setVisibility(8);
                DecorationView.this.e.setVisibility(8);
            }
            DecorationView.this.setVisibility(0);
        }

        /* compiled from: DecorationView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (DecorationView.this.getRoomDecoration().isReserveDecoration()) {
                    if (DecorationView.this.x) {
                        au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_can_not_edit_text_reserve, "string", "ttlive_decoration_can_not_edit_text_reserve")));
                    }
                } else {
                    if (DecorationView.this.y == null || !DecorationView.this.x) {
                        return;
                    }
                    a aVar = DecorationView.this.y;
                    String str = DecorationView.this.w;
                    if (str == null) {
                        str = "";
                    }
                    aVar.a(str, DecorationView.this.getRoomDecoration());
                }
            }
        }

        /* compiled from: DecorationView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", v.a, "Landroid/view/View;", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class ViewOnClickListenerC0090c implements View.OnClickListener {
            final /* synthetic */ Reservation b;

            ViewOnClickListenerC0090c(Reservation reservation) {
                this.b = reservation;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DecorationView.this.a(this.b.appointmentId, this.b.isReserved);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("status", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        map.put("request_page", "live_detail");
        map.put("subscription_source", "ad");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_subscription_show", map, new Object[]{Room.class, new s()});
    }

    private final void c() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("request_page", "live_detail");
        map.put("subscription_source", "ad");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_subscription_click", map, new Object[]{Room.class, new s()});
    }

    private final void d() {
        setDecorationLayout(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDecorationLayout(boolean r12) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.DecorationView.setDecorationLayout(boolean):void");
    }

    public final int getType() {
        return getRoomDecoration().getType();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        kotlin.jvm.internal.l.d(ev, "ev");
        return this.x;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.l.d(event, "event");
        if (this.A) {
            return super.onTouchEvent(event);
        }
        if (!this.x) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            this.r = event.getRawX();
            float rawY = event.getRawY();
            this.s = rawY;
            this.t = this.r;
            this.u = rawY;
        } else if (action == 1) {
            if (b((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), this.h)) {
                f();
            } else if (this.d.getVisibility() == 0 && !this.v) {
                a(event);
            } else if (this.v) {
                getRoomDecoration().setX((int) (getX() + this.n));
                getRoomDecoration().setY((int) (getY() + this.o));
                a aVar = this.y;
                if (aVar != null) {
                    aVar.e();
                }
                this.v = false;
            }
            e();
            b(false);
        } else if (action == 2) {
            float abs = Math.abs(event.getRawX() - this.t);
            float abs2 = Math.abs(event.getRawY() - this.u);
            int i2 = this.z;
            if (abs < i2 && abs2 < i2) {
                return true;
            }
            this.v = true;
            float rawX = event.getRawX() - this.r;
            float rawY2 = event.getRawY() - this.s;
            if (getX() + rawX >= this.k[2] && getX() + this.l + rawX <= this.k[3]) {
                this.r = event.getRawX();
                setX(getX() + rawX);
            }
            if (getY() + rawY2 >= this.k[0] && getY() + this.m + rawY2 <= this.k[1]) {
                this.s = event.getRawY();
                setY(getY() + rawY2);
            }
            a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"), this.h);
            b(true);
            a(1.0f);
        } else if (action == 3) {
            e();
            b(false);
        }
        return true;
    }

    private final void a(MotionEvent motionEvent) {
        if (b(motionEvent)) {
            this.e.performClick();
        } else {
            this.d.performClick();
        }
    }

    private final boolean b(MotionEvent motionEvent) {
        return motionEvent.getX() >= this.e.getX() - 10.0f && motionEvent.getY() >= this.e.getY() - 10.0f && motionEvent.getX() <= (this.e.getX() + ((float) this.e.getWidth())) + 10.0f && motionEvent.getY() <= (this.e.getY() + ((float) this.e.getHeight())) + 10.0f;
    }

    private final void a(float f2) {
        View view = this.g;
        if (view == null) {
            return;
        }
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        view.setAlpha(f2);
        View view2 = this.g;
        if (view2 == null) {
            kotlin.jvm.internal.l.a();
        }
        if (view2.getVisibility() == 0) {
            return;
        }
        View view3 = this.g;
        if (view3 == null) {
            kotlin.jvm.internal.l.a();
        }
        view3.setVisibility(0);
    }

    private final void e() {
        View view = this.g;
        if (view == null) {
            return;
        }
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        view.setVisibility(4);
        View view2 = this.g;
        if (view2 == null) {
            kotlin.jvm.internal.l.a();
        }
        view2.setAlpha(1.0f);
    }

    public final void setText(String text) {
        this.w = text;
        this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(text, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final void a() {
        String content = getRoomDecoration().getContent();
        this.w = content;
        this.d.setText((CharSequence) ZeusTransformUtils.preCheckCast(content, CharSequence.class, "com.byted.broadcast.lite"));
    }

    public final JSONObject getDecorationInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", String.valueOf(getRoomDecoration().getId()));
            jSONObject.put("content", this.w);
            jSONObject.put("x", getRoomDecoration().getX());
            jSONObject.put("y", getRoomDecoration().getY());
            jSONObject.put("w", this.p);
            jSONObject.put("h", this.q);
            jSONObject.put("type", getRoomDecoration().getType());
            if (getRoomDecoration().isReserveDecoration()) {
                jSONObject.put("reservation", new JSONObject(GsonHelper.get().toJson(getRoomDecoration().getReservation())));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private final void a(View view, View view2) {
        boolean b2 = b(view, view2);
        if (b2 && !this.B) {
            this.B = true;
            Button button = this.f;
            if (button == null) {
                kotlin.jvm.internal.l.a();
            }
            button.animate().scaleX(1.2f).scaleY(1.2f).setDuration(200L).start();
            return;
        }
        if (!this.B || b2) {
            return;
        }
        this.B = false;
        Button button2 = this.f;
        if (button2 == null) {
            kotlin.jvm.internal.l.a();
        }
        button2.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
    }

    private final void a(View view, Rect rect, int[] iArr) {
        rect.left = iArr[0];
        rect.top = iArr[1];
        int i2 = rect.left;
        if (view == null) {
            kotlin.jvm.internal.l.a();
        }
        rect.right = i2 + view.getMeasuredWidth();
        rect.bottom = rect.top + view.getMeasuredHeight();
    }

    private final boolean b(View view, View view2) {
        if (view2 == null) {
            return false;
        }
        view.getLocationOnScreen(this.D);
        view2.getLocationOnScreen(this.C);
        a(view, this.E, this.D);
        a(view2, this.F, this.C);
        return this.E.intersect(this.F);
    }

    private final void f() {
        a aVar = this.y;
        if (aVar != null) {
            aVar.a(getRoomDecoration());
            this.y.e();
        }
    }

    private final void b(boolean z) {
        if (this.y == null || !an.e()) {
            return;
        }
        this.y.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j2, boolean z) {
        if (this.x) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((y) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setSource("reserve").build()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(j2, z), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite"));
            return;
        }
        if (!z) {
            ((AppointmentApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(AppointmentApi.class), AppointmentApi.class, "com.byted.broadcast.lite")).makeAppointment(j2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite"));
        } else {
            ((AppointmentApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(AppointmentApi.class), AppointmentApi.class, "com.byted.broadcast.lite")).cancelAppointment(j2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(i.a, Consumer.class, "com.byted.broadcast.lite"));
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Reservation reservation = getRoomDecoration().getReservation();
        if (reservation != null) {
            reservation.isReserved = true;
            this.e.setBackgroundColor(0);
            b bVar = a;
            String str = reservation.buttonColor;
            kotlin.jvm.internal.l.b(str, "reservation.buttonColor");
            bVar.a(str, (Function1) ZeusTransformUtils.preCheckCast(new k(), Function1.class, "com.byted.broadcast.lite"));
            this.e.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_has_reserved, "string", "ttlive_has_reserved")), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        Reservation reservation = getRoomDecoration().getReservation();
        if (reservation != null) {
            reservation.isReserved = false;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(ay.a(2));
            b bVar = a;
            String str = reservation.buttonColor;
            kotlin.jvm.internal.l.b(str, "reservation.buttonColor");
            bVar.a(str, (Function1) ZeusTransformUtils.preCheckCast(new j(gradientDrawable), Function1.class, "com.byted.broadcast.lite"));
            this.e.setTextColor(-1);
            this.e.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(gradientDrawable, Drawable.class, "com.byted.broadcast.lite"));
            this.e.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_reserve, "string", "ttlive_reserve")), CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: DecorationView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\b0\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/DecorationView$Companion;", "", "()V", "BUTTON_PADDING", "", "TAG", "", "setColor", "", "color", "success", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final void a(String str, Function1<? super Integer, ab> function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "color");
            kotlin.jvm.internal.l.d(function12, "success");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
            try {
                o.a aVar = o.a;
                num = Integer.valueOf(Color.parseColor(str));
                o.f(ab.a);
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.f(p.a(th));
            }
            if (num != null) {
                if (num == null) {
                    kotlin.jvm.internal.l.a();
                }
                function12.invoke(num);
            } else {
                com.bytedance.android.live.core.b.a.e("DecorationView", "parse color failed, from str: " + function12);
            }
        }
    }
}
