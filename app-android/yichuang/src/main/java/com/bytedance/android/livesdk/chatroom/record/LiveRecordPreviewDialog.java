package com.bytedance.android.livesdk.chatroom.record;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.utils.q;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.ui.ac;
import com.bytedance.android.livesdk.chatroom.widget.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdk.utils.br;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.t;

/* compiled from: LiveRecordPreviewDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ã\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\n\u0018\u0000 h2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001hB\u0005¢\u0006\u0002\u0010\bJ\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u001eH\u0002J\u0016\u00107\u001a\u0002052\f\u00108\u001a\b\u0012\u0004\u0012\u00020509H\u0002J\n\u0010:\u001a\u0004\u0018\u00010\u0015H\u0002J\u0012\u0010;\u001a\u0002052\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\b\u0010>\u001a\u000205H\u0002J\b\u0010?\u001a\u00020\rH\u0016J\b\u0010@\u001a\u00020\rH\u0002J\u0012\u0010A\u001a\u0002052\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\u0012\u0010D\u001a\u0002052\b\u0010E\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010F\u001a\u0002052\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J&\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010L2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\b\u0010M\u001a\u000205H\u0016J\u0012\u0010N\u001a\u0002052\b\u0010O\u001a\u0004\u0018\u00010PH\u0016J\"\u0010Q\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010\"2\u0006\u0010R\u001a\u00020\u001e2\u0006\u0010S\u001a\u00020\u001eH\u0016J\b\u0010T\u001a\u000205H\u0016J\u0012\u0010U\u001a\u0002052\b\u0010E\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010V\u001a\u000205H\u0002J\b\u0010W\u001a\u000205H\u0016J\b\u0010X\u001a\u000205H\u0002J\b\u0010Y\u001a\u000205H\u0002J\u001a\u0010Z\u001a\u0002052\u0006\u0010[\u001a\u00020H2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J\b\u0010\\\u001a\u000205H\u0002J\b\u0010]\u001a\u000205H\u0002J\u0010\u0010^\u001a\u0002052\u0006\u0010_\u001a\u00020\u001eH\u0002J*\u0010`\u001a\u0002052\b\u0010a\u001a\u0004\u0018\u00010b2\u0006\u0010c\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010d\u001a\u0002052\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u0012\u0010e\u001a\u0002052\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u0010\u0010f\u001a\u0002052\u0006\u0010g\u001a\u00020\rH\u0002R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001b\u001a\u0004\b'\u0010(R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Lcom/bytedance/android/livesdk/chatroom/record/IRecordDialog;", "Landroid/view/SurfaceHolder$Callback;", "Lcom/ss/ttm/player/MediaPlayer$OnCompletionListener;", "Lcom/ss/ttm/player/MediaPlayer$OnPreparedListener;", "Lcom/ss/ttm/player/MediaPlayer$OnErrorListener;", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler$IHandler;", "()V", "changeProgressRunnable", "com/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog$changeProgressRunnable$1", "Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog$changeProgressRunnable$1;", "clearScreen", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "endTime", "", "filePath", "", "firstFrameBitmap", "Landroid/graphics/Bitmap;", "handler", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "getHandler", "()Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "handler$delegate", "Lkotlin/Lazy;", "hasSaved", "height", "", "isAnchor", "isSaving", "mediaPlayer", "Lcom/ss/ttm/player/MediaPlayer;", "orientationPortrait", "playerPrepared", "progressDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveRecordSaveDialog;", "getProgressDialog", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveRecordSaveDialog;", "progressDialog$delegate", "recordResultDeliver", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRecordShareDialog$ILiveRecordListener;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "showFirstFrame", "startTime", "totalDuration", "userInfoRectF", "Landroid/graphics/RectF;", "width", "changeProgress", "", "current", "checkImportVideo", "after", "Lkotlin/Function0;", "getFirstFrame", "handleMsg", "msg", "Landroid/os/Message;", "initView", "isDialogShowing", "isScreenPortrait", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCompletion", "mp", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onError", "what", "extra", "onPause", "onPrepared", "onPublishVideo", "onResume", "onSaveDraft", "onSaveVideo", "onViewCreated", "view", "pauseVideo", "playVideo", "publishVideo", "type", "surfaceChanged", "holder", "Landroid/view/SurfaceHolder;", "format", "surfaceCreated", "surfaceDestroyed", "updateProgressView", "show", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.record.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRecordPreviewDialog extends LiveDialogFragment implements SurfaceHolder.Callback, IRecordDialog, WeakHandler.IHandler, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {
    public static final a a = new a(null);
    private i.a c;
    private Room g;
    private com.bytedance.ies.sdk.widgets.a i;
    private MediaPlayer j;
    private int k;
    private boolean m;
    private boolean n;
    private boolean o;
    private Bitmap p;
    private int r;
    private int s;
    private long t;
    private long u;
    private boolean v;
    private HashMap x;
    private final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new n(), Function0.class, "com.byted.broadcast.lite"));
    private String d = "";
    private RectF e = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    private boolean f = true;
    private boolean h = true;
    private final kotlin.g l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
    private boolean q = true;
    private final b w = new b();

    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k implements g.c {
        public static final k a = new k();

        k() {
        }

        public /* synthetic */ boolean a(int i) {
            return g.c.-CC.$default$a(this, i);
        }

        public final boolean disableDragDown() {
            return true;
        }
    }

    @JvmStatic
    public static final LiveRecordPreviewDialog a(String str, RectF rectF, i.a aVar, boolean z, Room room, boolean z2, com.bytedance.ies.sdk.widgets.a aVar2, int i2, int i3, long j2, long j3, boolean z3) {
        return a.a(str, rectF, (i.a) ZeusTransformUtils.wrapperContextForParams(aVar, i.a.class, "com.byted.broadcast.lite"), z, room, z2, aVar2, i2, i3, j2, j3, z3);
    }

    private final ac b() {
        return (ac) ZeusTransformUtils.preCheckCast(this.b.a(), ac.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeakHandler c() {
        return (WeakHandler) ZeusTransformUtils.preCheckCast(this.l.a(), WeakHandler.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.x;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i2) {
        if (this.x == null) {
            this.x = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.x.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.x.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends kotlin.jvm.internal.m implements Function0<ab> {
        l() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveRecordPreviewDialog.this.b(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m extends kotlin.jvm.internal.m implements Function0<ab> {
        m() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LiveRecordPreviewDialog.this.a(true);
            LiveRecordPreviewDialog.this.b(2);
        }
    }

    public static final /* synthetic */ void a(LiveRecordPreviewDialog liveRecordPreviewDialog, i.a aVar) {
        liveRecordPreviewDialog.c = (i.a) ZeusTransformUtils.wrapperContextForParams(aVar, i.a.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveRecordSaveDialog;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<ac> {
        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ac invoke() {
            ac acVar = new ac((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveRecordPreviewDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
            acVar.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_saving, "string", "ttlive_live_record_saving")));
            acVar.setCancelable(false);
            return acVar;
        }
    }

    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/depend/handler/WeakHandler;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<WeakHandler> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WeakHandler invoke() {
            return new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(LiveRecordPreviewDialog.this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog$changeProgressRunnable$1", "Ljava/lang/Runnable;", "run", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaPlayer mediaPlayer = LiveRecordPreviewDialog.this.j;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                return;
            }
            MediaPlayer mediaPlayer2 = LiveRecordPreviewDialog.this.j;
            LiveRecordPreviewDialog.this.a(mediaPlayer2 != null ? mediaPlayer2.getCurrentPosition() : 0);
            LiveRecordPreviewDialog.this.c().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, "com.byted.broadcast.lite"), 1000L);
        }
    }

    public void handleMsg(Message msg) {
        Integer valueOf = msg != null ? Integer.valueOf(msg.what) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            this.m = false;
            a(false);
            if (ZeusTransformUtils.instanceOf(msg.obj, File.class)) {
                Object obj = msg.obj;
                File file = (File) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj, File.class) ? obj : null, File.class, "com.byted.broadcast.lite");
                if (file != null) {
                    String absolutePath = file.getAbsolutePath();
                    kotlin.jvm.internal.l.b(absolutePath, "file.absolutePath");
                    this.d = absolutePath;
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context != null) {
                        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
                    }
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_save_success, "string", "ttlive_live_record_save_success"));
                    this.n = true;
                    com.bytedance.android.livesdk.al.h.k().j().deleteLastVideo();
                    i.a aVar = this.c;
                    if (aVar != null) {
                        aVar.a(this.d);
                        return;
                    }
                    return;
                }
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_save_failed, "string", "ttlive_live_record_save_failed"));
            i.a aVar2 = this.c;
            if (aVar2 != null) {
                aVar2.a(msg.obj);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_record_preview_dialog, "style", "ttlive_live_record_preview_dialog"));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null) {
            ak.a(dialog, 1);
            dialog.setCanceledOnTouchOutside(true);
        }
        super.onActivityCreated(savedInstanceState);
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
        if (k()) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            return;
        }
        if (com.bytedance.android.livesdk.utils.b.a.a(k())) {
            window.setLayout(ay.b(480.0f), -1);
        } else {
            window.setLayout(ay.b(375.0f), -1);
        }
        window.setGravity(8388613);
        setBottomSheetSlideProcessor((g.c) ZeusTransformUtils.preCheckCast(k.a, g.c.class, "com.byted.broadcast.lite"));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int mapRes;
        kotlin.jvm.internal.l.d(inflater, "inflater");
        if (this.f) {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_live_record_preview, "layout", "ttlive_dialog_live_record_preview");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_live_record_preview_land, "layout", "ttlive_dialog_live_record_preview_land");
        }
        View inflate = ZeusTransformUtils.inflate(inflater, mapRes, container, false, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.utils.b.a.a(k()) && inflate != null) {
            inflate.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_base_panel_gradient_new, "drawable", "ttlive_bg_base_panel_gradient_new")));
        }
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.al.h.k().j().deleteLastVideo();
        super.onDismiss(dialogInterface);
    }

    @Override // com.bytedance.android.livesdk.chatroom.record.IRecordDialog
    public boolean a() {
        return isShowing() || isAdded();
    }

    private final void d() {
        if (com.bytedance.android.livesdk.utils.b.a.a(k())) {
            View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.finish_record_panel_view, "id", "finish_record_panel_view"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById, "finish_record_panel_view");
            _$_findCachedViewById.setVisibility(0);
            View _$_findCachedViewById2 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.finish_record_panel_view, "id", "finish_record_panel_view"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById2, "finish_record_panel_view");
            _$_findCachedViewById2.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_base_panel_gradient_new, "drawable", "ttlive_bg_base_panel_gradient_new")));
            _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.finish_record_panel_view, "id", "finish_record_panel_view")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        if (this.h) {
            ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.publish_video, "id", "publish_video")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout, "publish_video");
            constraintLayout.setVisibility(8);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.save_local, "id", "save_local")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout2, "save_local");
            constraintLayout2.setVisibility(0);
            ConstraintLayout constraintLayout3 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.save_draft, "id", "save_draft")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout3, "save_draft");
            constraintLayout3.setVisibility(0);
        } else {
            ConstraintLayout constraintLayout4 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.publish_video, "id", "publish_video")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout4, "publish_video");
            constraintLayout4.setVisibility(0);
            ConstraintLayout constraintLayout5 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.save_local, "id", "save_local")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout5, "save_local");
            constraintLayout5.setVisibility(8);
            ConstraintLayout constraintLayout6 = (ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.save_draft, "id", "save_draft")), ConstraintLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(constraintLayout6, "save_draft");
            constraintLayout6.setVisibility(0);
        }
        int a2 = an.a((this.f ? 108 : 249) * (this.s / this.r));
        View _$_findCachedViewById3 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.video_background, "id", "video_background"));
        kotlin.jvm.internal.l.b(_$_findCachedViewById3, "video_background");
        _$_findCachedViewById3.getLayoutParams().height = a2;
        ((SurfaceView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.video, "id", FileUtils.VIDEO)), SurfaceView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.publish_video, "id", "publish_video")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.save_draft, "id", "save_draft")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((ConstraintLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.save_local, "id", "save_local")), ConstraintLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveRecordPreviewDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (LiveRecordPreviewDialog.this.j == null || !LiveRecordPreviewDialog.this.isVisible()) {
                return;
            }
            MediaPlayer mediaPlayer = LiveRecordPreviewDialog.this.j;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                LiveRecordPreviewDialog.this.h();
            } else {
                LiveRecordPreviewDialog.this.i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.core.b.a.b("LiveRecordPreviewDialog", "publish video file:" + LiveRecordPreviewDialog.this.d);
            LiveRecordPreviewDialog.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.core.b.a.b("LiveRecordPreviewDialog", "save draft file:" + LiveRecordPreviewDialog.this.d);
            LiveRecordPreviewDialog.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.core.b.a.b("LiveRecordPreviewDialog", "save local file:" + LiveRecordPreviewDialog.this.d);
            LiveRecordPreviewDialog.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveRecordPreviewDialog.this.dismiss();
        }
    }

    public void onResume() {
        super.onResume();
        SurfaceView surfaceView = (SurfaceView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.video, "id", FileUtils.VIDEO)), SurfaceView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(surfaceView, FileUtils.VIDEO);
        surfaceView.getHolder().addCallback((SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast(this, SurfaceHolder.Callback.class, "com.byted.broadcast.lite"));
    }

    public void onPause() {
        super.onPause();
        i();
        View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.first_frame, "id", "first_frame"));
        kotlin.jvm.internal.l.b(_$_findCachedViewById, "first_frame");
        _$_findCachedViewById.setVisibility(0);
    }

    public void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.j;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        if (isVisible()) {
            String d2 = br.d(i2 / 1000);
            String d3 = br.d(this.k / 1000);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.video_time, "id", "video_time")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "video_time");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(d2 + '/' + d3, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        if (this.m) {
            return;
        }
        if (this.n) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_save_success, "string", "ttlive_live_record_save_success"));
            return;
        }
        this.m = true;
        a(true);
        new com.bytedance.android.livesdk.chatroom.record.k((Handler) ZeusTransformUtils.preCheckCast(c(), Handler.class, "com.byted.broadcast.lite"), 0).execute1(new String[]{this.d});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (!((IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).videoIsPublishable()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_record_not_publishable_toast, "string", "ttlive_record_not_publishable_toast"));
        } else {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_record_publish", kotlin.collections.ak.a(t.a("room_orientation", k() ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE)), new Object[]{Room.class, new s()});
            a((Function0<ab>) ZeusTransformUtils.preCheckCast(new l(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        boolean z = this.h;
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        hashMap.put("is_anchor", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (k()) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        hashMap.put("room_orientation", str);
        a2.a("livesdk_draft_save", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, new s()});
        a((Function0<ab>) ZeusTransformUtils.preCheckCast(new m(), Function0.class, "com.byted.broadcast.lite"));
    }

    private final void a(Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            IHostBusiness iHostBusiness = (IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.base.model.g.c cVar = new com.bytedance.android.live.base.model.g.c();
            cVar.a(this.d);
            cVar.b(360000);
            iHostBusiness.checkImportVideo(context, cVar, (com.bytedance.android.live.base.model.g.a) ZeusTransformUtils.preCheckCast(new c(this, function02), com.bytedance.android.live.base.model.g.a.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog$checkImportVideo$2", "Lcom/bytedance/android/live/base/model/video/ICheckVideoImportListener;", "onCheckError", "", "errorCode", "", "errorMsg", "", "onCheckSuccess", "allCheck", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements com.bytedance.android.live.base.model.g.a {
        final /* synthetic */ LiveRecordPreviewDialog a;
        final /* synthetic */ Function0 b;

        c(LiveRecordPreviewDialog liveRecordPreviewDialog, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = liveRecordPreviewDialog;
            this.b = function02;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i2) {
        com.bytedance.android.livesdk.al.h.k().j().removeVideo(this.d);
        if (i2 == 1) {
            com.bytedance.android.livesdk.ak.a.a().a(new y(32));
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.base.model.g.c cVar = new com.bytedance.android.live.base.model.g.c();
        cVar.a(this.d);
        Room room = this.g;
        cVar.a(room != null ? room.getOwner() : null);
        cVar.a(i2);
        cVar.a(this.e);
        cVar.a(this.g);
        cVar.a(this.h);
        cVar.a(this.t);
        cVar.b(this.u);
        cVar.b(360000);
        iHostBusiness.publishVideo(context, cVar, (com.bytedance.android.live.base.model.g.b) ZeusTransformUtils.preCheckCast(new o(), com.bytedance.android.live.base.model.g.b.class, "com.byted.broadcast.lite"));
        dismiss();
    }

    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog$publishVideo$2", "Lcom/bytedance/android/live/base/model/video/IDraftSaveListener;", "onDraftSaveFailed", "", "onDraftSaveSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o implements com.bytedance.android.live.base.model.g.b {
        o() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (!z) {
            if (b().isShowing()) {
                b().dismiss();
            }
        } else {
            if (b().isShowing()) {
                return;
            }
            b().show();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        SurfaceHolder surfaceHolder = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(holder, SurfaceHolder.class, "com.byted.broadcast.lite");
        if (surfaceHolder != null) {
            MediaPlayer mediaPlayer = this.j;
            if (mediaPlayer == null) {
                this.j = com.bytedance.android.livesdk.chatroom.record.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            } else if (mediaPlayer != null) {
                mediaPlayer.reset();
            }
            MediaPlayer mediaPlayer2 = this.j;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setSurface(surfaceHolder.getSurface());
            }
            try {
                MediaPlayer mediaPlayer3 = this.j;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.setIntOption(36, 1);
                }
                MediaPlayer mediaPlayer4 = this.j;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.setOnCompletionListener((MediaPlayer.OnCompletionListener) ZeusTransformUtils.preCheckCast(this, MediaPlayer.OnCompletionListener.class, "com.byted.broadcast.lite"));
                }
                MediaPlayer mediaPlayer5 = this.j;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.setOnPreparedListener((MediaPlayer.OnPreparedListener) ZeusTransformUtils.preCheckCast(this, MediaPlayer.OnPreparedListener.class, "com.byted.broadcast.lite"));
                }
                MediaPlayer mediaPlayer6 = this.j;
                if (mediaPlayer6 != null) {
                    mediaPlayer6.setOnErrorListener((MediaPlayer.OnErrorListener) ZeusTransformUtils.preCheckCast(this, MediaPlayer.OnErrorListener.class, "com.byted.broadcast.lite"));
                }
                MediaPlayer mediaPlayer7 = this.j;
                if (mediaPlayer7 != null) {
                    mediaPlayer7.setDataSource(this.d);
                }
                MediaPlayer mediaPlayer8 = this.j;
                if (mediaPlayer8 != null) {
                    mediaPlayer8.prepareAsync();
                }
            } catch (IOException e2) {
                this.j = (MediaPlayer) ZeusTransformUtils.preCheckCast((Object) null, MediaPlayer.class, "com.byted.broadcast.lite");
                Logger.e("LiveRecordPreviewDialog", e2.toString());
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_video_play_failed, "string", "ttlive_live_record_video_play_failed"));
                com.bytedance.android.live.core.b.a.b("LiveRecordPreviewDialog", "surfaceChanged-exception", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public void onCompletion(MediaPlayer mp) {
        MediaPlayer mediaPlayer = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mp, MediaPlayer.class, "com.byted.broadcast.lite");
        if (mediaPlayer == null || !isVisible()) {
            return;
        }
        mediaPlayer.start();
        this.k = mediaPlayer.getDuration();
        c().post((Runnable) ZeusTransformUtils.preCheckCast(this.w, Runnable.class, "com.byted.broadcast.lite"));
    }

    public void onPrepared(MediaPlayer mp) {
        if (((MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mp, MediaPlayer.class, "com.byted.broadcast.lite")) == null || !isVisible()) {
            return;
        }
        j();
        if (this.p != null && this.q) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), this.p);
            View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.first_frame, "id", "first_frame"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById, "first_frame");
            _$_findCachedViewById.setBackground((Drawable) ZeusTransformUtils.preCheckCast(bitmapDrawable, Drawable.class, "com.byted.broadcast.lite"));
            View _$_findCachedViewById2 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.first_frame, "id", "first_frame"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById2, "first_frame");
            _$_findCachedViewById2.setVisibility(0);
        }
        this.q = false;
        this.o = true;
    }

    public boolean onError(MediaPlayer mp, int what, int extra) {
        MediaPlayer mediaPlayer = (MediaPlayer) ZeusTransformUtils.wrapperContextForParams(mp, MediaPlayer.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.b.a.e("LiveRecordPreviewDialog", "MediaPlayer onError, what = " + what + " extra = " + extra + " ,fileExist=" + q.a(this.d));
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.j = (MediaPlayer) ZeusTransformUtils.preCheckCast((Object) null, MediaPlayer.class, "com.byted.broadcast.lite");
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_record_video_play_failed, "string", "ttlive_live_record_video_play_failed"));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        if (this.j != null && this.o && isVisible()) {
            View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.first_frame, "id", "first_frame"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById, "first_frame");
            _$_findCachedViewById.setVisibility(8);
            View _$_findCachedViewById2 = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.video_player_btn, "id", "video_player_btn"));
            kotlin.jvm.internal.l.b(_$_findCachedViewById2, "video_player_btn");
            _$_findCachedViewById2.setVisibility(8);
            MediaPlayer mediaPlayer = this.j;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            MediaPlayer mediaPlayer2 = this.j;
            this.k = mediaPlayer2 != null ? mediaPlayer2.getDuration() : 0;
            c().post((Runnable) ZeusTransformUtils.preCheckCast(this.w, Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        View _$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.video_player_btn, "id", "video_player_btn"));
        kotlin.jvm.internal.l.b(_$_findCachedViewById, "video_player_btn");
        _$_findCachedViewById.setVisibility(0);
        MediaPlayer mediaPlayer = this.j;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    private final Bitmap j() {
        Bitmap bitmap = this.p;
        if (bitmap != null) {
            return bitmap;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.d);
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 3);
        this.p = frameAtTime;
        return frameAtTime;
    }

    private final boolean k() {
        Resources resources;
        Configuration configuration;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        return (context == null || (resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 1) ? false : true;
    }

    /* compiled from: LiveRecordPreviewDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jj\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0011H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog$Companion;", "", "()V", "MSG_WHAT_SAVE", "", "PREVIEW_VIDEO_BACKGROUND_WIDTH", "PREVIEW_VIDEO_BACKGROUND_WIDTH_LAND", "TAG", "", "newInstance", "Lcom/bytedance/android/livesdk/chatroom/record/LiveRecordPreviewDialog;", "filePath", "rectF", "Landroid/graphics/RectF;", "recordResultDeliver", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRecordShareDialog$ILiveRecordListener;", "isAnchor", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "orientationPortrait", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "width", "height", "startTime", "", "endTime", "clearScreen", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.record.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final LiveRecordPreviewDialog a(String str, RectF rectF, i.a aVar, boolean z, Room room, boolean z2, com.bytedance.ies.sdk.widgets.a aVar2, int i, int i2, long j, long j2, boolean z3) {
            i.a aVar3 = (i.a) ZeusTransformUtils.wrapperContextForParams(aVar, i.a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "filePath");
            kotlin.jvm.internal.l.d(rectF, "rectF");
            kotlin.jvm.internal.l.d(room, "room");
            kotlin.jvm.internal.l.d(aVar2, "dataCenter");
            LiveRecordPreviewDialog liveRecordPreviewDialog = new LiveRecordPreviewDialog();
            liveRecordPreviewDialog.d = str;
            liveRecordPreviewDialog.h = z;
            liveRecordPreviewDialog.g = room;
            liveRecordPreviewDialog.i = aVar2;
            LiveRecordPreviewDialog.a(liveRecordPreviewDialog, aVar3);
            liveRecordPreviewDialog.e = rectF;
            liveRecordPreviewDialog.f = z2;
            liveRecordPreviewDialog.q = true;
            liveRecordPreviewDialog.r = i;
            liveRecordPreviewDialog.s = i2;
            liveRecordPreviewDialog.t = j;
            liveRecordPreviewDialog.u = j2;
            liveRecordPreviewDialog.v = z3;
            return liveRecordPreviewDialog;
        }
    }
}
