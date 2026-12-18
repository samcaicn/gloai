package com.bytedance.android.live.media.impl.widget.count;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;

/* compiled from: MediaCountWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u001f\u0010\u0012\u001a\u00020\u00132\u0010\u0010\u0014\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00132\u0010\u0010\u0014\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\u0017J\b\u0010\u0019\u001a\u00020\u0013H\u0016J \u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/media/impl/widget/count/MediaCountWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/live/media/impl/widget/count/IMediaCountView;", "()V", "contentViewMinWidth", "", "count", "", "countSuffix", "", "countView", "Landroid/widget/TextView;", "horizontalContentTextSize", "", "mWatchUserPresenter", "Lcom/bytedance/android/livesdk/chatroom/presenter/WidgetPresenter;", "portraitContentTextSize", "getLayoutId", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "updateOnlineInfo", "userCount", "totalUserStr", "exactTotalUserString", "livemedia-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MediaCountWidget extends LiveRecyclableWidget implements IMediaCountView {
    private TextView a;
    private n<IMediaCountView> b;
    private long c = -1;
    private String d = "";
    private final int e = an.a(76.0f);
    private final float f = 12.0f;
    private final float g = 11.0f;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public void a(Object[] objArr) {
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_count, "id", "media_count")), TextView.class, "com.byted.broadcast.lite");
        this.b = (n) ZeusTransformUtils.preCheckCast(new MediaCountPresenter(), n.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(Object[] objArr) {
        String str;
        String str2;
        this.c = 0L;
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, "com.byted.broadcast.lite")) && room != null && room.getStats() != null) {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.getStats().totalUserDesp, CharSequence.class, "com.byted.broadcast.lite"))) {
                str2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_media_default_count_suffix, "string", "ttlive_media_default_count_suffix"));
                l.b(str2, "ResUtil.getString(R.stri…dia_default_count_suffix)");
            } else {
                str2 = room.getStats().totalUserDesp;
                l.b(str2, "room.stats.totalUserDesp");
            }
            this.d = str2;
        }
        n<IMediaCountView> nVar = this.b;
        if (nVar != 0) {
            if (nVar == 0) {
                l.a();
            }
            nVar.a((n<IMediaCountView>) ZeusTransformUtils.preCheckCast(this, j.class, "com.byted.broadcast.lite"));
        }
        if (room != null && room.getStats() != null) {
            RoomStats stats = room.getStats();
            if (stats == null || (str = stats.totalUserStr) == null) {
                str = "";
            }
            l.b(room.getStats(), "room.stats");
            a(r8.getTotalUser(), str, str);
        }
        if (!w()) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setMinimumWidth(this.e);
            }
            TextView textView2 = this.a;
            if (textView2 != null) {
                textView2.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.white, "color", "white")));
            }
            if (!com.bytedance.android.livesdk.utils.b.b.a()) {
                TextView textView3 = this.a;
                if (textView3 != null) {
                    textView3.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_media_count_bg_landscape_new, "drawable", "ttlive_media_count_bg_landscape_new"));
                }
                TextView textView4 = this.a;
                if (textView4 != null) {
                    textView4.setPadding((int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f), (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2.0f), (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f), (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2.0f));
                    return;
                }
                return;
            }
            an.a((View) ZeusTransformUtils.preCheckCast(this.a, View.class, "com.byted.broadcast.lite"), (Drawable) null);
            return;
        }
        TextView textView5 = this.a;
        if (textView5 != null) {
            textView5.setMinimumWidth(0);
        }
        TextView textView6 = this.a;
        if (textView6 != null) {
            textView6.setTextColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_media_portrait_color, "color", "ttlive_media_portrait_color")));
        }
        TextView textView7 = this.a;
        if (textView7 != null) {
            textView7.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_media_count_bg, "drawable", "ttlive_media_count_bg"));
        }
        TextView textView8 = this.a;
        if (textView8 != null) {
            textView8.setPadding((int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f), (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 7.0f), (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 8.0f), (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 7.0f));
        }
    }

    @Override // com.bytedance.android.live.media.impl.widget.count.IMediaCountView
    public void a(long j, String str, String str2) {
        RoomStats stats;
        l.d(str, "totalUserStr");
        l.d(str2, "exactTotalUserString");
        if (isViewValid() && j >= this.c) {
            this.c = j;
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            if (com.bytedance.android.live.core.utils.l.b(aVar, false, 1, (Object) null)) {
                str = str2;
            }
            if (room != null && (stats = room.getStats()) != null) {
                stats.setTotalUser((int) j);
                if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    stats.totalUserStr = str;
                }
            }
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                if (this.c != 0) {
                    return;
                } else {
                    str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                }
            }
            TextView textView = this.a;
            if (textView != null) {
                z zVar = z.a;
                String format = String.format("%s%s", Arrays.copyOf(new Object[]{str, this.d}, 2));
                l.c(format, "java.lang.String.format(format, *args)");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(format, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public void a_() {
        n<IMediaCountView> nVar = this.b;
        if (nVar != null) {
            if (nVar == null) {
                l.a();
            }
            nVar.detachView();
        }
        this.c = 0L;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_media_count_widget, "layout", "ttlive_media_count_widget");
    }
}
