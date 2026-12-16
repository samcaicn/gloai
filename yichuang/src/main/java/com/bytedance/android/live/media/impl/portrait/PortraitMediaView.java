package com.bytedance.android.live.media.impl.portrait;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.media.impl.AbsMediaView;
import com.bytedance.android.live.media.impl.portrait.IIntroductionView;
import com.bytedance.android.live.media.impl.widget.count.MediaCountWidget;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PortraitMediaView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0014\u001a\u00020\bH\u0016J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/media/impl/portrait/PortraitMediaView;", "Lcom/bytedance/android/live/media/impl/AbsMediaView;", "Lcom/bytedance/android/live/media/impl/portrait/IIntroductionView$Callback;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "detailMask", "Landroid/view/View;", "isFollowMoveDownStyle", "", "mCloseView", "mediaCountWidget", "Lcom/bytedance/android/live/media/impl/widget/count/MediaCountWidget;", "mediaIntroductionWidget", "Lcom/bytedance/android/live/media/impl/portrait/MediaIntroductionWidget;", "showOnlineCount", "getLayoutId", "hideMediaIntroduction", "", "onDismiss", "onShow", "prepareWidget", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.media.impl.portrait.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PortraitMediaView extends AbsMediaView implements IIntroductionView.a {
    private MediaCountWidget a;
    private boolean b;
    private MediaIntroductionWidget c;
    private View d;
    private View e;
    private boolean f;

    /* compiled from: PortraitMediaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.media.impl.portrait.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements com.bytedance.android.live.core.utils.a.a<Room> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, "com.byted.broadcast.lite"));
        }

        public final void a(Room room) {
            boolean z = PortraitMediaView.this.b;
            l.b(room, "it");
            if (z != (!room.isHideOnlineCount())) {
                if (room.isHideOnlineCount()) {
                    g widgetManager = PortraitMediaView.this.getA();
                    if (widgetManager != null) {
                        widgetManager.b((Widget) ZeusTransformUtils.preCheckCast(PortraitMediaView.this.a, Widget.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
                g widgetManager2 = PortraitMediaView.this.getA();
                if (widgetManager2 != null) {
                }
            }
        }
    }

    public /* synthetic */ PortraitMediaView(Context context, AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PortraitMediaView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            r3 = 1
            r2.b = r3
            com.bytedance.android.live.media.impl.b.a r3 = com.bytedance.android.live.media.impl.utils.FollowMoveDownUtils.a
            boolean r3 = r3.a()
            r2.f = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.media.impl.portrait.PortraitMediaView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // com.bytedance.android.live.media.impl.portrait.IIntroductionView.a
    public void b() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.media.impl.portrait.IIntroductionView.a
    public void c() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0178, code lost:
    
        if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L64;
     */
    @Override // com.bytedance.android.live.media.impl.AbsMediaView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.media.impl.portrait.PortraitMediaView.a():void");
    }

    /* compiled from: PortraitMediaView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.media.impl.portrait.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements View.OnClickListener {
        public static final a a = new a();

        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.ak.a.a().a(new y(6));
        }
    }

    @Override // com.bytedance.android.live.media.impl.AbsMediaView
    public int getLayoutId() {
        if (!this.f) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_LAND_BOTTOM_DANMAKU_ENABLE;
            l.b(settingKey, "LiveConfigSettingKeys.LI…AND_BOTTOM_DANMAKU_ENABLE");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…TTOM_DANMAKU_ENABLE.value");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return ZeusTransformUtils.mapRes(R.layout.ttlive_portrait_media_view, "layout", "ttlive_portrait_media_view");
            }
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_portrati_media_view_with_close, "layout", "ttlive_portrati_media_view_with_close");
    }

    public final void d() {
        MediaIntroductionWidget mediaIntroductionWidget = this.c;
        if (mediaIntroductionWidget != null) {
            mediaIntroductionWidget.c();
        }
    }
}
