package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.InteractPlayViewConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractPlayViewManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0016H\u0002J\u0006\u0010-\u001a\u00020+J\u0016\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020)2\u0006\u0010,\u001a\u00020\u0016J4\u00100\u001a\u00020+2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u000203022\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020'2\u0006\u0010,\u001a\u00020\u0016H\u0002J\u0010\u00106\u001a\u00020\b2\u0006\u0010/\u001a\u00020)H\u0002R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/InteractPlayViewManager;", "", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mContext", "Landroid/content/Context;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;Landroid/content/Context;)V", "isStatusBarTransparent", "", "()Z", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mCurrentFoldMode", "", "mCurrentVer", "getMDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setMDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "mLivePlayView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "playViewHeight", "playViewWidth", "playViewX", "playViewY", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "room$delegate", "Lkotlin/Lazy;", "screenHeight", "getScreenHeight", "()I", "setScreenHeight", "(I)V", "getJsonObjectBySei", "Lorg/json/JSONObject;", "seiString", "", "reSetPlayView", "", "livePlayerView", "refresh", "resizeInteractPlayViewBySei", "sei", "resizePlayView", "configMap", "", "Lcom/bytedance/android/livesdk/config/InteractPlayViewConfig;", "ver", "canvas", "shouldHandle", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractPlayViewManager {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private AbsLivePlayerView f;
    private final kotlin.g g;
    private int h;
    private int i;
    private com.bytedance.ies.sdk.widgets.a j;
    private Context k;

    private final Room e() {
        return (Room) ZeusTransformUtils.preCheckCast(this.g.a(), Room.class, "com.byted.broadcast.lite");
    }

    public InteractPlayViewManager(com.bytedance.ies.sdk.widgets.a aVar, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "mContext");
        this.j = aVar;
        this.k = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
        Resources system = Resources.getSystem();
        kotlin.jvm.internal.l.b(system, "Resources.getSystem()");
        this.h = system.getDisplayMetrics().heightPixels;
        this.i = -1;
    }

    /* renamed from: d, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getJ() {
        return this.j;
    }

    /* compiled from: InteractPlayViewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.o$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends kotlin.jvm.internal.m implements Function0<Room> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Room invoke() {
            com.bytedance.ies.sdk.widgets.a j = InteractPlayViewManager.this.getJ();
            if (j != null) {
                return com.bytedance.android.live.core.utils.l.b(j);
            }
            return null;
        }
    }

    public final boolean a() {
        return com.bytedance.android.live.core.utils.aq.a && com.bytedance.android.live.core.utils.aq.b && com.bytedance.android.live.core.utils.aq.b();
    }

    public final void a(int i) {
        this.h = i;
    }

    /* renamed from: b, reason: from getter */
    public final int getH() {
        return this.h;
    }

    public final void a(String str, AbsLivePlayerView absLivePlayerView) {
        kotlin.jvm.internal.l.d(str, "sei");
        kotlin.jvm.internal.l.d(absLivePlayerView, "livePlayerView");
        if (a(str)) {
            this.f = absLivePlayerView;
            JSONObject b2 = b(str);
            if (b2 != null) {
                try {
                    if (b2.has("app_data")) {
                        String string = b2.getString("app_data");
                        kotlin.jvm.internal.l.b(string, "jsonObject.getString(\"app_data\")");
                        JSONObject jSONObject = new JSONObject(new kotlin.e.k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), ""));
                        JSONObject optJSONObject = jSONObject.optJSONObject("canvas");
                        int optInt = jSONObject.optInt("ver");
                        SettingKey<Map<Integer, InteractPlayViewConfig>> settingKey = LiveConfigSettingKeys.LIVE_PLAYER_VIEW_LAYOUT_CONFIG;
                        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…PLAYER_VIEW_LAYOUT_CONFIG");
                        Map<Integer, InteractPlayViewConfig> map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
                        if (optInt >= 8 && map.containsKey(Integer.valueOf(optInt))) {
                            if (this.a != optInt) {
                                this.a = optInt;
                                this.i = com.bytedance.android.live.core.utils.b_.b.a();
                                kotlin.jvm.internal.l.b(map, "configMap");
                                kotlin.jvm.internal.l.b(optJSONObject, "canvas");
                                a(map, optInt, optJSONObject, absLivePlayerView);
                                com.bytedance.ies.sdk.widgets.a aVar = this.j;
                                if (aVar != null) {
                                    aVar.a("cmd_audience_add_pk_background", true);
                                }
                            } else if (com.bytedance.android.live.core.utils.b_.b.b() && com.bytedance.android.live.core.utils.b_.b.a() != this.i) {
                                this.i = com.bytedance.android.live.core.utils.b_.b.a();
                                kotlin.jvm.internal.l.b(map, "configMap");
                                kotlin.jvm.internal.l.b(optJSONObject, "canvas");
                                a(map, optInt, optJSONObject, absLivePlayerView);
                                com.bytedance.ies.sdk.widgets.a aVar2 = this.j;
                                if (aVar2 != null) {
                                    aVar2.a("cmd_audience_add_pk_background", true);
                                }
                            }
                        } else {
                            a(absLivePlayerView);
                        }
                    } else {
                        a(absLivePlayerView);
                    }
                } catch (JSONException e) {
                    com.bytedance.android.live.core.b_.a.b("InteractPlayViewManager", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    private final boolean a(String str) {
        Room e = e();
        if (e == null || !e.isLiveTypeAudio()) {
            return kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Android", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_IOS", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Windows", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("app_data", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null);
        }
        return false;
    }

    private final void a(AbsLivePlayerView absLivePlayerView) {
        if (this.a != 0) {
            IRenderView renderView = absLivePlayerView.getRenderView();
            if (!ZeusTransformUtils.instanceOf(renderView, View.class)) {
                renderView = null;
            }
            View view = (View) ZeusTransformUtils.preCheckCast(renderView, View.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(view != null ? view.getLayoutParams() : null, FrameLayout.LayoutParams.class)) {
                View view2 = (View) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(absLivePlayerView, View.class) ? null : absLivePlayerView, View.class, "com.byted.broadcast.lite");
                if (view2 != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
                absLivePlayerView.getRenderView().setScaleType(2);
                IRenderView renderView2 = absLivePlayerView.getRenderView();
                if (!ZeusTransformUtils.instanceOf(renderView2, View.class)) {
                    renderView2 = null;
                }
                View view3 = (View) ZeusTransformUtils.preCheckCast(renderView2, View.class, "com.byted.broadcast.lite");
                if (view3 != null) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams2.gravity = 17;
                    view3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
                IRenderView renderView3 = absLivePlayerView.getRenderView();
                View view4 = (View) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(renderView3, View.class) ? renderView3 : null, View.class, "com.byted.broadcast.lite");
                if (view4 != null) {
                    view4.requestLayout();
                }
            }
            com.bytedance.ies.sdk.widgets.a aVar = this.j;
            if (aVar != null) {
                aVar.a("cmd_audience_add_pk_background", false);
            }
            this.a = 0;
        }
    }

    private final void a(Map<Integer, InteractPlayViewConfig> map, int i, JSONObject jSONObject, AbsLivePlayerView absLivePlayerView) {
        int a2;
        ViewGroup.LayoutParams layoutParams;
        int a3;
        ViewGroup.LayoutParams layoutParams2;
        ViewParent parent;
        InteractPlayViewConfig interactPlayViewConfig = (InteractPlayViewConfig) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")).get(Integer.valueOf(i)), InteractPlayViewConfig.class, "com.byted.broadcast.lite");
        Resources system = Resources.getSystem();
        kotlin.jvm.internal.l.b(system, "Resources.getSystem()");
        int i2 = system.getDisplayMetrics().widthPixels;
        if (interactPlayViewConfig != null) {
            int optInt = jSONObject.optInt("height");
            int optInt2 = jSONObject.optInt("width");
            View view = (View) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(absLivePlayerView, View.class) ? null : absLivePlayerView, View.class, "com.byted.broadcast.lite");
            if (view != null) {
                view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            IRenderView renderView = absLivePlayerView.getRenderView();
            if (!ZeusTransformUtils.instanceOf(renderView, View.class)) {
                renderView = null;
            }
            View view2 = (View) ZeusTransformUtils.preCheckCast(renderView, View.class, "com.byted.broadcast.lite");
            if (view2 != null) {
                view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            IRenderView renderView2 = absLivePlayerView.getRenderView();
            if (!ZeusTransformUtils.instanceOf(renderView2, View.class)) {
                renderView2 = null;
            }
            View view3 = (View) ZeusTransformUtils.preCheckCast(renderView2, View.class, "com.byted.broadcast.lite");
            if (view3 != null) {
                view3.setTranslationY(0.0f);
            }
            IRenderView renderView3 = absLivePlayerView.getRenderView();
            if (!ZeusTransformUtils.instanceOf(renderView3, View.class)) {
                renderView3 = null;
            }
            View view4 = (View) ZeusTransformUtils.preCheckCast(renderView3, View.class, "com.byted.broadcast.lite");
            if (view4 != null) {
                view4.setTranslationX(0.0f);
            }
            if (com.bytedance.android.live.core.utils.b_.b.b() && com.bytedance.android.live.core.utils.b_.b.a() == 0 && (i == 9 || i == 11)) {
                absLivePlayerView.setScaleType(0);
                IRenderView renderView4 = absLivePlayerView.getRenderView();
                if (!ZeusTransformUtils.instanceOf(renderView4, View.class)) {
                    renderView4 = null;
                }
                View view5 = (View) ZeusTransformUtils.preCheckCast(renderView4, View.class, "com.byted.broadcast.lite");
                if (view5 != null) {
                    Boolean.valueOf(view5.post((Runnable) ZeusTransformUtils.preCheckCast(new a(jSONObject, absLivePlayerView, i, i2), Runnable.class, "com.byted.broadcast.lite")));
                }
                IRenderView renderView5 = absLivePlayerView.getRenderView();
                if (!ZeusTransformUtils.instanceOf(renderView5, View.class)) {
                    renderView5 = null;
                }
                View view6 = (View) ZeusTransformUtils.preCheckCast(renderView5, View.class, "com.byted.broadcast.lite");
                ViewGroup.LayoutParams layoutParams3 = view6 != null ? view6.getLayoutParams() : null;
                if (!ZeusTransformUtils.instanceOf(layoutParams3, FrameLayout.LayoutParams.class)) {
                    layoutParams3 = null;
                }
                FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams4 != null) {
                    layoutParams4.gravity = 1;
                    kotlin.ab abVar = kotlin.ab.a;
                }
            } else {
                if (interactPlayViewConfig.getB() == 1) {
                    int a4 = (int) (((i2 - com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getH())) - com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getI())) / interactPlayViewConfig.getC().getC());
                    this.b = a4;
                    this.c = (int) (((a4 * 1.0f) / optInt2) * optInt);
                    IRenderView renderView6 = absLivePlayerView.getRenderView();
                    if (!ZeusTransformUtils.instanceOf(renderView6, View.class)) {
                        renderView6 = null;
                    }
                    View view7 = (View) ZeusTransformUtils.preCheckCast(renderView6, View.class, "com.byted.broadcast.lite");
                    if (view7 != null && (layoutParams2 = view7.getLayoutParams()) != null) {
                        layoutParams2.width = this.b;
                        layoutParams2.height = this.c;
                        kotlin.ab abVar2 = kotlin.ab.a;
                    }
                    IRenderView renderView7 = absLivePlayerView.getRenderView();
                    if (!ZeusTransformUtils.instanceOf(renderView7, View.class)) {
                        renderView7 = null;
                    }
                    View view8 = (View) ZeusTransformUtils.preCheckCast(renderView7, View.class, "com.byted.broadcast.lite");
                    ViewGroup.LayoutParams layoutParams5 = view8 != null ? view8.getLayoutParams() : null;
                    if (!ZeusTransformUtils.instanceOf(layoutParams5, FrameLayout.LayoutParams.class)) {
                        layoutParams5 = null;
                    }
                    FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams5, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    if (layoutParams6 != null) {
                        layoutParams6.gravity = 8388611;
                        int a5 = (int) (com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getH()) - ((this.b * 1.0f) * interactPlayViewConfig.getC().getA()));
                        this.d = a5;
                        layoutParams6.leftMargin = a5;
                        kotlin.ab abVar3 = kotlin.ab.a;
                    }
                    if (this.c > this.h) {
                        a3 = interactPlayViewConfig.getD().getA();
                    } else {
                        a3 = interactPlayViewConfig.getE().getA();
                    }
                    if (a3 == 1) {
                        IRenderView renderView8 = absLivePlayerView.getRenderView();
                        if (!ZeusTransformUtils.instanceOf(renderView8, View.class)) {
                            renderView8 = null;
                        }
                        View view9 = (View) ZeusTransformUtils.preCheckCast(renderView8, View.class, "com.byted.broadcast.lite");
                        ViewGroup.LayoutParams layoutParams7 = view9 != null ? view9.getLayoutParams() : null;
                        if (!ZeusTransformUtils.instanceOf(layoutParams7, FrameLayout.LayoutParams.class)) {
                            layoutParams7 = null;
                        }
                        FrameLayout.LayoutParams layoutParams8 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams7, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                        if (layoutParams8 != null) {
                            layoutParams8.gravity = 48;
                            this.e = (int) (com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getF()) - ((this.c * 1.0f) * interactPlayViewConfig.getC().getB()));
                            this.e = 0;
                            if (a()) {
                                layoutParams8.topMargin = this.e + com.bytedance.android.live.core.utils.aq.a(this.k);
                            } else {
                                layoutParams8.topMargin = this.e;
                            }
                            kotlin.ab abVar4 = kotlin.ab.a;
                        }
                    } else if (a3 == 4) {
                        IRenderView renderView9 = absLivePlayerView.getRenderView();
                        if (!ZeusTransformUtils.instanceOf(renderView9, View.class)) {
                            renderView9 = null;
                        }
                        View view10 = (View) ZeusTransformUtils.preCheckCast(renderView9, View.class, "com.byted.broadcast.lite");
                        ViewGroup.LayoutParams layoutParams9 = view10 != null ? view10.getLayoutParams() : null;
                        if (!ZeusTransformUtils.instanceOf(layoutParams9, FrameLayout.LayoutParams.class)) {
                            layoutParams9 = null;
                        }
                        FrameLayout.LayoutParams layoutParams10 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams9, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                        if (layoutParams10 != null) {
                            layoutParams10.gravity = 16;
                            if (a()) {
                                layoutParams10.topMargin = com.bytedance.android.live.core.utils.aq.a(this.k);
                            }
                            this.e = (this.h - this.c) / 2;
                            kotlin.ab abVar5 = kotlin.ab.a;
                        }
                    } else if (a3 == 7) {
                        IRenderView renderView10 = absLivePlayerView.getRenderView();
                        if (!ZeusTransformUtils.instanceOf(renderView10, View.class)) {
                            renderView10 = null;
                        }
                        View view11 = (View) ZeusTransformUtils.preCheckCast(renderView10, View.class, "com.byted.broadcast.lite");
                        ViewGroup.LayoutParams layoutParams11 = view11 != null ? view11.getLayoutParams() : null;
                        if (!ZeusTransformUtils.instanceOf(layoutParams11, FrameLayout.LayoutParams.class)) {
                            layoutParams11 = null;
                        }
                        FrameLayout.LayoutParams layoutParams12 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams11, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                        if (layoutParams12 != null) {
                            layoutParams12.gravity = 80;
                            layoutParams12.bottomMargin = (int) (com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getG()) - ((this.c * 1.0f) * ((1 - interactPlayViewConfig.getC().getB()) - interactPlayViewConfig.getC().getD())));
                            this.e = (this.h - this.c) - layoutParams12.bottomMargin;
                            kotlin.ab abVar6 = kotlin.ab.a;
                        }
                    }
                }
                if (interactPlayViewConfig.getB() == 2) {
                    int a6 = (int) (((this.h - com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getF())) - com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getG())) / interactPlayViewConfig.getC().getD());
                    this.c = a6;
                    this.b = (int) (((a6 * 1.0f) / optInt) * optInt2);
                    IRenderView renderView11 = absLivePlayerView.getRenderView();
                    if (!ZeusTransformUtils.instanceOf(renderView11, View.class)) {
                        renderView11 = null;
                    }
                    View view12 = (View) ZeusTransformUtils.preCheckCast(renderView11, View.class, "com.byted.broadcast.lite");
                    if (view12 != null && (layoutParams = view12.getLayoutParams()) != null) {
                        layoutParams.width = this.b;
                        layoutParams.height = this.c;
                        kotlin.ab abVar7 = kotlin.ab.a;
                    }
                    IRenderView renderView12 = absLivePlayerView.getRenderView();
                    if (!ZeusTransformUtils.instanceOf(renderView12, View.class)) {
                        renderView12 = null;
                    }
                    View view13 = (View) ZeusTransformUtils.preCheckCast(renderView12, View.class, "com.byted.broadcast.lite");
                    ViewGroup.LayoutParams layoutParams13 = view13 != null ? view13.getLayoutParams() : null;
                    if (!ZeusTransformUtils.instanceOf(layoutParams13, FrameLayout.LayoutParams.class)) {
                        layoutParams13 = null;
                    }
                    FrameLayout.LayoutParams layoutParams14 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams13, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                    if (layoutParams14 != null) {
                        layoutParams14.gravity = 48;
                        this.e = (int) (com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getF()) - ((this.c * 1.0f) * interactPlayViewConfig.getC().getB()));
                        if (a()) {
                            layoutParams14.topMargin = this.e + com.bytedance.android.live.core.utils.aq.a(this.k);
                        } else {
                            layoutParams14.topMargin = this.e;
                        }
                        kotlin.ab abVar8 = kotlin.ab.a;
                    }
                    if (this.b > i2) {
                        a2 = interactPlayViewConfig.getD().getA();
                    } else {
                        a2 = interactPlayViewConfig.getE().getA();
                    }
                    if (a2 == 3) {
                        IRenderView renderView13 = absLivePlayerView.getRenderView();
                        if (!ZeusTransformUtils.instanceOf(renderView13, View.class)) {
                            renderView13 = null;
                        }
                        View view14 = (View) ZeusTransformUtils.preCheckCast(renderView13, View.class, "com.byted.broadcast.lite");
                        ViewGroup.LayoutParams layoutParams15 = view14 != null ? view14.getLayoutParams() : null;
                        if (!ZeusTransformUtils.instanceOf(layoutParams15, FrameLayout.LayoutParams.class)) {
                            layoutParams15 = null;
                        }
                        FrameLayout.LayoutParams layoutParams16 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams15, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                        if (layoutParams16 != null) {
                            layoutParams16.gravity = 8388611;
                            int a7 = (int) (com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getH()) - ((this.b * 1.0f) * interactPlayViewConfig.getC().getA()));
                            this.d = a7;
                            layoutParams16.leftMargin = a7;
                            kotlin.ab abVar9 = kotlin.ab.a;
                        }
                    } else if (a2 == 4) {
                        IRenderView renderView14 = absLivePlayerView.getRenderView();
                        if (!ZeusTransformUtils.instanceOf(renderView14, View.class)) {
                            renderView14 = null;
                        }
                        View view15 = (View) ZeusTransformUtils.preCheckCast(renderView14, View.class, "com.byted.broadcast.lite");
                        ViewGroup.LayoutParams layoutParams17 = view15 != null ? view15.getLayoutParams() : null;
                        if (!ZeusTransformUtils.instanceOf(layoutParams17, FrameLayout.LayoutParams.class)) {
                            layoutParams17 = null;
                        }
                        FrameLayout.LayoutParams layoutParams18 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams17, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                        if (layoutParams18 != null) {
                            layoutParams18.gravity = 1;
                            this.d = (i2 - this.b) / 2;
                            kotlin.ab abVar10 = kotlin.ab.a;
                        }
                    } else if (a2 == 5) {
                        IRenderView renderView15 = absLivePlayerView.getRenderView();
                        if (!ZeusTransformUtils.instanceOf(renderView15, View.class)) {
                            renderView15 = null;
                        }
                        View view16 = (View) ZeusTransformUtils.preCheckCast(renderView15, View.class, "com.byted.broadcast.lite");
                        ViewGroup.LayoutParams layoutParams19 = view16 != null ? view16.getLayoutParams() : null;
                        if (!ZeusTransformUtils.instanceOf(layoutParams19, FrameLayout.LayoutParams.class)) {
                            layoutParams19 = null;
                        }
                        FrameLayout.LayoutParams layoutParams20 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams19, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
                        if (layoutParams20 != null) {
                            layoutParams20.gravity = 8388613;
                            layoutParams20.rightMargin = (int) (com.bytedance.android.live.core.utils.an.a(interactPlayViewConfig.getI()) - ((this.b * 1.0f) * ((1 - interactPlayViewConfig.getC().getA()) - interactPlayViewConfig.getC().getC())));
                            this.d = (i2 - this.b) - layoutParams20.rightMargin;
                            kotlin.ab abVar11 = kotlin.ab.a;
                        }
                    }
                }
            }
            IRenderView renderView16 = absLivePlayerView.getRenderView();
            if (!ZeusTransformUtils.instanceOf(renderView16, View.class)) {
                renderView16 = null;
            }
            View view17 = (View) ZeusTransformUtils.preCheckCast(renderView16, View.class, "com.byted.broadcast.lite");
            if (view17 != null) {
                view17.requestLayout();
                kotlin.ab abVar12 = kotlin.ab.a;
            }
            AbsLivePlayerView absLivePlayerView2 = this.f;
            ViewParent parent2 = (absLivePlayerView2 == null || (parent = absLivePlayerView2.getParent()) == null) ? null : parent.getParent();
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(parent2, FrameLayout.class) ? null : parent2, FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                Boolean.valueOf(frameLayout.post((Runnable) ZeusTransformUtils.preCheckCast(new b(jSONObject, absLivePlayerView, i, i2), Runnable.class, "com.byted.broadcast.lite")));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPlayViewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/chatroom/ui/InteractPlayViewManager$resizePlayView$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.o$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ AbsLivePlayerView c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        a(JSONObject jSONObject, AbsLivePlayerView absLivePlayerView, int i, int i2) {
            this.b = jSONObject;
            this.c = absLivePlayerView;
            this.d = i;
            this.e = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.bytedance.ies.sdk.widgets.a j = InteractPlayViewManager.this.getJ();
            if (j != null) {
                j.a("fold_container_width", Integer.valueOf(this.c.getRenderView().getWidth()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InteractPlayViewManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/chatroom/ui/InteractPlayViewManager$resizePlayView$1$14"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.o$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ AbsLivePlayerView c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        b(JSONObject jSONObject, AbsLivePlayerView absLivePlayerView, int i, int i2) {
            this.b = jSONObject;
            this.c = absLivePlayerView;
            this.d = i;
            this.e = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent;
            ViewParent parent2;
            Integer num;
            SettingKey<Boolean> settingKey = LiveSettingKeys.LIVE_VIDEO_TALK_FLOAT_LAYOUT_MIC_ALIGNMENT_OPT;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_VID…_LAYOUT_MIC_ALIGNMENT_OPT");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_VID…T_MIC_ALIGNMENT_OPT.value");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                AbsLivePlayerView absLivePlayerView = InteractPlayViewManager.this.f;
                ViewParent parent3 = (absLivePlayerView == null || (parent = absLivePlayerView.getParent()) == null) ? null : parent.getParent();
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent3, FrameLayout.class) ? parent3 : null, FrameLayout.class, "com.byted.broadcast.lite");
                int height = frameLayout != null ? frameLayout.getHeight() : 0;
                if (height == 0 || height == InteractPlayViewManager.this.getH()) {
                    return;
                }
                InteractPlayViewManager.this.a(height);
                InteractPlayViewManager.this.a = 0;
                return;
            }
            com.bytedance.ies.sdk.widgets.a j = InteractPlayViewManager.this.getJ();
            int intValue = (j == null || (num = (Integer) ZeusTransformUtils.preCheckCast(j.b("cmd_interact_player_view_height_change", 0), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue();
            if (intValue == 0) {
                AbsLivePlayerView absLivePlayerView2 = InteractPlayViewManager.this.f;
                ViewParent parent4 = (absLivePlayerView2 == null || (parent2 = absLivePlayerView2.getParent()) == null) ? null : parent2.getParent();
                FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent4, FrameLayout.class) ? parent4 : null, FrameLayout.class, "com.byted.broadcast.lite");
                int height2 = frameLayout2 != null ? frameLayout2.getHeight() : 0;
                if (height2 == 0 || height2 == InteractPlayViewManager.this.getH()) {
                    return;
                }
                InteractPlayViewManager.this.a(height2);
                InteractPlayViewManager.this.a = 0;
                return;
            }
            if (intValue != InteractPlayViewManager.this.getH()) {
                InteractPlayViewManager.this.a(intValue);
                InteractPlayViewManager.this.a = 0;
            }
        }
    }

    private final JSONObject b(String str) {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("info") || !jSONObject.has("source") || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("zego", CharSequence.class, "com.byted.broadcast.lite"))) {
                return jSONObject;
            }
            Object obj = jSONObject.get("info");
            if (obj != null) {
                return (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
            }
            throw new kotlin.u("null cannot be cast to non-null type org.json.JSONObject");
        } catch (JSONException e) {
            com.bytedance.android.live.core.b_.a.b("InteractPlayViewManager", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            return null;
        }
    }

    public final void c() {
        if (this.a != 0) {
            AbsLivePlayerView absLivePlayerView = this.f;
            if (absLivePlayerView != null) {
                IRenderView renderView = absLivePlayerView.getRenderView();
                if (!ZeusTransformUtils.instanceOf(renderView, View.class)) {
                    renderView = null;
                }
                View view = (View) ZeusTransformUtils.preCheckCast(renderView, View.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(view != null ? view.getLayoutParams() : null, FrameLayout.LayoutParams.class)) {
                    View view2 = (View) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(absLivePlayerView, View.class) ? null : absLivePlayerView, View.class, "com.byted.broadcast.lite");
                    if (view2 != null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.gravity = 17;
                        view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                    }
                    absLivePlayerView.getRenderView().setScaleType(2);
                    IRenderView renderView2 = absLivePlayerView.getRenderView();
                    if (!ZeusTransformUtils.instanceOf(renderView2, View.class)) {
                        renderView2 = null;
                    }
                    View view3 = (View) ZeusTransformUtils.preCheckCast(renderView2, View.class, "com.byted.broadcast.lite");
                    if (view3 != null) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams2.gravity = 17;
                        view3.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                    }
                    IRenderView renderView3 = absLivePlayerView.getRenderView();
                    View view4 = (View) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(renderView3, View.class) ? renderView3 : null, View.class, "com.byted.broadcast.lite");
                    if (view4 != null) {
                        view4.requestLayout();
                    }
                }
            }
            this.a = 0;
        }
    }
}
