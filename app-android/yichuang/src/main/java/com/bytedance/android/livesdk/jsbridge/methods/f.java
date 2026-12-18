package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ClipboardMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f implements com.bytedance.ies.web.a.d {
    private Context a;

    public f(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public void call(com.bytedance.ies.web.a.h hVar, JSONObject jSONObject) throws Exception {
        final String optString = hVar.d != null ? hVar.d.optString("content") : null;
        if ("live_room".equals(hVar.d != null ? hVar.d.optString("type") : null)) {
            Map<String, String> a = a(hVar.d != null ? hVar.d.optJSONObject("url_extra") : null);
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            if (currentRoom == null || currentRoom.getShareUrl() == null) {
                return;
            }
            Uri.Builder buildUpon = Uri.parse(currentRoom.getShareUrl()).buildUpon();
            if (a != null) {
                Iterator<Map.Entry<String, String>> it = a.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    buildUpon.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
            }
            buildUpon.appendQueryParameter("share_ht_uid", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).share().a(buildUpon.toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$f$PC51iT3w_a6hGTQ-gbppLQoUuTI
                public final void accept(Object obj) {
                    glide.this.a(optString, (String) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$f$DQG59H4_AtiXL1d8_-DjRQOB-SY
                public final void accept(Object obj) {
                    com.bytedance.android.live.core.b_.a.b("ClipboardMethod", (Throwable) obj);
                }
            });
            return;
        }
        Context context = this.a;
        int i = 0;
        if (context != null) {
            ClipboardCompat.setText(context, "", optString);
            i = 1;
        }
        jSONObject.put("code", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, String str2) throws Exception {
        a(this.a, str2, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0012, code lost:
    
        if (r5.isEmpty() != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.content.Context r3, java.lang.String r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "string"
            if (r5 == 0) goto L14
            boolean r1 = r5.isEmpty()     // Catch: java.lang.Exception -> L3e
            if (r1 == 0) goto L20
        L14:
            int r5 = com.byted.broadcast.lite.R.string.ttlive_copy_url_text     // Catch: java.lang.Exception -> L3e
            java.lang.String r1 = "ttlive_copy_url_text"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)     // Catch: java.lang.Exception -> L3e
            java.lang.String r5 = r3.getString(r5)     // Catch: java.lang.Exception -> L3e
        L20:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3e
            r3.<init>()     // Catch: java.lang.Exception -> L3e
            r3.append(r5)     // Catch: java.lang.Exception -> L3e
            r3.append(r4)     // Catch: java.lang.Exception -> L3e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L3e
            com.bytedance.android.live.core.utils.g.a(r3)     // Catch: java.lang.Exception -> L3e
            int r3 = com.byted.broadcast.lite.R.string.ttlive_already_copy_to_clipboard     // Catch: java.lang.Exception -> L3e
            java.lang.String r4 = "ttlive_already_copy_to_clipboard"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r0, r4)     // Catch: java.lang.Exception -> L3e
            com.bytedance.android.live.core.utils.au.a(r3)     // Catch: java.lang.Exception -> L3e
            goto L4c
        L3e:
            r3 = move-exception
            java.lang.Class<com.bytedance.android.livesdk.jsbridge.methods.f> r4 = com.bytedance.android.livesdk.jsbridge.methods.f.class
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r3 = r3.getMessage()
            com.bytedance.common.utility.Logger.e(r4, r3)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.jsbridge.methods.f.a(android.content.Context, java.lang.String, java.lang.String):void");
    }

    private Map<String, String> a(JSONObject jSONObject) throws Exception {
        HashMap hashMap = new HashMap();
        if (jSONObject == null) {
            return hashMap;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            Object obj = jSONObject.get(str);
            if (ZeusTransformUtils.instanceOf(obj, Boolean.class) || ZeusTransformUtils.instanceOf(obj, Byte.class) || ZeusTransformUtils.instanceOf(obj, Character.class) || ZeusTransformUtils.instanceOf(obj, Double.class) || ZeusTransformUtils.instanceOf(obj, Float.class) || ZeusTransformUtils.instanceOf(obj, Integer.class) || ZeusTransformUtils.instanceOf(obj, Long.class) || ZeusTransformUtils.instanceOf(obj, Short.class) || ZeusTransformUtils.instanceOf(obj, String.class)) {
                hashMap.put(str, String.valueOf(obj));
            }
        }
        return hashMap;
    }
}
