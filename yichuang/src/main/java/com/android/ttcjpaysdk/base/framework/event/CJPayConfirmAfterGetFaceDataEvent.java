package com.android.ttcjpaysdk.base.framework.event;

import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.json.CJPayIgnore;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayConfirmAfterGetFaceDataEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eR\u0012\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/android/ttcjpaysdk/base/framework/event/CJPayConfirmAfterGetFaceDataEvent;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "Lcom/android/ttcjpaysdk/base/json/CJPayObject;", "ticket", "", "sdkData", "faceAppId", "scene", "source", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getFaceCheckParams", "Lorg/json/JSONObject;", "isFromBindCard", "", "isFromBullet", "isFromPay", "isFromPwdWrongVerify", "base-framework_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmAfterGetFaceDataEvent extends BaseEvent implements CJPayObject {
    public String faceAppId;
    public String scene;
    public String sdkData;

    @CJPayIgnore
    public int source;
    public String ticket;

    public CJPayConfirmAfterGetFaceDataEvent() {
        this(null, null, null, null, 0, 31, null);
    }

    public /* synthetic */ CJPayConfirmAfterGetFaceDataEvent(String str, String str2, String str3, String str4, int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) == 0 ? str4 : "", (i2 & 16) != 0 ? -1 : i);
    }

    public CJPayConfirmAfterGetFaceDataEvent(String str, String str2, String str3, String str4, int i) {
        l.d(str, "ticket");
        l.d(str2, "sdkData");
        l.d(str3, "faceAppId");
        l.d(str4, "scene");
        this.ticket = str;
        this.sdkData = str2;
        this.faceAppId = str3;
        this.scene = str4;
        this.source = i;
    }

    public final boolean isFromPay() {
        return this.source == 1000;
    }

    public final boolean isFromBindCard() {
        return this.source == 1001;
    }

    public final boolean isFromBullet() {
        return this.source == 1003;
    }

    public final boolean isFromPwdWrongVerify() {
        return this.source == 1004;
    }

    public final JSONObject getFaceCheckParams() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("face_app_id", this.faceAppId);
            jSONObject.put("face_scene", this.scene);
            jSONObject.put("face_veri_ticket", this.ticket);
            jSONObject.put("face_sdk_data", this.sdkData);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
