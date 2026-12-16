package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: NewToolbarModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 =2\u00020\u0001:\u0001=B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0096\u0002J\b\u0010,\u001a\u00020\u0004H\u0016J\b\u0010-\u001a\u00020\nH\u0016J\b\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020\u0004H\u0016J$\u0010\u0005\u001a\u0004\u0018\u0001H0\"\u0006\b\u0000\u00100\u0018\u00012\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0086\b¢\u0006\u0002\u00103J\b\u00104\u001a\u00020\nH\u0016J\b\u00105\u001a\u00020\nH\u0016J\u0006\u00106\u001a\u00020)J\u0012\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010+H\u0016J\b\u0010:\u001a\u00020\u0004H\u0016J\u0010\u0010;\u001a\u0002082\u0006\u0010<\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR \u0010$\u001a\u00020\nX\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b%\u0010\u0002\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000e¨\u0006>"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "Lcom/bytedance/android/livesdkapi/room/handler/toolbar/ToolbarMatchInterface;", "()V", "extraData", "", "getExtraData", "()Ljava/lang/String;", "setExtraData", "(Ljava/lang/String;)V", "groupId", "", "getGroupId", "()I", "setGroupId", "(I)V", "icon", "Lcom/bytedance/android/live/base/model/ImageModel;", "getIcon", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setIcon", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "id", "getId", "setId", "localData", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarLocalData;", "getLocalData", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarLocalData;", "setLocalData", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/ToolbarLocalData;)V", "name", "getName", "setName", "scheme", "getScheme", "setScheme", "showType", "showType$annotations", "getShowType", "setShowType", "equals", "", "other", "", "getComponentExtra", "getComponentGroupId", "getComponentId", "getComponentName", "T", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;", "getSource", "hashCode", "isFromMsg", "setExtraDataAfterCheck", "", "extraObj", "toString", "updateExtraData", "extra", "Companion", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewToolbarModel implements ToolbarMatchInterface {
    public static final a a = new a(null);
    private ImageModel d;
    private int g;
    private int b = -1;
    private String c = "";
    private String e = "";
    private String f = "";
    private int h = 3;
    private ToolbarLocalData i = new ToolbarLocalData();

    /* renamed from: a, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final void a(int i) {
        this.b = i;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.c = str;
    }

    public final void a(ImageModel imageModel) {
        this.d = imageModel;
    }

    /* renamed from: b, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.e = str;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.f = str;
    }

    public final void b(int i) {
        this.g = i;
    }

    /* renamed from: c, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public final void c(int i) {
        this.h = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: e, reason: from getter */
    public final ToolbarLocalData getI() {
        return this.i;
    }

    /* compiled from: NewToolbarModel.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel$Companion;", "", "()V", "empty", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;", "get", "button", "Lcom/bytedance/android/livesdkapi/depend/model/live/ToolbarComponentData;", "fromMsg", "", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final NewToolbarModel a(ToolbarComponentData toolbarComponentData, boolean z) {
            l.d(toolbarComponentData, "button");
            NewToolbarModel newToolbarModel = new NewToolbarModel();
            newToolbarModel.a(toolbarComponentData.id);
            String str = toolbarComponentData.name;
            if (str == null) {
                str = "";
            }
            newToolbarModel.a(str);
            String str2 = toolbarComponentData.scheme;
            if (str2 == null) {
                str2 = "";
            }
            newToolbarModel.c(str2);
            newToolbarModel.a(toolbarComponentData.icon);
            String str3 = toolbarComponentData.extraData;
            newToolbarModel.b(str3 != null ? str3 : "");
            newToolbarModel.getI().a(z);
            newToolbarModel.b(toolbarComponentData.groupId);
            newToolbarModel.c(toolbarComponentData.showType);
            return newToolbarModel;
        }
    }

    public final boolean f() {
        return this.i.getB();
    }

    public String getComponentExtra() {
        return this.e;
    }

    public void updateExtraData(String extra) {
        l.d(extra, "extra");
        this.e = extra;
    }

    /* renamed from: getComponentName, reason: from getter */
    public String getC() {
        return this.c;
    }

    public int getComponentId() {
        return this.b;
    }

    public int getComponentGroupId() {
        return this.g;
    }

    public int getSource() {
        return f() ? 1 : 0;
    }

    public void setExtraDataAfterCheck(Object extraObj) {
        this.i.a(extraObj);
    }

    public boolean equals(Object other) {
        if (((NewToolbarModel) ZeusTransformUtils.preCheckCast(this, NewToolbarModel.class, "com.byted.broadcast.lite")) == other) {
            return true;
        }
        if (!l.a(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        if (other != null) {
            return this.b == ((NewToolbarModel) ZeusTransformUtils.preCheckCast(other, NewToolbarModel.class, "com.byted.broadcast.lite")).b && !(l.a(this.c, ((NewToolbarModel) ZeusTransformUtils.preCheckCast(other, NewToolbarModel.class, "com.byted.broadcast.lite")).c) ^ true);
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel");
    }

    public int hashCode() {
        return (this.b * 31) + this.c.hashCode();
    }

    public String toString() {
        if (f()) {
            return this.c + '(' + this.b + "-msg)";
        }
        return this.c + '(' + this.b + ')';
    }
}
