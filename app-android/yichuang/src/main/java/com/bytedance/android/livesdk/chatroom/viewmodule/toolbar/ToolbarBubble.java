package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.textmessage.e;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.ToolbarTipConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextFormat;
import com.bytedance.common.utility.UIUtils;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.w;

/* compiled from: ToolbarBubble.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0016J0\u0010\u0014\u001a\u00020\u00112\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\u0017H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubble;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubble;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar_behavior/command/IconBubbleCommand;", "context", "Landroid/content/Context;", "anchorView", "Landroid/view/View;", "(Landroid/content/Context;Landroid/view/View;)V", "callback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarBubbleCallback;", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "popup", "Lcom/bytedance/android/livesdk/popup/LivePopup;", "popupShowTimes", "", "computeShowTimes", "", "type", "dismiss", "logToolbarBubble", "extra", "", "", "messageType", "action", "show", IHostShare.ShareType.COMMAND, "toString", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarBubble implements IToolbarBubble<IconBubbleCommand> {
    public static final a a = new a(null);
    private CompositeDisposable b;
    private IToolbarBubbleCallback c;
    private com.bytedance.android.livesdk.popup.c d;
    private int e;
    private final Context f;
    private final View g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarBubble.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "bgDrawable", "Landroid/graphics/drawable/Drawable;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function1<Drawable, kotlin.ab> {
        final /* synthetic */ ToolbarBubble a;
        final /* synthetic */ TextView b;
        final /* synthetic */ w.b c;
        final /* synthetic */ w.b d;
        final /* synthetic */ IconBubbleCommand e;
        final /* synthetic */ ImageView f;
        final /* synthetic */ View g;
        final /* synthetic */ IToolbarBubbleCallback h;
        final /* synthetic */ View i;
        final /* synthetic */ long j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ToolbarBubble toolbarBubble, TextView textView, w.b bVar, w.b bVar2, IconBubbleCommand iconBubbleCommand, ImageView imageView, View view, IToolbarBubbleCallback iToolbarBubbleCallback, View view2, long j) {
            super(1);
            IToolbarBubbleCallback iToolbarBubbleCallback2 = (IToolbarBubbleCallback) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleCallback, IToolbarBubbleCallback.class, "com.byted.broadcast.lite");
            this.a = toolbarBubble;
            this.b = textView;
            this.c = bVar;
            this.d = bVar2;
            this.e = iconBubbleCommand;
            this.f = imageView;
            this.g = view;
            this.h = iToolbarBubbleCallback2;
            this.i = view2;
            this.j = j;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ToolbarBubble.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"alignWithAnchor", "", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends kotlin.jvm.internal.m implements Function1<View, kotlin.ab> {
            final /* synthetic */ float a;
            final /* synthetic */ float b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(float f, float f2) {
                super(1);
                this.a = f;
                this.b = f2;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
                return kotlin.ab.a;
            }

            public final void a(View view) {
                kotlin.jvm.internal.l.d(view, "$this$alignWithAnchor");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (!ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class)) {
                    layoutParams = null;
                }
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
                if (layoutParams2 != null) {
                    layoutParams2.gravity = 5;
                    layoutParams2.rightMargin = (int) ((this.a + this.b) - (view.getMeasuredWidth() / 2));
                    view.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                }
            }
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Drawable) ZeusTransformUtils.preCheckCast(obj, Drawable.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(Drawable drawable) {
            kotlin.jvm.internal.l.d(drawable, "bgDrawable");
            if (!ToolbarBubble.a.a(this.a.g)) {
                this.a.a();
                return;
            }
            this.b.setPadding(this.c.a, this.d.a, this.c.a, this.d.a);
            com.bytedance.android.live.core.utils.an.a((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), drawable);
            Map<String, String> i = this.e.i();
            e.a aVar = null;
            if (kotlin.jvm.internal.l.a(i != null ? (String) ZeusTransformUtils.preCheckCast(i.get("message_type"), String.class, "com.byted.broadcast.lite") : null, "101")) {
                aVar = com.bytedance.android.livesdk.chatroom.textmessage.e.a();
                aVar.d(Color.parseColor("#b44100"));
            }
            Text c = this.e.getC();
            if (c == null) {
                c = new Text();
                c.setDefaultPattern(this.e.getB());
                TextFormat textFormat = new TextFormat();
                kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
                String format = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_color_popup_text, "color", "ttlive_color_popup_text")))}, 1));
                kotlin.jvm.internal.l.c(format, "java.lang.String.format(format, *args)");
                textFormat.setColor(format);
                c.setDefaultFormat(textFormat);
            }
            TextView textView = this.b;
            kotlin.jvm.internal.l.b(textView, "bubbleTv");
            com.bytedance.android.livesdk.chatroom.model.aj a2 = com.bytedance.android.livesdk.chatroom.textmessage.e.a(c, aVar);
            kotlin.jvm.internal.l.b(a2, "TextPieceHelper.parsePat…(bubbleText, parseConfig)");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(a2.a(), CharSequence.class, "com.byted.broadcast.lite"));
            ImageModel g = this.e.getG();
            if (g == null || !g.isValid()) {
                this.f.setImageDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_popup_arrow, "drawable", "ttlive_ic_popup_arrow")));
            } else {
                com.bytedance.android.livesdk.chatroom.utils.l.a(this.f, this.e.getG());
            }
            boolean z = this.e.getActionType() == 2;
            if (z) {
                UIUtils.setViewVisibility(this.g, 0);
                this.g.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab.d.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        d.this.h.c();
                        d.this.a.a();
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            final String scheme = this.e.getScheme();
            if (scheme == null) {
                scheme = "";
            }
            ToolbarBubble toolbarBubble = this.a;
            toolbarBubble.d = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.popup.c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(toolbarBubble.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(this.i), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).d(true), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).a((PopupWindow.OnDismissListener) ZeusTransformUtils.preCheckCast(new PopupWindow.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab.d.2
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    d.this.a.a();
                }
            }, PopupWindow.OnDismissListener.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite")).a((c.a) ZeusTransformUtils.preCheckCast(new c.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab.d.3
                public final void initViews(final View view, com.bytedance.android.livesdk.popup.c cVar) {
                    d.this.h.a();
                    view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab.d.3.1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ToolbarBubble.a(d.this.a, d.this.e.i(), d.this.e.getMessageType(), "click");
                            if (((CharSequence) ZeusTransformUtils.preCheckCast(scheme, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                                com.bytedance.android.livesdk.ao.c<Long> cVar2 = com.bytedance.android.livesdk.ao.e.a;
                                kotlin.jvm.internal.l.b(cVar2, "ToolbarMoreProperties.GIFT_CYCLE_RELEASE_ID");
                                if (((Long) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Long.class, "com.byted.broadcast.lite")).longValue() >= 0) {
                                    String queryParameter = Uri.parse(scheme).getQueryParameter("gift_id");
                                    long parseLong = queryParameter != null ? Long.parseLong(queryParameter) : -1L;
                                    com.bytedance.android.livesdk.ao.c<List<Long>> cVar3 = com.bytedance.android.livesdk.ao.e.d;
                                    kotlin.jvm.internal.l.b(cVar3, "ToolbarMoreProperties.GIFT_CYCLE_RELEASE_GIFT_IDS");
                                    List list = (List) ZeusTransformUtils.preCheckCast(cVar3.getValue(), List.class, "com.byted.broadcast.lite");
                                    if (parseLong != -1 && list != null && (!((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).isEmpty()) && list.contains(Long.valueOf(parseLong))) {
                                        com.bytedance.android.livesdk.ao.c<Long> cVar4 = com.bytedance.android.livesdk.ao.e.a;
                                        kotlin.jvm.internal.l.b(cVar4, "ToolbarMoreProperties.GIFT_CYCLE_RELEASE_ID");
                                        cVar4.setValue(-1L);
                                        al.a().a(ToolbarButton.MORE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(false), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
                                    }
                                }
                                com.bytedance.android.livesdk.schema.interfaces.b bVar = (com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite");
                                if (bVar != null) {
                                    bVar.handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), scheme);
                                }
                            }
                            if ((!kotlin.jvm.internal.l.a(view, d.this.b)) && (!kotlin.jvm.internal.l.a(view, d.this.g))) {
                                d.this.a.a();
                            }
                        }
                    }, View.OnClickListener.class, "com.byted.broadcast.lite"));
                }
            }, c.a.class, "com.byted.broadcast.lite")).c(), com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.popup.c cVar = this.a.d;
            if (cVar != null) {
                TextView textView2 = this.b;
                int measuredWidth = textView2 != null ? textView2.getMeasuredWidth() : 0;
                float dip2Px = UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f);
                this.a.g.getLocationOnScreen(new int[2]);
                float width = ((com.bytedance.android.live.core.utils.an.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).widthPixels - dip2Px) - r7[0]) - (this.a.g.getWidth() / 2);
                if (measuredWidth > 2 * width) {
                    a aVar2 = new a(width, dip2Px);
                    ImageView imageView = this.f;
                    kotlin.jvm.internal.l.b(imageView, "bubbleArrow");
                    aVar2.a((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
                    if (z) {
                        View view = this.g;
                        kotlin.jvm.internal.l.b(view, "giftIconClickView");
                        aVar2.a(view);
                    }
                    UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), -3, -3, com.bytedance.android.live.core.utils.an.a(8.0f), -3);
                }
                if (z) {
                    cVar.a(this.a.g, 1, 0, com.bytedance.android.live.core.utils.an.a(-2.0f), com.bytedance.android.live.core.utils.an.a(38.0f));
                } else {
                    cVar.a(this.a.g, 1, 0, 0, com.bytedance.android.live.core.utils.an.a(-2.0f));
                }
                this.a.a(this.e.getMessageType());
                ToolbarBubble.a(this.a, this.e.i(), this.e.getMessageType(), "show");
            }
            long j = this.j;
            if (j > 0) {
                Observable timer = Observable.timer(j, TimeUnit.SECONDS);
                kotlin.jvm.internal.l.b(timer, "Observable.timer(displayTime, TimeUnit.SECONDS)");
                com.bytedance.android.live.core.rxutils.k.a(com.bytedance.android.live.core.rxutils.k.b(timer).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab.d.4
                    public /* synthetic */ void accept(Object obj) {
                        a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                    }

                    public final void a(Long l) {
                        d.this.a.a();
                    }
                }, Consumer.class, "com.byted.broadcast.lite")), this.a.b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ToolbarBubble.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        final /* synthetic */ ToolbarBubble a;
        final /* synthetic */ w.b b;
        final /* synthetic */ w.b c;
        final /* synthetic */ Function1 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ToolbarBubble toolbarBubble, w.b bVar, w.b bVar2, Function1 function1) {
            super(0);
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = toolbarBubble;
            this.b = bVar;
            this.c = bVar2;
            this.d = function12;
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            Drawable drawable = ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_new_gift_tip, "drawable", "ttlive_bg_new_gift_tip"));
            this.b.a = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 14.5f);
            this.c.a = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.f, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.5f);
            Function1 function1 = this.d;
            kotlin.jvm.internal.l.b(drawable, "defaultBg");
            function1.invoke(drawable);
        }
    }

    public ToolbarBubble(Context context, View view) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(view, "anchorView");
        this.f = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.g = view;
        this.b = new CompositeDisposable();
    }

    public static final /* synthetic */ void a(ToolbarBubble toolbarBubble, Map map, int i, String str) {
        toolbarBubble.a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), i, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubble
    public /* synthetic */ void a(IconBubbleCommand iconBubbleCommand, IToolbarBubbleCallback iToolbarBubbleCallback) {
        a2((IconBubbleCommand) ZeusTransformUtils.preCheckCast(iconBubbleCommand, IconBubbleCommand.class, "com.byted.broadcast.lite"), (IToolbarBubbleCallback) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleCallback, IToolbarBubbleCallback.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ToolbarBubble.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubble$Companion;", "", "()V", "ET_ACTION_CLICK", "", "ET_ACTION_SHOW", "GIFT_BAG_BUBBLE", "isValidAnchorView", "", "view", "Landroid/view/View;", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a(View view) {
            kotlin.jvm.internal.l.d(view, "view");
            return (view.getParent() == null || view.getApplicationWindowToken() == null) ? false : true;
        }
    }

    public String toString() {
        return "ToolbarBubble@" + com.bytedance.android.live.core.utils.ad.a(this) + "(anchorView=" + this.g + ')';
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(IconBubbleCommand iconBubbleCommand, IToolbarBubbleCallback iToolbarBubbleCallback) {
        IToolbarBubbleCallback iToolbarBubbleCallback2 = (IToolbarBubbleCallback) ZeusTransformUtils.wrapperContextForParams(iToolbarBubbleCallback, IToolbarBubbleCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iconBubbleCommand, IHostShare.ShareType.COMMAND);
        kotlin.jvm.internal.l.d(iToolbarBubbleCallback2, "callback");
        this.c = iToolbarBubbleCallback2;
        if (!a.a(this.g)) {
            a();
            return;
        }
        long duration = iconBubbleCommand.getDuration();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(this.f), ZeusTransformUtils.mapRes(R.layout.ttlive_view_toolbar_bubble, "layout", "ttlive_view_toolbar_bubble"), (ViewGroup) null, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_bag_bubble_tv, "id", "gift_bag_bubble_tv")), TextView.class, "com.byted.broadcast.lite");
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_bag_bubble_arrow, "id", "gift_bag_bubble_arrow")), ImageView.class, "com.byted.broadcast.lite");
        View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.gift_icon_click_view, "id", "gift_icon_click_view"));
        w.b bVar = new w.b();
        bVar.a = 0;
        w.b bVar2 = new w.b();
        bVar2.a = 0;
        Function1 function1 = (Function1) ZeusTransformUtils.preCheckCast(new d(this, textView, bVar, bVar2, iconBubbleCommand, imageView, findViewById, iToolbarBubbleCallback2, inflate, duration), Function1.class, "com.byted.broadcast.lite");
        Function0 function0 = (Function0) ZeusTransformUtils.preCheckCast(new e(this, bVar, bVar2, function1), Function0.class, "com.byted.broadcast.lite");
        ImageModel f = iconBubbleCommand.getF();
        if (f != null && glide.isValid()) {
            com.bytedance.android.livesdk.chatroom.utils.l.a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), iconBubbleCommand.getF(), com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), (l.a) ZeusTransformUtils.preCheckCast(new c(this, function1, function0), l.a.class, "com.byted.broadcast.lite"));
        } else {
            function0.invoke();
        }
    }

    /* compiled from: ToolbarBubble.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubble$show$1", "Lcom/bytedance/android/livesdk/chatroom/utils/LiveImageUtils$LoadNinePatchCallBack;", "onFail", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onNewResult", "bitmap", "Landroid/graphics/Bitmap;", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements l.a {
        final /* synthetic */ ToolbarBubble a;
        final /* synthetic */ Function1 b;
        final /* synthetic */ Function0 c;

        c(ToolbarBubble toolbarBubble, Function1 function1, Function0 function0) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = toolbarBubble;
            this.b = function12;
            this.c = function02;
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.l.a
        public void a(Exception exc) {
            this.a.a();
        }

        @Override // com.bytedance.android.livesdk.chatroom.utils.l.a
        public void a(Bitmap bitmap) {
            DisplayMetrics displayMetrics;
            kotlin.jvm.internal.l.d(bitmap, "bitmap");
            Resources resources = com.bytedance.android.live.core.utils.an.getResources();
            NinePatchDrawable a = com.bytedance.android.livesdk.chatroom.utils.l.a(bitmap, (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density / 3.0f);
            if (a != null) {
                this.b.invoke(a);
            } else {
                this.c.invoke();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarBubble
    public void a() {
        com.bytedance.android.livesdk.popup.c cVar = this.d;
        if (cVar != null) {
            cVar.j();
        }
        this.d = (com.bytedance.android.livesdk.popup.c) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.popup.c.class, "com.byted.broadcast.lite");
        IToolbarBubbleCallback iToolbarBubbleCallback = this.c;
        if (iToolbarBubbleCallback != null) {
            iToolbarBubbleCallback.b();
        }
        this.b.dispose();
    }

    private final void a(Map<String, String> map, int i, String str) {
        String str2;
        com.bytedance.android.live.base.model.user.m userHonor;
        com.bytedance.live.datacontext.IMutableNonNull<User> b2;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        RoomContext a2 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        String str3 = null;
        User user = (a2 == null || (b2 = a2.b()) == null) ? null : (User) ZeusTransformUtils.preCheckCast(b2.a(), User.class, "com.byted.broadcast.lite");
        kotlin.n[] nVarArr = new kotlin.n[5];
        nVarArr[0] = kotlin.t.a("user_id", String.valueOf(user != null ? user.getId() : null));
        nVarArr[1] = kotlin.t.a("privilege_level", String.valueOf((user == null || (userHonor = user.getUserHonor()) == null) ? null : Integer.valueOf(userHonor.f())));
        nVarArr[2] = kotlin.t.a("location_from", "gift");
        nVarArr[3] = kotlin.t.a("privilege_from", String.valueOf(i));
        nVarArr[4] = kotlin.t.a("bubble_show_times", String.valueOf(this.e));
        Map b3 = kotlin.collections.ak.b(nVarArr);
        if (map2 != null) {
            Iterator it = map2.entrySet().iterator();
            while (true) {
                str2 = "";
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                Object key = entry.getKey();
                String str4 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
                if (str4 != null) {
                    str2 = str4;
                }
                b3.put(key, str2);
            }
            String str5 = (String) ZeusTransformUtils.preCheckCast(map2.get("message_type"), String.class, "com.byted.broadcast.lite");
            if (str5 == null) {
                str5 = "";
            }
            b3.put("content", str5);
            if (i == 3) {
                String str6 = (String) ZeusTransformUtils.preCheckCast(map2.get("bubble_info"), String.class, "com.byted.broadcast.lite");
                b3.put("bubble_info", str6 != null ? str6 : "");
            }
        }
        int hashCode = str.hashCode();
        if (hashCode == 3529469) {
            if (str.equals("show")) {
                str3 = "livesdk_room_bubble_show";
            }
        } else if (hashCode == 94750088 && str.equals("click")) {
            str3 = "livesdk_room_bubble_click";
        }
        if (str3 != null) {
            com.bytedance.android.livesdk.log.h.a().a(str3, b3, new Object[]{Room.class, com.bytedance.android.livesdk.log.model.s.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        long j;
        kotlin.n nVar;
        Integer num;
        Long l;
        com.bytedance.live.datacontext.IMutableNonNull<User> b2;
        User user;
        com.bytedance.android.livesdk.ao.c<Map<String, kotlin.n<Long, Integer>>> cVar = com.bytedance.android.livesdk.ao.b.fW;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.TOOLBAR_BUBBLE_SHOW_TIMES");
        Map<String, kotlin.n<Long, Integer>> map = (Map) ZeusTransformUtils.preCheckCast(cVar.getValue(), Map.class, "com.byted.broadcast.lite");
        RoomContext a2 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        String str = String.valueOf((a2 == null || (b2 = a2.b()) == null || (user = (User) ZeusTransformUtils.preCheckCast(b2.a(), User.class, "com.byted.broadcast.lite")) == null) ? null : user.getId()) + '&' + i;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Type type = new b().getType();
        long j2 = -1;
        if (map.containsKey(str)) {
            if (ZeusTransformUtils.instanceOf(map.get(str), kotlin.n.class)) {
                kotlin.n<Long, Integer> nVar2 = map.get(str);
                if (nVar2 == null) {
                    throw new kotlin.u("null cannot be cast to non-null type kotlin.Pair<kotlin.Long, kotlin.Int>");
                }
                nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(nVar2, kotlin.n.class, "com.byted.broadcast.lite");
            } else {
                Object fromJson = GsonHelper.get().fromJson(String.valueOf(map.get(str)), type);
                kotlin.jvm.internal.l.b(fromJson, "GsonHelper.get().fromJso…ey].toString(), pairType)");
                nVar = (kotlin.n) ZeusTransformUtils.preCheckCast(fromJson, kotlin.n.class, "com.byted.broadcast.lite");
            }
            j = (nVar == null || (l = (Long) ZeusTransformUtils.preCheckCast(nVar.a(), Long.class, "com.byted.broadcast.lite")) == null) ? -1L : l.longValue();
            this.e = (nVar == null || (num = (Integer) ZeusTransformUtils.preCheckCast(nVar.b(), Integer.class, "com.byted.broadcast.lite")) == null) ? 0 : num.intValue();
        } else {
            j = -1;
        }
        SettingKey<List<ToolbarTipConfig>> settingKey = LiveSettingKeys.LIVE_TOOLBARTIP_COUNTER_EXPIRE;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_TOOLBARTIP_COUNTER_EXPIRE");
        List list = (List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, "com.byted.broadcast.lite");
        if (list != null && list.size() > 0) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ToolbarTipConfig toolbarTipConfig = (ToolbarTipConfig) ZeusTransformUtils.preCheckCast(it.next(), ToolbarTipConfig.class, "com.byted.broadcast.lite");
                if (toolbarTipConfig.getMessageType().intValue() == i) {
                    j2 = toolbarTipConfig.getExpire().longValue();
                    break;
                }
            }
        }
        this.e = (j2 < 0 || currentTimeMillis <= j2 || j >= j2) ? 1 + this.e : 1;
        kotlin.jvm.internal.l.b(map, "map");
        map.put(str, new kotlin.n<>(Long.valueOf(currentTimeMillis), Integer.valueOf(this.e)));
        com.bytedance.android.livesdk.ao.c<Map<String, kotlin.n<Long, Integer>>> cVar2 = com.bytedance.android.livesdk.ao.b.fW;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.TOOLBAR_BUBBLE_SHOW_TIMES");
        cVar2.setValue(map);
    }

    /* compiled from: ToolbarBubble.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarBubble$computeShowTimes$pairType$1", "Lcom/google/gson/reflect/TypeToken;", "Lkotlin/Pair;", "", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ab$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends TypeToken<kotlin.n<? extends Long, ? extends Integer>> {
        b() {
        }
    }
}
