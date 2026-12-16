package com.bytedance.android.live.liveinteract.interact.audience.c;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.widget.c;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractAudienceAlertFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private Room f5453a;

    /* renamed from: b, reason: collision with root package name */
    private View f5454b;

    public a(Context context, Room room) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.f5453a = room;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InteractAudienceAnchorLog.f5395a.a();
        switch (((Integer) ZeusTransformUtils.preCheckCast(b.gh.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            case 20:
                this.f5454b = findViewById(ZeusTransformUtils.mapRes(R.id.follow_state, "id", "follow_state"));
                break;
            case 21:
                this.f5454b = findViewById(ZeusTransformUtils.mapRes(R.id.fans_club_state, "id", "fans_club_state"));
                break;
            case 22:
                this.f5454b = findViewById(ZeusTransformUtils.mapRes(R.id.fans_state, "id", "fans_state"));
                break;
            case 23:
                this.f5454b = findViewById(ZeusTransformUtils.mapRes(R.id.all_state, "id", "all_state"));
                break;
            default:
                this.f5454b = findViewById(ZeusTransformUtils.mapRes(R.id.close_state, "id", "close_state"));
                break;
        }
        this.f5454b.setVisibility(0);
        a(ZeusTransformUtils.mapRes(R.id.close, "id", ILivePushWrapper.ClickTypeWrapper.CLOSE), ZeusTransformUtils.mapRes(R.id.close_state, "id", "close_state"), 2);
        a(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow"), ZeusTransformUtils.mapRes(R.id.follow_state, "id", "follow_state"), 20);
        a(ZeusTransformUtils.mapRes(R.id.fans_club, "id", "fans_club"), ZeusTransformUtils.mapRes(R.id.fans_club_state, "id", "fans_club_state"), 21);
        a(ZeusTransformUtils.mapRes(R.id.fans, "id", "fans"), ZeusTransformUtils.mapRes(R.id.fans_state, "id", "fans_state"), 22);
        a(ZeusTransformUtils.mapRes(R.id.all_alert, "id", "all_alert"), ZeusTransformUtils.mapRes(R.id.all_state, "id", "all_state"), 23);
    }

    private void a(int i, final int i2, final int i3) {
        findViewById(i).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interact.audience.c.-$$Lambda$a$1shf6ri4SrmrtvBfc56yKawxGAg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                a.this.a(i2, i3, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, int i2, View view) {
        this.f5454b.setVisibility(4);
        View findViewById = findViewById(i);
        this.f5454b = findViewById;
        findViewById.setVisibility(0);
        b.gh.setValue(Integer.valueOf(i2));
        HashMap hashMap = new HashMap();
        hashMap.put("scene", 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", 37);
            jSONObject.put("value", b.gh.getValue());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jSONArray.put(jSONObject);
        hashMap.put("incremental_update", jSONArray);
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).updateSetting(this.f5453a.getId(), hashMap).compose(j.a()).subscribe();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getWindow() != null) {
            getWindow().addFlags(2);
            getWindow().setDimAmount(0.6f);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InteractAudienceAnchorLog.f5395a.c(b());
    }

    public static String a() {
        switch (((Integer) ZeusTransformUtils.preCheckCast(b.gh.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            case 20:
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_focus, "string", "ttlive_interact_audience_focus"));
            case 21:
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_only_fans_club, "string", "ttlive_interact_audience_only_fans_club"));
            case 22:
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_only_fans, "string", "ttlive_interact_audience_only_fans"));
            case 23:
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_audience_all, "string", "ttlive_interact_audience_all"));
            default:
                return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_label_close, "string", "ttlive_label_close"));
        }
    }

    private String b() {
        switch (((Integer) ZeusTransformUtils.preCheckCast(b.gh.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            case 20:
                return "follow";
            case 21:
                return "fans_club";
            case 22:
                return "fans";
            case 23:
                return "all";
            default:
                return ILivePushWrapper.ClickTypeWrapper.CLOSE;
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_audience_alert, "layout", "ttlive_dialog_interact_audience_alert");
    }
}
