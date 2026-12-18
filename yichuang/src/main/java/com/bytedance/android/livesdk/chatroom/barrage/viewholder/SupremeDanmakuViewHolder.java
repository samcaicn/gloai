package com.bytedance.android.livesdk.chatroom.barrage.viewholder;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.emoji.api.a_;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.barrage.view.StrokeColorTextView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.dc;
import com.bytedance.android.livesdk.model.BarrageSettingFont;
import com.bytedance.android.livesdk.setting.PrivilegeDanmakuSettingConfig;
import com.ss.ugc.live.barrage.controller.ScrollBarrageController;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: SupremeBarrageViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u001e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000fJ\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/SupremeDanmakuViewHolder;", "", "mContainerView", "Lcom/ss/ugc/live/barrage/view/BarrageLayout;", "scrollBarrageController", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController;", "itemView", "Landroid/view/View;", "mContext", "Landroid/content/Context;", "isPortrait", "", "speed", "Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;", "danmakuSettingConfig", "Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;", "(Lcom/ss/ugc/live/barrage/view/BarrageLayout;Lcom/ss/ugc/live/barrage/controller/ScrollBarrageController;Landroid/view/View;Landroid/content/Context;ZLcom/ss/ugc/live/barrage/controller/ScrollBarrageController$SpeedStrategy;Lcom/bytedance/android/livesdk/setting/PrivilegeDanmakuSettingConfig;)V", "attachTv1_1", "Lcom/bytedance/android/livesdk/chatroom/barrage/view/StrokeColorTextView;", "attachTv1_2", "attachTv1_3", "attachTv1_4", "attachTv2_1", "attachTv2_2", "attachTv2_3", "attachTv3_1", "attachTv3_2", "attachTv3_3", "attachTv3_4", "barrage", "Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/SupremeBarrage;", "getBarrage", "()Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/SupremeBarrage;", "setBarrage", "(Lcom/bytedance/android/livesdk/chatroom/barrage/viewholder/SupremeBarrage;)V", "firstLine", "Landroid/widget/LinearLayout;", "ids", "", "[Lcom/bytedance/android/livesdk/chatroom/barrage/view/StrokeColorTextView;", "mainArea", "thirdLine", "bindView", "", "privilegeScreenChatMessage", "Lcom/bytedance/android/livesdk/message/model/PrivilegeScreenChatMessage;", "config", "getRealLen", "", "text", "", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.barrage.d.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SupremeDanmakuViewHolder {
    private SupremeBarrage a;
    private final StrokeColorTextView b;
    private final StrokeColorTextView c;
    private final StrokeColorTextView d;
    private final StrokeColorTextView e;
    private final StrokeColorTextView f;
    private final StrokeColorTextView g;
    private final StrokeColorTextView h;
    private final StrokeColorTextView i;
    private final StrokeColorTextView j;
    private final StrokeColorTextView k;
    private final StrokeColorTextView l;
    private final LinearLayout m;
    private final LinearLayout n;
    private final LinearLayout o;
    private final StrokeColorTextView[] p;
    private final BarrageLayout q;
    private final d r;
    private final View s;
    private final Context t;
    private final boolean u;
    private final d.h v;
    private PrivilegeDanmakuSettingConfig w;

    public SupremeDanmakuViewHolder(BarrageLayout barrageLayout, d dVar, View view, Context context, boolean z, d.h hVar, PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        d.h hVar2 = (d.h) ZeusTransformUtils.wrapperContextForParams(hVar, d.h.class, "com.byted.broadcast.lite");
        l.d(barrageLayout, "mContainerView");
        l.d(dVar, "scrollBarrageController");
        l.d(view, "itemView");
        l.d(context2, "mContext");
        l.d(hVar2, "speed");
        l.d(privilegeDanmakuSettingConfig, "danmakuSettingConfig");
        this.q = barrageLayout;
        this.r = dVar;
        this.s = view;
        this.t = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.u = z;
        this.v = hVar2;
        this.w = privilegeDanmakuSettingConfig;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_1_1, "id", "supreme_attach_1_1"));
        l.b(findViewById, "itemView.findViewById(R.id.supreme_attach_1_1)");
        StrokeColorTextView strokeColorTextView = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.b = strokeColorTextView;
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_1_2, "id", "supreme_attach_1_2"));
        l.b(findViewById2, "itemView.findViewById(R.id.supreme_attach_1_2)");
        StrokeColorTextView strokeColorTextView2 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById2, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.c = strokeColorTextView2;
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_1_3, "id", "supreme_attach_1_3"));
        l.b(findViewById3, "itemView.findViewById(R.id.supreme_attach_1_3)");
        StrokeColorTextView strokeColorTextView3 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById3, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.d = strokeColorTextView3;
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_1_4, "id", "supreme_attach_1_4"));
        l.b(findViewById4, "itemView.findViewById(R.id.supreme_attach_1_4)");
        StrokeColorTextView strokeColorTextView4 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById4, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.e = strokeColorTextView4;
        View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_2_1, "id", "supreme_attach_2_1"));
        l.b(findViewById5, "itemView.findViewById(R.id.supreme_attach_2_1)");
        StrokeColorTextView strokeColorTextView5 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById5, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.f = strokeColorTextView5;
        View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_2_2, "id", "supreme_attach_2_2"));
        l.b(findViewById6, "itemView.findViewById(R.id.supreme_attach_2_2)");
        StrokeColorTextView strokeColorTextView6 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById6, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.g = strokeColorTextView6;
        View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_2_3, "id", "supreme_attach_2_3"));
        l.b(findViewById7, "itemView.findViewById(R.id.supreme_attach_2_3)");
        StrokeColorTextView strokeColorTextView7 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById7, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.h = strokeColorTextView7;
        View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_3_1, "id", "supreme_attach_3_1"));
        l.b(findViewById8, "itemView.findViewById(R.id.supreme_attach_3_1)");
        StrokeColorTextView strokeColorTextView8 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById8, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.i = strokeColorTextView8;
        View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_3_2, "id", "supreme_attach_3_2"));
        l.b(findViewById9, "itemView.findViewById(R.id.supreme_attach_3_2)");
        StrokeColorTextView strokeColorTextView9 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById9, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.j = strokeColorTextView9;
        View findViewById10 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_3_3, "id", "supreme_attach_3_3"));
        l.b(findViewById10, "itemView.findViewById(R.id.supreme_attach_3_3)");
        StrokeColorTextView strokeColorTextView10 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById10, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.k = strokeColorTextView10;
        View findViewById11 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_attach_3_4, "id", "supreme_attach_3_4"));
        l.b(findViewById11, "itemView.findViewById(R.id.supreme_attach_3_4)");
        StrokeColorTextView strokeColorTextView11 = (StrokeColorTextView) ZeusTransformUtils.preCheckCast(findViewById11, StrokeColorTextView.class, "com.byted.broadcast.lite");
        this.l = strokeColorTextView11;
        View findViewById12 = view.findViewById(ZeusTransformUtils.mapRes(R.id.main_area, "id", "main_area"));
        l.b(findViewById12, "itemView.findViewById(R.id.main_area)");
        this.m = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById12, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById13 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_first_line, "id", "supreme_first_line"));
        l.b(findViewById13, "itemView.findViewById(R.id.supreme_first_line)");
        this.n = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById13, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById14 = view.findViewById(ZeusTransformUtils.mapRes(R.id.supreme_third_line, "id", "supreme_third_line"));
        l.b(findViewById14, "itemView.findViewById(R.id.supreme_third_line)");
        this.o = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById14, LinearLayout.class, "com.byted.broadcast.lite");
        this.p = new StrokeColorTextView[]{strokeColorTextView, strokeColorTextView2, strokeColorTextView3, strokeColorTextView4, strokeColorTextView5, strokeColorTextView6, strokeColorTextView7, strokeColorTextView8, strokeColorTextView9, strokeColorTextView10, strokeColorTextView11};
        strokeColorTextView.setAlpha(0.5f);
        strokeColorTextView3.setAlpha(0.5f);
        strokeColorTextView4.setAlpha(0.5f);
        strokeColorTextView8.setAlpha(0.8f);
        strokeColorTextView9.setAlpha(0.5f);
        strokeColorTextView10.setAlpha(0.5f);
        strokeColorTextView11.setAlpha(0.5f);
    }

    /* renamed from: a, reason: from getter */
    public final SupremeBarrage getA() {
        return this.a;
    }

    public final void a(dc dcVar, boolean z, PrivilegeDanmakuSettingConfig privilegeDanmakuSettingConfig) {
        String str;
        l.d(dcVar, "privilegeScreenChatMessage");
        l.d(privilegeDanmakuSettingConfig, "config");
        this.w = privilegeDanmakuSettingConfig;
        for (StrokeColorTextView strokeColorTextView : this.p) {
            strokeColorTextView.setTextSize(0, this.w.getA().getD());
            strokeColorTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(dcVar.b, CharSequence.class, "com.byted.broadcast.lite"));
            strokeColorTextView.setVisibility(0);
        }
        SpannableString parseEmojiWithFontSize = ((a) ZeusTransformUtils.preCheckCast(e.a(a.class), a.class, "com.byted.broadcast.lite")).parseEmojiWithFontSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(dcVar.b, CharSequence.class, "com.byted.broadcast.lite"), this.w.getA().getD(), false);
        l.b(parseEmojiWithFontSize, "ServiceManager.getServic…ontSize.toFloat(), false)");
        for (StrokeColorTextView strokeColorTextView2 : this.p) {
            strokeColorTextView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(parseEmojiWithFontSize, CharSequence.class, "com.byted.broadcast.lite"));
        }
        String str2 = dcVar.b;
        l.b(str2, "privilegeScreenChatMessage.content");
        int a = a(str2);
        if (a > 5) {
            this.e.setVisibility(8);
            this.l.setVisibility(8);
        }
        if (a > 10) {
            this.d.setVisibility(8);
            this.h.setVisibility(8);
            this.k.setVisibility(8);
        }
        if (this.w.getC() == BarrageSettingFont.SMALL) {
            ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams2.setMargins(0, an.a(4.0f), 0, an.a(5.0f));
            this.m.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        } else {
            ViewGroup.LayoutParams layoutParams3 = this.m.getLayoutParams();
            if (layoutParams3 == null) {
                throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
            layoutParams4.setMargins(0, an.a(3.0f), 0, an.a(7.0f));
            this.m.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        int i = this.w.getA().getI();
        int j = this.w.getA().getJ();
        ViewGroup.LayoutParams layoutParams5 = this.n.getLayoutParams();
        if (layoutParams5 == null) {
            throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams5, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams6.setMargins(i, 0, 0, 0);
        this.n.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams6, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        ViewGroup.LayoutParams layoutParams7 = this.o.getLayoutParams();
        if (layoutParams7 == null) {
            throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams7, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams8.setMargins(j, 0, 0, 0);
        this.o.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams8, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        for (StrokeColorTextView strokeColorTextView3 : this.p) {
            if (!z) {
                strokeColorTextView3.a(an.a(0.5f), this.w.getA().getH());
            } else {
                strokeColorTextView3.a(an.a(0.5f), this.w.getA().getG());
            }
            strokeColorTextView3.a(this.w.getA().getF(), new float[]{0.0f, 0.5f, 1.0f});
        }
        User user = dcVar.a;
        if (user == null || (str = user.getNickName()) == null) {
            str = "";
        }
        String str3 = dcVar.b;
        l.b(str3, "privilegeScreenChatMessage.content");
        this.a = new SupremeBarrage(str3, str, this.r, this.q, z, this.s, this.t, this.v, this.w);
    }

    private final int a(String str) {
        List parseEmojiIndexList = ((a) ZeusTransformUtils.preCheckCast(e.a(a.class), a.class, "com.byted.broadcast.lite")).parseEmojiIndexList((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        Iterator it = parseEmojiIndexList.iterator();
        int i = 0;
        while (it.hasNext()) {
            com.bytedance.android.live.emoji.api.b.a aVar = (com.bytedance.android.live.emoji.api.b.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.emoji.api.b.a.class, "com.byted.broadcast.lite");
            l.b(aVar, "index");
            i += aVar.c() - aVar.b();
        }
        return parseEmojiIndexList.size() + (str.length() - i);
    }
}
