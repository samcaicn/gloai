package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import android.app.Application;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: ExtendedToolbarButton.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00152\u00020\u0001:\u0004\u0015\u0016\u0017\u0018B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", "", "isLocal", "", "highLightMode", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$HighLightMode;", "(ZLcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$HighLightMode;)V", "getHighLightMode", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$HighLightMode;", "setHighLightMode", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$HighLightMode;)V", "()Z", "order", "", "getOrder", "()I", "setOrder", "(I)V", "name", "", "showContent", "Companion", "HighLightMode", "LocalIcon", "NetworkIcon", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$NetworkIcon;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$LocalIcon;", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class ExtendedToolbarButton {
    public static final a a = new a(null);
    private static final Map<ToolbarButton, WeakReference<LocalIcon>> e = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    private int b;
    private final boolean c;
    private b d;

    /* compiled from: ExtendedToolbarButton.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$HighLightMode;", "", "(Ljava/lang/String;I)V", "DISABLE", "TRUE", "FALSE", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum b {
        DISABLE,
        TRUE,
        FALSE;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    @JvmStatic
    public static final LocalIcon a(ToolbarButton toolbarButton) {
        return a.a(toolbarButton);
    }

    private ExtendedToolbarButton(boolean z, b bVar) {
        this.c = z;
        this.d = bVar;
    }

    /* synthetic */ ExtendedToolbarButton(boolean z, b bVar, int i, kotlin.jvm.internal.g gVar) {
        this(z, (i & 2) != 0 ? b.DISABLE : bVar);
    }

    public final void a(b bVar) {
        kotlin.jvm.internal.l.d(bVar, "<set-?>");
        this.d = bVar;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: e, reason: from getter */
    public final b getD() {
        return this.d;
    }

    public final String a() {
        if (ZeusTransformUtils.instanceOf(this, LocalIcon.class)) {
            return ((LocalIcon) ZeusTransformUtils.preCheckCast(this, LocalIcon.class, "com.byted.broadcast.lite")).getIcon().name();
        }
        if (ZeusTransformUtils.instanceOf(this, NetworkIcon.class)) {
            return ((NetworkIcon) ZeusTransformUtils.preCheckCast(this, NetworkIcon.class, "com.byted.broadcast.lite")).getTitle();
        }
        throw new kotlin.l();
    }

    public final String b() {
        Application application;
        String string;
        if (ZeusTransformUtils.instanceOf(this, LocalIcon.class)) {
            return (((LocalIcon) ZeusTransformUtils.preCheckCast(this, LocalIcon.class, "com.byted.broadcast.lite")).getIcon().getTitleId() == 0 || (application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")) == null || (string = application.getString(((LocalIcon) ZeusTransformUtils.preCheckCast(this, LocalIcon.class, "com.byted.broadcast.lite")).getIcon().getTitleId())) == null) ? "" : string;
        }
        if (ZeusTransformUtils.instanceOf(this, NetworkIcon.class)) {
            return ((NetworkIcon) ZeusTransformUtils.preCheckCast(this, NetworkIcon.class, "com.byted.broadcast.lite")).getTitle();
        }
        throw new kotlin.l();
    }

    public final void a(int i) {
        this.b = i;
    }

    /* renamed from: c, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* compiled from: ExtendedToolbarButton.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J-\u0010 \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\nHÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$NetworkIcon;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", IHostAction.BUNDLE_URL, "", "", IHostAction.BUNDLE_TITLE, "isNew", "", "(Ljava/util/List;Ljava/lang/String;Z)V", "drawablePlaceholder", "", "getDrawablePlaceholder", "()I", "setDrawablePlaceholder", "(I)V", "groupType", "getGroupType", "setGroupType", "()Z", "rank", "", "getRank", "()J", "setRank", "(J)V", "getTitle", "()Ljava/lang/String;", "getUrl", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.f$d, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class NetworkIcon extends ExtendedToolbarButton {
        private int b;
        private int c;
        private long d;

        /* renamed from: e, reason: from toString */
        private final List<String> url;

        /* renamed from: f, reason: from toString */
        private final String title;

        /* renamed from: g, reason: from toString */
        private final boolean isNew;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, NetworkIcon.class)) {
                return false;
            }
            NetworkIcon networkIcon = (NetworkIcon) ZeusTransformUtils.preCheckCast(other, NetworkIcon.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.url, networkIcon.url) && kotlin.jvm.internal.l.a(this.title, networkIcon.title) && this.isNew == networkIcon.isNew;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            List<String> list = this.url;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            String str = this.title;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            boolean z = this.isNew;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "NetworkIcon(url=" + this.url + ", title=" + this.title + ", isNew=" + this.isNew + ")";
        }

        public final List<String> j() {
            return this.url;
        }

        /* renamed from: k, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: l, reason: from getter */
        public final boolean getIsNew() {
            return this.isNew;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public NetworkIcon(java.util.List<java.lang.String> r4, java.lang.String r5, boolean r6) {
            /*
                r3 = this;
                java.lang.Class<java.util.List> r0 = java.util.List.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                java.util.List r4 = (java.util.List) r4
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.d(r4, r0)
                java.lang.String r0 = "title"
                kotlin.jvm.internal.l.d(r5, r0)
                r0 = 0
                r1 = 0
                r2 = 2
                r3.<init>(r0, r1, r2, r1)
                r3.url = r4
                r3.title = r5
                r3.isNew = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.NetworkIcon.<init>(java.util.List, java.lang.String, boolean):void");
        }

        public final void b(int i) {
            this.b = i;
        }

        /* renamed from: g, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final void c(int i) {
            this.c = i;
        }

        /* renamed from: h, reason: from getter */
        public final int getC() {
            return this.c;
        }

        public final void a(long j) {
            this.d = j;
        }

        /* renamed from: i, reason: from getter */
        public final long getD() {
            return this.d;
        }
    }

    /* compiled from: ExtendedToolbarButton.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$LocalIcon;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton;", "icon", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;)V", "getIcon", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.f$c, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class LocalIcon extends ExtendedToolbarButton {

        /* renamed from: b, reason: from toString */
        private final ToolbarButton icon;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, LocalIcon.class)) {
                return kotlin.jvm.internal.l.a(this.icon, ((LocalIcon) ZeusTransformUtils.preCheckCast(other, LocalIcon.class, "com.byted.broadcast.lite")).icon);
            }
            return false;
        }

        public int hashCode() {
            ToolbarButton toolbarButton = this.icon;
            if (toolbarButton != null) {
                return toolbarButton.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "LocalIcon(icon=" + this.icon + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public LocalIcon(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r4) {
            /*
                r3 = this;
                java.lang.String r0 = "icon"
                kotlin.jvm.internal.l.d(r4, r0)
                r0 = 1
                r1 = 0
                r2 = 2
                r3.<init>(r0, r1, r2, r1)
                r3.icon = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton.LocalIcon.<init>(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton):void");
        }

        /* renamed from: g, reason: from getter */
        public final ToolbarButton getIcon() {
            return this.icon;
        }
    }

    /* compiled from: ExtendedToolbarButton.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$Companion;", "", "()V", "localButtonCache", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarButton;", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ExtendedToolbarButton$LocalIcon;", "local", "button", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final LocalIcon a(ToolbarButton toolbarButton) {
            LocalIcon localIcon;
            kotlin.jvm.internal.l.d(toolbarButton, "button");
            WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(ExtendedToolbarButton.e.get(toolbarButton), WeakReference.class, "com.byted.broadcast.lite");
            if (weakReference != null && (localIcon = (LocalIcon) ZeusTransformUtils.preCheckCast(weakReference.get(), LocalIcon.class, "com.byted.broadcast.lite")) != null) {
                return localIcon;
            }
            LocalIcon localIcon2 = new LocalIcon(toolbarButton);
            ExtendedToolbarButton.e.put(toolbarButton, new WeakReference(localIcon2));
            return localIcon2;
        }
    }
}
