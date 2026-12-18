package com.bytedance.android.livesdk.chatroom.barrage.viewholder;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.emoji.api.a_;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.uikit.c.b;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.setting.AdminDanmakuSettingConfig;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.ss.ugc.live.barrage.barrage.ViewWrapperBarrage;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: NewAdminBarrageViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    public View a;
    public AdminDanmakuSettingConfig b;
    public StrokeTextView c;
    public ImageView d;
    public LinearLayout e;
    private g g;
    public final String f = "管理：";
    private final int h = an.b(ZeusTransformUtils.mapRes(R.color.ttlive_core_half_black, "color", "ttlive_core_half_black"));
    private final int i = an.b(ZeusTransformUtils.mapRes(R.color.ttlive_admin_stroke_color, "color", "ttlive_admin_stroke_color"));

    public f(View view, AdminDanmakuSettingConfig adminDanmakuSettingConfig) {
        this.a = view;
        this.b = adminDanmakuSettingConfig;
        this.e = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.admin_container, "id", "admin_container")), LinearLayout.class, "com.byted.broadcast.lite");
        this.c = (StrokeTextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.admin_content, "id", "admin_content")), StrokeTextView.class, "com.byted.broadcast.lite");
        this.d = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.admin_icon, "id", "admin_icon")), ImageView.class, "com.byted.broadcast.lite");
        if (!AppConstants.IS_I18N || Build.VERSION.SDK_INT < 17 || b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return;
        }
        this.c.setTextDirection(3);
    }

    public void a(AdminDanmakuSettingConfig adminDanmakuSettingConfig) {
        this.b = adminDanmakuSettingConfig;
    }

    public void a(eg egVar, boolean z, boolean z2) {
        this.c.setTextSize(0, this.b.getA().getB());
        this.c.setTypeface(Typeface.DEFAULT_BOLD);
        String c = egVar.c();
        if (z2) {
            c = " 管理：" + c + " ";
            this.e.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_barrage_admin_background, "drawable", "ttlive_barrage_admin_background")));
            this.d.setVisibility(8);
        } else {
            this.d.setVisibility(0);
            this.e.setBackground(null);
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            layoutParams.height = this.b.getA().getC();
            layoutParams.width = this.b.getA().getD();
            this.d.setLayoutParams(layoutParams);
            this.d.setImageDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_barrage_admin_icon, "drawable", "ttlive_barrage_admin_icon")));
        }
        this.c.setAlpha(this.b.getC().floatValue() / 100.0f);
        this.d.setAlpha(this.b.getC().floatValue() / 100.0f);
        this.c.setText(((a) ZeusTransformUtils.preCheckCast(e.a(a.class), a.class, "com.byted.broadcast.lite")).parseEmojiWithFontSize((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), c, this.c.getTextSize(), false));
        if (z) {
            this.c.a(3.0f, this.h);
        } else {
            this.c.a(3.0f, this.i);
        }
        this.g = new g(this.a);
    }

    public g a() {
        return this.g;
    }
}
