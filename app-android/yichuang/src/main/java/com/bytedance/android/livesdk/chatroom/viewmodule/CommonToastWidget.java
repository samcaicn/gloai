package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.widget.CommonToastLayout;
import com.bytedance.android.livesdk.message.model.y;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class CommonToastWidget extends LiveWidget {
    private CommonToastLayout.a a = new CommonToastLayout.a() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$CommonToastWidget$DCGRKFs-5dB5dITK7Ek7JBr9n4k
        @Override // com.bytedance.android.livesdk.chatroom.widget.CommonToastLayout.a
        public final void onDetach(CommonToastLayout commonToastLayout) {
            CommonToastWidget.a(commonToastLayout);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(CommonToastLayout commonToastLayout) {
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
    }

    public void a(y yVar) {
        GradientDrawable gradientDrawable;
        int i;
        int a;
        Text text = yVar.getBaseMessage().displayText;
        if (text == null) {
            com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            return;
        }
        if (yVar.d == null) {
            yVar.d = "#ff9d5c";
        }
        if (yVar.e == null) {
            yVar.e = "#ff5c67";
        }
        if (yVar.f == null) {
            yVar.f = "#ffffff";
        }
        CommonToastLayout commonToastLayout = (CommonToastLayout) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.inflate(LayoutInflater.from(this.context), ZeusTransformUtils.mapRes(R.layout.ttlive_view_common_toast, "layout", "ttlive_view_common_toast"), (ViewGroup) null, "com.byted.broadcast.lite"), CommonToastLayout.class, "com.byted.broadcast.lite");
        commonToastLayout.setOnDetachListener(this.a);
        LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(commonToastLayout.findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), LinearLayout.class, "com.byted.broadcast.lite");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(commonToastLayout.findViewById(ZeusTransformUtils.mapRes(R.id.tv_content, "id", "tv_content")), TextView.class, "com.byted.broadcast.lite");
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(commonToastLayout.findViewById(ZeusTransformUtils.mapRes(R.id.iv_top, "id", "iv_top")), HSImageView.class, "com.byted.broadcast.lite");
        int parseColor = Color.parseColor("#ff9d5c");
        int parseColor2 = Color.parseColor("#ff5c67");
        try {
            String a2 = a(yVar.d);
            String a3 = a(yVar.e);
            parseColor = Color.parseColor(a2);
            parseColor2 = Color.parseColor(a3);
        } catch (Exception e) {
            com.bytedance.android.live.core.b_.a.a(6, "CommonToastWidget", e.getStackTrace());
        }
        int[] iArr = {parseColor, parseColor2};
        if (com.bytedance.android.live.uikit.c.b.a(this.context)) {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, iArr);
        } else {
            gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
        }
        gradientDrawable.setCornerRadius(an.a(8.0f));
        linearLayout.setBackgroundDrawable(gradientDrawable);
        if (yVar.h != null) {
            hSImageView.setVisibility(0);
            if (yVar.i > 0 && yVar.j > 0) {
                ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                layoutParams.width = yVar.i;
                layoutParams.height = yVar.j;
                hSImageView.requestLayout();
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) hSImageView, yVar.h, hSImageView.getWidth(), hSImageView.getHeight());
            } else {
                com.bytedance.android.livesdk.chatroom.utils.l.a((ImageView) hSImageView, yVar.h);
            }
        } else {
            hSImageView.setVisibility(8);
        }
        textView.setText(com.bytedance.android.livesdk.chatroom.textmessage.e.a(text.getDefaultPattern(), text));
        int i2 = yVar.g;
        if (i2 == 0) {
            i = 48;
            a = an.a(72.0f);
        } else if (i2 != 2) {
            i = 17;
            a = 0;
        } else {
            i = 80;
            a = an.a(64.0f);
        }
        if (yVar.k) {
            final com.bytedance.android.livesdk.widget.j b = new j.a(this.context).a(commonToastLayout).b();
            if (yVar.c > 0) {
                ((ac) ZeusTransformUtils.preCheckCast(Single.timer(yVar.c, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(autoDispose()), ac.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$CommonToastWidget$dEPfmN8fIFTFxiucJdsHWN9K-CY
                    public final void accept(Object obj) {
                        b.dismiss();
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$CommonToastWidget$NjSZID3Var9w5Qzo8bMbPAWEymg
                    public final void accept(Object obj) {
                        com.bytedance.android.live.core.b_.a.b("CommonToastWidget", (Throwable) obj);
                    }
                });
                return;
            }
            return;
        }
        Toast toast = new Toast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.context.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        toast.setView(commonToastLayout);
        toast.setGravity(i, 0, a);
        toast.setDuration(yVar.c > 0 ? yVar.c : 0);
        toast.show();
    }

    private String a(String str) {
        if (str.length() != 9) {
            return str;
        }
        return "#" + str.substring(7, 9) + str.substring(1, 7);
    }
}
