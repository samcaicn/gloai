package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.g_.a_.t;
import com.bytedance.android.livesdk.chatroom.g_.a_.z;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.an;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: PKActivityBarViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0006H\u0002J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0006R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/viewholder/PKActivityBarViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "currentCount", "", "getCurrentCount", "()J", "setCurrentCount", "(J)V", "mTipBar", "Lcom/bytedance/android/livesdk/chatroom/interact/model/TipBar;", "getMTipBar", "()Lcom/bytedance/android/livesdk/chatroom/interact/model/TipBar;", "setMTipBar", "(Lcom/bytedance/android/livesdk/chatroom/interact/model/TipBar;)V", "bind", "", "tipBar", "formatLiveDuration", "", "millisecond", "updateCount", "countDown", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PKActivityBarViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private z f5157a;

    /* renamed from: b, reason: collision with root package name */
    private long f5158b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PKActivityBarViewHolder(View view) {
        super(view);
        l.d(view, "view");
        this.f5158b = -1L;
    }

    public final void a(z zVar) {
        l.d(zVar, "tipBar");
        h.a().a("livesdk_pk_entrance_show", new Object[]{Room.class});
        this.f5157a = zVar;
        if (zVar.c == null) {
            View view = this.itemView;
            l.b(view, "itemView");
            UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.arrow, "id", "arrow")), HSImageView.class, "com.byted.broadcast.lite"), 8);
            View view2 = this.itemView;
            l.b(view2, "itemView");
            UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.tvTips, "id", "tvTips")), TextView.class, "com.byted.broadcast.lite"), 8);
        } else {
            t tVar = zVar.c;
            if ((tVar != null ? tVar.b : null) == null) {
                View view3 = this.itemView;
                l.b(view3, "itemView");
                UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.arrow, "id", "arrow")), HSImageView.class, "com.byted.broadcast.lite"), 8);
            } else {
                View view4 = this.itemView;
                l.b(view4, "itemView");
                UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.arrow, "id", "arrow")), HSImageView.class, "com.byted.broadcast.lite"), 0);
                View view5 = this.itemView;
                l.b(view5, "itemView");
                com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.arrow, "id", "arrow")), HSImageView.class, "com.byted.broadcast.lite"), zVar.c.b);
            }
            if ((tVar != null ? tVar.a : null) == null) {
                View view6 = this.itemView;
                l.b(view6, "itemView");
                UIUtils.setViewVisibility((HSImageView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.arrow, "id", "arrow")), HSImageView.class, "com.byted.broadcast.lite"), 8);
            } else {
                View view7 = this.itemView;
                l.b(view7, "itemView");
                UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.tvTips, "id", "tvTips")), TextView.class, "com.byted.broadcast.lite"), 0);
                View view8 = this.itemView;
                l.b(view8, "itemView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.tvTips, "id", "tvTips")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "itemView.tvTips");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(tVar != null ? tVar.a : null, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        if (zVar.b <= 0) {
            View view9 = this.itemView;
            l.b(view9, "itemView");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view9.findViewById(ZeusTransformUtils.mapRes(R.id.tvTitle, "id", "tvTitle")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "itemView.tvTitle");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(zVar.a, CharSequence.class, "com.byted.broadcast.lite"));
        } else if (this.f5158b > 0) {
            View view10 = this.itemView;
            l.b(view10, "itemView");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view10.findViewById(ZeusTransformUtils.mapRes(R.id.tvTitle, "id", "tvTitle")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "itemView.tvTitle");
            String str = zVar.a;
            l.b(str, "tipBar.infoContent");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(n.a(str, "{0}", b(this.f5158b * 1000), false, 4, (Object) null), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            View view11 = this.itemView;
            l.b(view11, "itemView");
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view11.findViewById(ZeusTransformUtils.mapRes(R.id.tvTitle, "id", "tvTitle")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "itemView.tvTitle");
            String str2 = zVar.a;
            l.b(str2, "tipBar.infoContent");
            textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(n.a(str2, "{0}", b(zVar.b * 1000), false, 4, (Object) null), CharSequence.class, "com.byted.broadcast.lite"));
        }
        this.itemView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(zVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (zVar.e > 0) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_SKIN_PACKAGE");
            Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
            an anVar = map != null ? (an) ZeusTransformUtils.preCheckCast(map.get(Long.valueOf(zVar.e)), an.class, "com.byted.broadcast.lite") : null;
            String str3 = anVar != null ? anVar.x : null;
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"))) {
                try {
                    View view12 = this.itemView;
                    l.b(view12, "itemView");
                    ((TextView) ZeusTransformUtils.preCheckCast(view12.findViewById(ZeusTransformUtils.mapRes(R.id.tvTips, "id", "tvTips")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor(str3));
                    View view13 = this.itemView;
                    l.b(view13, "itemView");
                    ((TextView) ZeusTransformUtils.preCheckCast(view13.findViewById(ZeusTransformUtils.mapRes(R.id.tvTitle, "id", "tvTitle")), TextView.class, "com.byted.broadcast.lite")).setTextColor(Color.parseColor(str3));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            String str4 = anVar != null ? anVar.w : null;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            View view14 = this.itemView;
            l.b(view14, "itemView");
            com.bytedance.android.livesdk.chatroom.utils.l.a((HSImageView) ZeusTransformUtils.preCheckCast(view14.findViewById(ZeusTransformUtils.mapRes(R.id.ivBg, "id", "ivBg")), HSImageView.class, "com.byted.broadcast.lite"), str4);
        }
    }

    /* compiled from: PKActivityBarViewHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.i.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z f5160b;

        a(z zVar) {
            this.f5160b = zVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            h.a().a("livesdk_pk_entrance_click", new Object[]{Room.class});
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                View view2 = PKActivityBarViewHolder.this.itemView;
                l.b(view2, "itemView");
                liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Uri.parse(this.f5160b.d));
            }
        }
    }

    public final void a(long j) {
        String str;
        this.f5158b = j;
        View view = this.itemView;
        l.b(view, "itemView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.tvTitle, "id", "tvTitle")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "itemView.tvTitle");
        z zVar = this.f5157a;
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast((zVar == null || (str = zVar.a) == null) ? null : n.a(str, "{0}", b(j * 1000), false, 4, (Object) null), CharSequence.class, "com.byted.broadcast.lite"));
    }

    private final String b(long j) {
        long j2 = 3600000;
        long j3 = j / j2;
        long j4 = 60000;
        long j5 = (j % j2) / j4;
        long j6 = (j % j4) / 1000;
        if (j3 > 0) {
            kotlin.jvm.internal.z zVar = kotlin.jvm.internal.z.a;
            Locale locale = Locale.CHINA;
            l.b(locale, "Locale.CHINA");
            String format = String.format(locale, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j3), Long.valueOf(j5), Long.valueOf(j6)}, 3));
            l.c(format, "java.lang.String.format(locale, format, *args)");
            return format;
        }
        kotlin.jvm.internal.z zVar2 = kotlin.jvm.internal.z.a;
        Locale locale2 = Locale.CHINA;
        l.b(locale2, "Locale.CHINA");
        String format2 = String.format(locale2, "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5), Long.valueOf(j6)}, 2));
        l.c(format2, "java.lang.String.format(locale, format, *args)");
        return format2;
    }
}
