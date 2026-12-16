package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.mutex;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ToolbarConstraints.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002J+\u0010\u001b\u001a\u0004\u0018\u00010\u001c2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\b0\u001eR\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\"\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R&\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00138\u0006@@X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot;", "", "()V", "collapseContainerId", "", "getCollapseContainerId", "()Ljava/lang/String;", "collapsed", "", "getCollapsed", "()Z", "id", "getId", "items", "", "", "getItems", "()Ljava/util/List;", "<set-?>", "", "priority", "getPriority", "()I", "setPriority$liveroom_api_release", "(I)V", "compareTo", "other", "findFirstItem", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot$FindResult;", "prediction", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "itemId", "FindResult", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarSlot implements Comparable<ToolbarSlot> {

    @SerializedName("priority")
    private int c;

    @SerializedName("expandable")
    private final boolean d;

    @SerializedName("id")
    private final String a = "";

    @SerializedName("items")
    private final List<List<String>> b = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");

    @SerializedName("expand_item")
    private final String e = "";

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(ToolbarSlot toolbarSlot) {
        return a((ToolbarSlot) ZeusTransformUtils.preCheckCast(toolbarSlot, ToolbarSlot.class, "com.byted.broadcast.lite"));
    }

    public final List<List<String>> a() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final int getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    public final a a(Function1<? super String, Boolean> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "prediction");
        int i = 0;
        for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(this.b, Iterable.class, "com.byted.broadcast.lite")) {
            int i2 = i + 1;
            if (i < 0) {
                s.b();
            }
            List list = (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite");
            Iterator it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (((Boolean) ZeusTransformUtils.preCheckCast(function12.invoke((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    break;
                }
                i3++;
            }
            if (i3 >= 0) {
                return new a(this, i, i3, (String) ZeusTransformUtils.preCheckCast(list.get(i3), String.class, "com.byted.broadcast.lite"));
            }
            i = i2;
        }
        return null;
    }

    public int a(ToolbarSlot toolbarSlot) {
        l.d(toolbarSlot, "other");
        return this.c - toolbarSlot.c;
    }

    /* compiled from: ToolbarConstraints.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot$FindResult;", "", "toolbarSlot", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot;", "orderIndex", "", "inGroupIndex", "id", "", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot;IILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getInGroupIndex", "()I", "getOrderIndex", "getToolbarSlot", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/mutex/ToolbarSlot;", "liveroom-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private final ToolbarSlot a;
        private final int b;
        private final int c;
        private final String d;

        public a(ToolbarSlot toolbarSlot, int i, int i2, String str) {
            l.d(toolbarSlot, "toolbarSlot");
            l.d(str, "id");
            this.a = toolbarSlot;
            this.b = i;
            this.c = i2;
            this.d = str;
        }

        /* renamed from: a, reason: from getter */
        public final ToolbarSlot getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final String getD() {
            return this.d;
        }
    }
}
