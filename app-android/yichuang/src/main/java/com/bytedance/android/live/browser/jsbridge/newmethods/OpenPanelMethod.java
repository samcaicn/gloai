package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.jsbridge.event.OpenAnchorLinkUserListEvent;
import com.bytedance.android.live.browser.jsbridge.event.OpenEffectPanelEvent;
import com.bytedance.android.live.browser.jsbridge.event.OpenInComeMoreEvent;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: OpenPanelMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\u001b\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0096\u0002¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenPanelMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenPanelMethod$Param;", "Lorg/json/JSONObject;", "()V", "getHighLightList", "", "", "ext", "Lcom/google/gson/JsonObject;", "invoke", "param", "callcontext", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "Companion", "Param", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.at, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OpenPanelMethod extends com.bytedance.ies.web.jsbridge2.f<Param, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2897a = new a(null);

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((Param) ZeusTransformUtils.preCheckCast(obj, Param.class, "com.byted.broadcast.lite"), gVar);
    }

    /* compiled from: OpenPanelMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenPanelMethod$Companion;", "", "()V", "TYPE_EFFECT", "", "TYPE_GESTURE_MAGIC", "TYPE_INCOME_MORE", "TYPE_LINK_LIST", "TYPE_PK", "TYPE_PROP", "TYPE_STICKER", "TYPE_WEBVIEW", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.at$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public JSONObject a(Param param, com.bytedance.ies.web.jsbridge2.g gVar) {
        com.bytedance.android.livesdk.chatroom.event.aj ajVar;
        kotlin.jvm.internal.l.d(param, "param");
        kotlin.jvm.internal.l.d(gVar, "callcontext");
        String type = param.getType();
        switch (type.hashCode()) {
            case -1890252483:
                if (type.equals("sticker")) {
                    ajVar = new com.bytedance.android.livesdk.chatroom.event.ai();
                    break;
                }
                ajVar = null;
                break;
            case -1624529469:
                if (type.equals("link_list")) {
                    JsonElement jsonElement = param.getExtra().get("highlight");
                    kotlin.jvm.internal.l.b(jsonElement, "param.extra.get(\"highlight\")");
                    ajVar = new OpenAnchorLinkUserListEvent(jsonElement.getAsJsonArray() != null, false, 2, null);
                    break;
                }
                ajVar = null;
                break;
            case -810698576:
                if (type.equals("decoration")) {
                    ajVar = new OpenEffectPanelEvent(a(param.getExtra()));
                    break;
                }
                ajVar = null;
                break;
            case 3579:
                if (type.equals(PkFeedbackDialog.f4617b)) {
                    ajVar = new com.bytedance.android.live.browser.jsbridge.event.m();
                    break;
                }
                ajVar = null;
                break;
            case 3449699:
                type.equals("prop");
                ajVar = null;
                break;
            case 155698919:
                if (type.equals("gameCenter")) {
                    ajVar = new OpenInComeMoreEvent(a(param.getExtra()));
                    break;
                }
                ajVar = null;
                break;
            case 545099575:
                if (type.equals("gesture_magic")) {
                    ajVar = new com.bytedance.android.livesdk.chatroom.event.ah();
                    break;
                }
                ajVar = null;
                break;
            case 1224424441:
                if (type.equals("webview")) {
                    JsonObject extra = param.getExtra();
                    String jsonElement2 = extra.get("type").toString();
                    kotlin.jvm.internal.l.b(jsonElement2, "ext.get(\"type\").toString()");
                    String jsonElement3 = extra.get("url").toString();
                    kotlin.jvm.internal.l.b(jsonElement3, "ext.get(\"url\").toString()");
                    JsonElement jsonElement4 = extra.get("level");
                    kotlin.jvm.internal.l.b(jsonElement4, "ext.get(\"level\")");
                    ajVar = new com.bytedance.android.livesdk.chatroom.event.aj(jsonElement2, jsonElement3, jsonElement4.getAsInt());
                    break;
                }
                ajVar = null;
                break;
            default:
                ajVar = null;
                break;
        }
        if (ajVar != null) {
            com.bytedance.android.livesdk.ak.a.a().a(ajVar);
        }
        return null;
    }

    private final List<String> a(JsonObject jsonObject) {
        List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        JsonArray asJsonArray = jsonObject.getAsJsonArray("highlight");
        if (asJsonArray != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(asJsonArray, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                JsonElement jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(it.next(), JsonElement.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(jsonElement, "it");
                String asString = jsonElement.getAsString();
                kotlin.jvm.internal.l.b(asString, "it.asString");
                list.add(asString);
            }
        }
        return list;
    }

    /* compiled from: OpenPanelMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/OpenPanelMethod$Param;", "", "type", "", "extra", "Lcom/google/gson/JsonObject;", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getExtra", "()Lcom/google/gson/JsonObject;", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.at$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class Param {

        /* renamed from: a, reason: collision with root package name and from toString */
        @SerializedName("type")
        private final String type;

        /* renamed from: b, reason: collision with root package name and from toString */
        @SerializedName("extra")
        private final JsonObject extra;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Param.class)) {
                return false;
            }
            Param param = (Param) ZeusTransformUtils.preCheckCast(other, Param.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.type, param.type) && kotlin.jvm.internal.l.a(this.extra, param.extra);
        }

        public int hashCode() {
            String str = this.type;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            JsonObject jsonObject = this.extra;
            return hashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
        }

        public String toString() {
            return "Param(type=" + this.type + ", extra=" + this.extra + ")";
        }

        public final String getType() {
            return this.type;
        }

        /* renamed from: a, reason: from getter */
        public final JsonObject getExtra() {
            return this.extra;
        }
    }
}
