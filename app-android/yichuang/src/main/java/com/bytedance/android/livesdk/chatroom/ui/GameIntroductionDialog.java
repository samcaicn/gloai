package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveInteractGameConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.wminigame.IWMiniGameService;
import com.bytedance.android.livesdk.wminigame.WMiniGameProvider;
import com.bytedance.android.livesdk.wminigame.WMiniGameUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: GameIntroductionDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00019B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\b\u0010 \u001a\u00020!H\u0016J\u0012\u0010\"\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\u001dH\u0016J \u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020!H\u0016J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0010H\u0016J\"\u0010+\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020!H\u0016J\u0012\u0010/\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010,H\u0016J\"\u00100\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020!H\u0016J\u0012\u00101\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010,H\u0016J\u0010\u00102\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u000bH\u0002J\u0010\u00105\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u00106\u001a\u00020\u001d2\b\u00107\u001a\u0004\u0018\u00010\u0012J\b\u00108\u001a\u00020\u001dH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/GameIntroductionDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "gameItem", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "inviteMode", "", "isGoBtnClicked", "mediaPlayer", "Landroid/media/MediaPlayer;", "onGoBtnClickListener", "Landroid/view/View$OnClickListener;", "showTime", "", "surface", "Landroid/view/Surface;", "tag", "", "videoUrl", "wMiniGameService", "Lcom/bytedance/android/livesdk/wminigame/IWMiniGameService;", "adjustMediaContainerSizeForLandscapeGame", "", "dataReportIntroGoBtnClick", "dataReportIntroShow", "getLayoutId", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "onError", "mp", "what", "extra", "onPrepared", "onSurfaceTextureAvailable", "Landroid/graphics/SurfaceTexture;", "width", "height", "onSurfaceTextureDestroyed", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "setDataCenter", "setGame", "game", "setInviteMode", "setOnGoClickListener", "listener", "show", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GameIntroductionDialog extends com.bytedance.android.livesdk.widget.CommonBottomDialog implements MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, TextureView.SurfaceTextureListener {
    public static final a a = new a(null);
    private final String b;
    private Surface c;
    private com.bytedance.android.live.broadcast.api.model.InteractItem d;
    private MediaPlayer e;
    private View.OnClickListener f;
    private String g;
    private com.bytedance.ies.sdk.widgets.a h;
    private long i;
    private boolean j;
    private boolean k;
    private IWMiniGameService l;

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GameIntroductionDialog(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            java.lang.String r3 = "GameIntroductionDialog"
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.GameIntroductionDialog.<init>(android.content.Context):void");
    }

    public static final /* synthetic */ com.bytedance.android.live.broadcast.api.model.InteractItem b(GameIntroductionDialog gameIntroductionDialog) {
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar = gameIntroductionDialog.d;
        if (kVar == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        return kVar;
    }

    /* compiled from: GameIntroductionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/GameIntroductionDialog$Companion;", "", "()V", "showDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/GameIntroductionDialog;", "context", "Landroid/content/Context;", "game", "Lcom/bytedance/android/live/broadcast/api/model/InteractItem;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "clickListener", "Landroid/view/View$OnClickListener;", "inviteMode", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ GameIntroductionDialog a(a aVar, Context context, com.bytedance.android.live.broadcast.api.model.InteractItem kVar, com.bytedance.ies.sdk.widgets.a aVar2, View.OnClickListener onClickListener, boolean z, int i, Object obj) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            if ((i & 8) != 0) {
                onClickListener2 = (View.OnClickListener) ZeusTransformUtils.preCheckCast((Object) null, View.OnClickListener.class, "com.byted.broadcast.lite");
            }
            return aVar.a(context2, kVar, aVar2, onClickListener2, (i & 16) != 0 ? false : z);
        }

        public final GameIntroductionDialog a(Context context, com.bytedance.android.live.broadcast.api.model.InteractItem kVar, com.bytedance.ies.sdk.widgets.a aVar, View.OnClickListener onClickListener, boolean z) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            kotlin.jvm.internal.l.d(kVar, "game");
            kotlin.jvm.internal.l.d(aVar, "dataCenter");
            GameIntroductionDialog gameIntroductionDialog = new GameIntroductionDialog(context2);
            gameIntroductionDialog.a(kVar);
            gameIntroductionDialog.a(aVar);
            gameIntroductionDialog.a(onClickListener2);
            gameIntroductionDialog.a(z);
            gameIntroductionDialog.show();
            return gameIntroductionDialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.live.broadcast.api.model.InteractItem kVar) {
        this.d = kVar;
    }

    public final void a(View.OnClickListener onClickListener) {
        this.f = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.h = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        this.j = z;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_game_introduction, "layout", "ttlive_dialog_game_introduction");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        com.facebook.drawee.e.a aVar;
        String str;
        int i;
        String str2;
        super.onCreate(savedInstanceState);
        this.l = WMiniGameProvider.a.a();
        setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new c(), DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_loading_view, "id", "douyin_loading_view")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.setVisibility(8);
        }
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.loading_error, "id", "loading_error"));
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar = this.d;
        if (kVar == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        com.bytedance.android.live.broadcast.api.model.InteractGameExtra a2 = kVar.a();
        if (a2 != null && a2.e() == com.bytedance.android.live.broadcast.api.model.e.b.a()) {
            a();
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.game_name, "id", "game_name")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            com.bytedance.android.live.broadcast.api.model.InteractItem kVar2 = this.d;
            if (kVar2 == null) {
                kotlin.jvm.internal.l.c("gameItem");
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(kVar2.c(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.game_introduction, "id", "game_introduction")), TextView.class, "com.byted.broadcast.lite");
        if (textView2 != null) {
            com.bytedance.android.live.broadcast.api.model.InteractItem kVar3 = this.d;
            if (kVar3 == null) {
                kotlin.jvm.internal.l.c("gameItem");
            }
            com.bytedance.android.live.broadcast.api.model.InteractGameExtra a3 = kVar3.a();
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(a3 != null ? a3.g() : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_back, "id", "ttlive_back"));
        if (findViewById2 != null) {
            findViewById2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.go, "id", "go")), TextView.class, "com.byted.broadcast.lite");
        if (textView3 != null) {
            if (this.j) {
                i = R.string.ttlive_game_intro_dialog_invite_anchor_game;
                str2 = "ttlive_game_intro_dialog_invite_anchor_game";
            } else {
                i = R.string.ttlive_game_intro_dialog_start_game;
                str2 = "ttlive_game_intro_dialog_start_game";
            }
            textView3.setText(ZeusTransformUtils.mapRes(i, "string", str2));
            textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.endPkTips, "id", "endPkTips"));
        if (findViewById3 != null) {
            findViewById3.setVisibility(this.j ? 0 : 8);
        }
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar4 = this.d;
        if (kVar4 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        com.bytedance.android.live.broadcast.api.model.InteractGameExtra a4 = kVar4.a();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(a4 != null ? a4.c() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_image, "id", "intro_image")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
            }
            TextureView textureView = (TextureView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_video, "id", "intro_video")), TextureView.class, "com.byted.broadcast.lite");
            if (textureView != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textureView, View.class, "com.byted.broadcast.lite"));
            }
            DouyinLoadingLayout douyinLoadingLayout2 = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_loading_view, "id", "douyin_loading_view")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
            if (douyinLoadingLayout2 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(douyinLoadingLayout2, View.class, "com.byted.broadcast.lite"));
            }
            if (Build.VERSION.SDK_INT >= 21) {
                TextureView textureView2 = (TextureView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_video, "id", "intro_video")), TextureView.class, "com.byted.broadcast.lite");
                if (textureView2 != null) {
                    textureView2.setClipToOutline(true);
                }
                TextureView textureView3 = (TextureView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_video, "id", "intro_video")), TextureView.class, "com.byted.broadcast.lite");
                if (textureView3 != null) {
                    textureView3.setOutlineProvider((ViewOutlineProvider) ZeusTransformUtils.preCheckCast(new e(), ViewOutlineProvider.class, "com.byted.broadcast.lite"));
                }
            }
            com.bytedance.android.live.broadcast.api.model.InteractItem kVar5 = this.d;
            if (kVar5 == null) {
                kotlin.jvm.internal.l.c("gameItem");
            }
            com.bytedance.android.live.broadcast.api.model.InteractGameExtra a5 = kVar5.a();
            String c2 = a5 != null ? a5.c() : null;
            if (c2 == null) {
                kotlin.jvm.internal.l.a();
            }
            this.g = c2;
            TextureView textureView4 = (TextureView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_video, "id", "intro_video")), TextureView.class, "com.byted.broadcast.lite");
            if (textureView4 != null) {
                textureView4.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast(this, TextureView.SurfaceTextureListener.class, "com.byted.broadcast.lite"));
            }
        } else {
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_image, "id", "intro_image")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView2 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(hSImageView2, View.class, "com.byted.broadcast.lite"));
            }
            TextureView textureView5 = (TextureView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_video, "id", "intro_video")), TextureView.class, "com.byted.broadcast.lite");
            if (textureView5 != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(textureView5, View.class, "com.byted.broadcast.lite"));
            }
            HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_image, "id", "intro_image")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView3 != null && (aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView3.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")) != null) {
                aVar.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_game_intro_image_load_fail, "drawable", "ttlive_game_intro_image_load_fail"));
            }
            HSImageView hSImageView4 = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_image, "id", "intro_image")), HSImageView.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.broadcast.api.model.InteractItem kVar6 = this.d;
            if (kVar6 == null) {
                kotlin.jvm.internal.l.c("gameItem");
            }
            com.bytedance.android.live.broadcast.api.model.InteractGameExtra a6 = kVar6.a();
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView4, a6 != null ? a6.b() : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_game_intro_media_bg, "drawable", "ttlive_game_intro_media_bg"));
        }
        HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.dialog_top_bg, "id", "dialog_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        SettingKey<LiveInteractGameConfig> settingKey = LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG");
        com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView5, ((LiveInteractGameConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), LiveInteractGameConfig.class, "com.byted.broadcast.lite")).getGameDialogCommonBackground(), 0);
        b();
        this.i = System.currentTimeMillis();
        com.bytedance.android.live.broadcast.api.game.interactgame.r rVar = com.bytedance.android.live.broadcast.api.game.interactgame.r.a;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar7 = this.d;
        if (kVar7 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        if (rVar.a(kVar7)) {
            IService a7 = com.bytedance.android.live.m.e.a(IInteractService.class);
            kotlin.jvm.internal.l.b(a7, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a7, IInteractService.class, "com.byted.broadcast.lite")).getPkState() == 1) {
                IService a8 = com.bytedance.android.live.m.e.a(IInteractService.class);
                kotlin.jvm.internal.l.b(a8, "ServiceManager.getServic…eractService::class.java)");
                com.bytedance.android.live.base.model.user.h pkRival = ((IInteractService) ZeusTransformUtils.preCheckCast(a8, IInteractService.class, "com.byted.broadcast.lite")).getPkRival();
                if (pkRival != null) {
                    str = pkRival.getId();
                    kotlin.jvm.internal.l.b(str, "it.id");
                    com.bytedance.android.live.broadcast.api.game.interactgame.d.a_.a(str, "interaction");
                }
            }
        }
        str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        com.bytedance.android.live.broadcast.api.game.interactgame.d.a_.a(str, "interaction");
    }

    /* compiled from: GameIntroductionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.l$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements DialogInterface.OnDismissListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            if (GameIntroductionDialog.this.k) {
                ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logGameIntroClick(0, GameIntroductionDialog.b(GameIntroductionDialog.this));
            } else {
                ((com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class), com.bytedance.android.live.liveinteract.plantform.core.BaseRtcListener.class, "com.byted.broadcast.lite")).logGameIntroClick(1, GameIntroductionDialog.b(GameIntroductionDialog.this));
            }
        }
    }

    /* compiled from: GameIntroductionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.l$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            GameIntroductionDialog.this.dismiss();
        }
    }

    /* compiled from: GameIntroductionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "view", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/ui/GameIntroductionDialog$onCreate$3$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.l$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            GameIntroductionDialog.this.c();
            View.OnClickListener onClickListener = GameIntroductionDialog.this.f;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            GameIntroductionDialog.this.k = true;
            GameIntroductionDialog.this.dismiss();
        }
    }

    /* compiled from: GameIntroductionDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/GameIntroductionDialog$onCreate$4", "Landroid/view/ViewOutlineProvider;", "getOutline", "", "view", "Landroid/view/View;", "outline", "Landroid/graphics/Outline;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.l$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends ViewOutlineProvider {
        e() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            kotlin.jvm.internal.l.d(view, "view");
            kotlin.jvm.internal.l.d(outline, "outline");
            outline.setRoundRect(new Rect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight()), bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(GameIntroductionDialog.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 4.0f));
        }
    }

    public void show() {
        super.show();
        this.k = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a() {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_layout, "id", "media_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout != null) {
            FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_layout, "id", "media_layout")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout2 == null || (layoutParams = frameLayout2.getLayoutParams()) == null) {
                layoutParams = null;
            } else {
                layoutParams.width = ay.b(258.0f);
                layoutParams.height = ay.b(145.0f);
            }
            frameLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        kotlin.jvm.internal.l.d(mp, "mp");
        String str = this.b;
        StringBuilder sb = new StringBuilder();
        sb.append("游戏介绍视频已经准备完成，开始播放：url = ");
        String str2 = this.g;
        if (str2 == null) {
            kotlin.jvm.internal.l.c("videoUrl");
        }
        sb.append(str2);
        com.bytedance.android.live.core.b_.a.c(str, sb.toString());
        mp.start();
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_loading_view, "id", "douyin_loading_view")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.setVisibility(8);
        }
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_image, "id", "intro_image")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        kotlin.jvm.internal.l.d(mp, "mp");
        au.a("播放介绍视频失败了[what=" + what + ",extra=" + extra + ']', 1);
        com.bytedance.android.live.core.b_.a.d(this.b, "介绍视频播放失败，[what=" + what + ",extra=" + extra + ']');
        DouyinLoadingLayout douyinLoadingLayout = (DouyinLoadingLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.douyin_loading_view, "id", "douyin_loading_view")), DouyinLoadingLayout.class, "com.byted.broadcast.lite");
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.setVisibility(8);
        }
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.loading_error, "id", "loading_error"));
        if (findViewById != null) {
            ay.c(findViewById);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        TextureView textureView;
        super.onDetachedFromWindow();
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.e;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.e = (MediaPlayer) ZeusTransformUtils.preCheckCast((Object) null, MediaPlayer.class, "com.byted.broadcast.lite");
        TextureView textureView2 = (TextureView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_video, "id", "intro_video")), TextureView.class, "com.byted.broadcast.lite");
        if (textureView2 != null) {
            textureView2.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast((Object) null, TextureView.SurfaceTextureListener.class, "com.byted.broadcast.lite"));
        }
        if (Build.VERSION.SDK_INT >= 21 && (textureView = (TextureView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.intro_video, "id", "intro_video")), TextureView.class, "com.byted.broadcast.lite")) != null) {
            textureView.setOutlineProvider((ViewOutlineProvider) ZeusTransformUtils.preCheckCast((Object) null, ViewOutlineProvider.class, "com.byted.broadcast.lite"));
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.go, "id", "go")), TextView.class, "com.byted.broadcast.lite");
        if (textView != null) {
            textView.setOnClickListener(null);
        }
        this.f = (View.OnClickListener) ZeusTransformUtils.preCheckCast((Object) null, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        if (surface != null) {
            surface.release();
        }
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.e;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.e = (MediaPlayer) ZeusTransformUtils.preCheckCast((Object) null, MediaPlayer.class, "com.byted.broadcast.lite");
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
        Surface surface2 = this.c;
        if (surface2 != null) {
            surface2.release();
        }
        this.c = new Surface(surface);
        MediaPlayer mediaPlayer = this.e;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
        if (this.e == null) {
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setLooping(true);
            String str = this.g;
            if (str == null) {
                kotlin.jvm.internal.l.c("videoUrl");
            }
            mediaPlayer2.setDataSource(str);
            mediaPlayer2.setOnPreparedListener((MediaPlayer.OnPreparedListener) ZeusTransformUtils.preCheckCast(this, MediaPlayer.OnPreparedListener.class, "com.byted.broadcast.lite"));
            mediaPlayer2.setOnErrorListener((MediaPlayer.OnErrorListener) ZeusTransformUtils.preCheckCast(this, MediaPlayer.OnErrorListener.class, "com.byted.broadcast.lite"));
            mediaPlayer2.prepareAsync();
            String str2 = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append("开始sync游戏介绍视频：url = ");
            String str3 = this.g;
            if (str3 == null) {
                kotlin.jvm.internal.l.c("videoUrl");
            }
            sb.append(str3);
            com.bytedance.android.live.core.b_.a.c(str2, sb.toString());
            this.e = mediaPlayer2;
        }
        MediaPlayer mediaPlayer3 = this.e;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setSurface(this.c);
        }
    }

    private final void b() {
        com.bytedance.android.live.broadcast.api.game.interactgame.d dVar = com.bytedance.android.live.broadcast.api.game.interactgame.d.a_;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar = this.d;
        if (kVar == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        com.bytedance.android.live.broadcast.api.model.InteractGameExtra a2 = kVar.a();
        long d2 = a2 != null ? a2.d() : 0L;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar2 = this.d;
        if (kVar2 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        String c2 = kVar2.c();
        WMiniGameUtil wMiniGameUtil = WMiniGameUtil.a;
        com.bytedance.ies.sdk.widgets.a aVar = this.h;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar3 = this.d;
        if (kVar3 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        boolean z = wMiniGameUtil.a(aVar, kVar3) > 1;
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        dVar.a(d2, c2, z, ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getPkState() == 1);
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar4 = this.d;
        if (kVar4 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        if (kVar4.b() == com.bytedance.android.live.broadcast.api.model.j.j.a()) {
            com.bytedance.android.live.broadcast.api.model.InteractItem kVar5 = this.d;
            if (kVar5 == null) {
                kotlin.jvm.internal.l.c("gameItem");
            }
            if (kVar5.a() != null) {
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("_param_for_special", "micro_game");
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.broadcast.api.model.InteractItem kVar6 = this.d;
                if (kVar6 == null) {
                    kotlin.jvm.internal.l.c("gameItem");
                }
                com.bytedance.android.live.broadcast.api.model.InteractGameExtra a4 = kVar6.a();
                if (a4 == null) {
                    kotlin.jvm.internal.l.a();
                }
                map.put("mp_id", a4.p());
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.broadcast.api.model.InteractItem kVar7 = this.d;
                if (kVar7 == null) {
                    kotlin.jvm.internal.l.c("gameItem");
                }
                com.bytedance.android.live.broadcast.api.model.InteractGameExtra a5 = kVar7.a();
                if (a5 == null) {
                    kotlin.jvm.internal.l.a();
                }
                map2.put("mp_gid", String.valueOf(a5.o()));
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.broadcast.api.model.InteractItem kVar8 = this.d;
                if (kVar8 == null) {
                    kotlin.jvm.internal.l.c("gameItem");
                }
                map3.put("mp_name", kVar8.c());
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", "023012");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", "live");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("location", "com_component");
                IWMiniGameService iWMiniGameService = this.l;
                if (iWMiniGameService != null) {
                    com.bytedance.android.live.broadcast.api.model.InteractItem kVar9 = this.d;
                    if (kVar9 == null) {
                        kotlin.jvm.internal.l.c("gameItem");
                    }
                    com.bytedance.android.live.broadcast.api.model.InteractGameExtra a6 = kVar9.a();
                    if (a6 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    String p = a6.p();
                    IWMiniGameService iWMiniGameService2 = this.l;
                    iWMiniGameService.a(p, iWMiniGameService2 != null ? iWMiniGameService2.a("show") : null, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        long currentTimeMillis = System.currentTimeMillis() - this.i;
        com.bytedance.android.live.broadcast.api.game.interactgame.d dVar = com.bytedance.android.live.broadcast.api.game.interactgame.d.a_;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar = this.d;
        if (kVar == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        com.bytedance.android.live.broadcast.api.model.InteractGameExtra a2 = kVar.a();
        long d2 = a2 != null ? a2.d() : 0L;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar2 = this.d;
        if (kVar2 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        String c2 = kVar2.c();
        WMiniGameUtil wMiniGameUtil = WMiniGameUtil.a;
        com.bytedance.ies.sdk.widgets.a aVar = this.h;
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar3 = this.d;
        if (kVar3 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        boolean z = wMiniGameUtil.a(aVar, kVar3) > 1;
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        dVar.a(d2, c2, z, currentTimeMillis, ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getPkState() == 1);
        com.bytedance.android.live.broadcast.api.model.InteractItem kVar4 = this.d;
        if (kVar4 == null) {
            kotlin.jvm.internal.l.c("gameItem");
        }
        if (kVar4.b() == com.bytedance.android.live.broadcast.api.model.j.j.a()) {
            com.bytedance.android.live.broadcast.api.model.InteractItem kVar5 = this.d;
            if (kVar5 == null) {
                kotlin.jvm.internal.l.c("gameItem");
            }
            if (kVar5.a() != null) {
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("_param_for_special", "micro_game");
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.broadcast.api.model.InteractItem kVar6 = this.d;
                if (kVar6 == null) {
                    kotlin.jvm.internal.l.c("gameItem");
                }
                com.bytedance.android.live.broadcast.api.model.InteractGameExtra a4 = kVar6.a();
                if (a4 == null) {
                    kotlin.jvm.internal.l.a();
                }
                map.put("mp_id", a4.p());
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.broadcast.api.model.InteractItem kVar7 = this.d;
                if (kVar7 == null) {
                    kotlin.jvm.internal.l.c("gameItem");
                }
                com.bytedance.android.live.broadcast.api.model.InteractGameExtra a5 = kVar7.a();
                if (a5 == null) {
                    kotlin.jvm.internal.l.a();
                }
                map2.put("mp_gid", String.valueOf(a5.o()));
                Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                com.bytedance.android.live.broadcast.api.model.InteractItem kVar8 = this.d;
                if (kVar8 == null) {
                    kotlin.jvm.internal.l.c("gameItem");
                }
                map3.put("mp_name", kVar8.c());
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", "023012");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", "live");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("location", "com_component");
                IWMiniGameService iWMiniGameService = this.l;
                if (iWMiniGameService != null) {
                    com.bytedance.android.live.broadcast.api.model.InteractItem kVar9 = this.d;
                    if (kVar9 == null) {
                        kotlin.jvm.internal.l.c("gameItem");
                    }
                    com.bytedance.android.live.broadcast.api.model.InteractGameExtra a6 = kVar9.a();
                    if (a6 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    String p = a6.p();
                    IWMiniGameService iWMiniGameService2 = this.l;
                    iWMiniGameService.a(p, iWMiniGameService2 != null ? iWMiniGameService2.a("click") : null, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }
}
