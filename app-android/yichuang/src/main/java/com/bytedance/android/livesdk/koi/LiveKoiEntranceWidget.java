package com.bytedance.android.livesdk.koi;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.koi.a;
import com.bytedance.android.livesdk.message.model.es;
import com.bytedance.android.livesdk.utils.s;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveKoiEntranceWidget extends LiveRecyclableWidget implements Observer<d>, a.InterfaceC0169a {
    private LottieAnimationView a;
    private ImageView b;
    private TextView c;
    private com.bytedance.android.live.core.widget.a d;
    private n e;
    private String f;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        this.a = (LottieAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.koi_entrance_anim, "id", "koi_entrance_anim")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.b = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.bg_koi_entrance, "id", "bg_koi_entrance")), ImageView.class, "com.byted.broadcast.lite");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.koi_indicator_status, "id", "koi_indicator_status")), TextView.class, "com.byted.broadcast.lite");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_koi_entrance, "layout", "ttlive_view_koi_entrance");
    }

    public void b(Object[] objArr) {
        a aVar = new a();
        this.e = aVar;
        aVar.a((a) this);
        UIUtils.setClickListener(true, this.contentView, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.koi.-$$Lambda$LiveKoiEntranceWidget$moBPqWKX8t8UxznbvlhJewkjZz8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveKoiEntranceWidget.this.b(view);
            }
        });
        c();
        if (this.dataCenter != null) {
            this.dataCenter.b("data_keyboard_status_douyin", this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(View view) {
        if (view == null || s.a(view.getId(), 1200L)) {
            return;
        }
        e();
    }

    private void c() {
        UIUtils.updateLayoutMargin(this.containerView, -3, (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 20), -3, -3);
    }

    public void a_() {
        com.bytedance.android.live.core.widget.a aVar = this.d;
        if (aVar != null && aVar.a()) {
            this.d.dismissAllowingStateLoss();
            this.d = null;
        }
        n nVar = this.e;
        if (nVar != null) {
            nVar.detachView();
        }
    }

    private void d() {
        boolean z = false;
        if (this.dataCenter != null && ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            z = true;
        }
        if (z || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cN.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.cN.setValue(true);
        e();
    }

    private void e() {
        if (this.context == null || e.a(m.class) == null || StringUtils.isEmpty(this.f)) {
            return;
        }
        ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).handleSchema(this.context, Uri.parse(this.f));
    }

    @Override // com.bytedance.android.livesdk.koi.a.InterfaceC0169a
    public void a(b bVar) {
        String bVar2;
        if (bVar != null) {
            UIUtils.setViewVisibility(this.contentView, 0);
            this.f = bVar.b();
            d();
            a(bVar.a());
            b(bVar.a());
        }
        if (bVar != null) {
            try {
                bVar2 = bVar.toString();
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        } else {
            bVar2 = "KoiRoomStatusResponse";
        }
        a(bVar2);
    }

    @Override // com.bytedance.android.livesdk.koi.a.InterfaceC0169a
    public void a(es esVar) {
        if (esVar != null) {
            this.f = esVar.b();
            UIUtils.setViewVisibility(this.contentView, 0);
            a(esVar.a());
            b(esVar.a());
            try {
                a(b(esVar));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public String b(es esVar) {
        if (esVar == null) {
            return "UpdateKoiRoomStatusMessage";
        }
        return "UpdateKoiRoomStatusMessage{, curRoundIndex='" + esVar.b + "', status='" + esVar.c + "', directorSchemaUrl=" + esVar.d + '}';
    }

    private void a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("content", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        f.a("ttlive_koi_indicator_status_update", 0, jSONObject);
        com.bytedance.android.live.core.b.a.e("KOI_INDICATOR_STATUS_UPDATE", str);
    }

    private void a(int i) {
        ImageView imageView;
        int i2;
        String str;
        if (this.a == null || (imageView = this.b) == null) {
            return;
        }
        if (i == 1) {
            f();
            UIUtils.setViewVisibility(this.b, 8);
            UIUtils.setViewVisibility(this.a, 0);
            return;
        }
        UIUtils.setViewVisibility(imageView, 0);
        UIUtils.setViewVisibility(this.a, 8);
        ImageView imageView2 = this.b;
        if (i == 0) {
            i2 = R.drawable.ttlive_bg_koi_indicator_before;
            str = "ttlive_bg_koi_indicator_before";
        } else {
            i2 = R.drawable.ttlive_bg_koi_indicator_finish;
            str = "ttlive_bg_koi_indicator_finish";
        }
        imageView2.setImageResource(ZeusTransformUtils.mapRes(i2, "drawable", str));
    }

    private void f() {
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("koi.json");
            this.a.setImageAssetsFolder("koiimages");
            this.a.loop(true);
            this.a.playAnimation();
        }
    }

    private void b(int i) {
        int mapRes;
        if (i == 1) {
            this.c.setText("");
            return;
        }
        if (i == 0) {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_koi_lottery_before, "string", "ttlive_koi_lottery_before");
        } else if (i == 2) {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_koi_lottery_over, "string", "ttlive_koi_lottery_over");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_koi_lottery_before, "string", "ttlive_koi_lottery_before");
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(mapRes);
        }
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a()) || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_keyboard_status_douyin")) {
            UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
        }
    }
}
