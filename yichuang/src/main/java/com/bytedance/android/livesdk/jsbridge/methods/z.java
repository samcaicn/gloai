package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.publish.PublishVideoAPI;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.jsbridge.methods.dto.Anchor;
import com.bytedance.android.livesdk.jsbridge.methods.z;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PublishVideoMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class z extends com.bytedance.ies.web.jsbridge2.e<a, Object> {
    private WeakReference<Context> a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public z a(Context context) {
        this.a = new WeakReference<>((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        return this;
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        if (aVar.a()) {
            a(aVar, IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        } else {
            a(aVar, "3");
        }
    }

    private void a(final a aVar, String str) {
        if (str.equals("3")) {
            aVar.l = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        ((PublishVideoAPI) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PublishVideoAPI.class), PublishVideoAPI.class, "com.byted.broadcast.lite")).publish(aVar.f, str, aVar.l).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$z$qiTdJf6fkSLQ4aLdFT-Yp3Hx9jg
            public final void accept(Object obj) {
                z.a(z.a.this, (com.bytedance.android.live.broadcast.api.publish.a) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$z$591_P-NpwAMhD0GNe5MYNzE6yBM
            public final void accept(Object obj) {
                z.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(a aVar, com.bytedance.android.live.broadcast.api.publish.a aVar2) throws Exception {
        if (aVar2 == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", aVar2.a() ? 1 : 0);
            jSONObject.put("type", aVar.d);
            jSONObject.put("status", aVar2.a() ? "success" : "fail");
            jSONObject.put("live_id", aVar.f);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).sendEventToAllJsBridges("H5_publishVideoStatusChange", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PublishVideoMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("videoId")
        String a;

        @SerializedName("video_url")
        String b;

        @SerializedName(IHostAction.BUNDLE_TITLE)
        String c;

        @SerializedName("type")
        String d;

        @SerializedName("video_thum_url")
        String e;

        @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
        String f;

        @SerializedName("room_time")
        String g;

        @SerializedName("shoot_way")
        String h;

        @SerializedName("duration")
        long i;

        @SerializedName("start_time")
        long j;

        @SerializedName("end_time")
        long k;

        @SerializedName("fragment_id")
        String l;

        @SerializedName("shopping_extras")
        Anchor m;

        a() {
        }

        public boolean a() {
            return !TextUtils.isEmpty(this.d) && this.d.equals("highlight");
        }
    }
}
