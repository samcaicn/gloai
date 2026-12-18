package com.bytedance.android.livesdk.chatroom.util;

import android.graphics.Color;
import android.graphics.Rect;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* compiled from: MessageStyleFormatter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003BCDB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001fH\u0007J\b\u00108\u001a\u00020\u001fH\u0007J\b\u00109\u001a\u00020\u0006H\u0007J\b\u0010:\u001a\u00020;H\u0007J\u001a\u0010<\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010>\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010?\u001a\u00020;2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\b\u0010@\u001a\u00020;H\u0007J\b\u0010A\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R7\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0016\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000f\u001a\u0004\b\u0019\u0010\u0013R7\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001c\u0010\rR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000f\u001a\u0004\b!\u0010\rR\u001b\u0010#\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u000f\u001a\u0004\b$\u0010\u0013R\u001b\u0010&\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u000f\u001a\u0004\b'\u0010\u0013R\u001b\u0010)\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u000f\u001a\u0004\b*\u0010\u0013R\u001b\u0010,\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u000f\u001a\u0004\b-\u0010\u0013R\u001b\u0010/\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\u000f\u001a\u0004\b0\u0010\u0013R7\u00102\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u000f\u001a\u0004\b3\u0010\r¨\u0006E"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter;", "", "()V", "LAYOUT_PADDING", "Landroid/graphics/Rect;", "TAG", "", "anchorColdColorMap", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$StyleType;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$MessageColorConfig;", "Lkotlin/collections/HashMap;", "getAnchorColdColorMap", "()Ljava/util/HashMap;", "anchorColdColorMap$delegate", "Lkotlin/Lazy;", "anchorExperiment1", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "getAnchorExperiment1", "()Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "anchorExperiment1$delegate", "anchorExperiment2", "getAnchorExperiment2", "anchorExperiment2$delegate", "anchorExperiment3", "getAnchorExperiment3", "anchorExperiment3$delegate", "anchorWarmColorMap", "getAnchorWarmColorMap", "anchorWarmColorMap$delegate", "isAnchor", "", "userColdColorMap", "getUserColdColorMap", "userColdColorMap$delegate", "userExperiment1", "getUserExperiment1", "userExperiment1$delegate", "userExperiment2", "getUserExperiment2", "userExperiment2$delegate", "userExperiment3", "getUserExperiment3", "userExperiment3$delegate", "userExperiment4", "getUserExperiment4", "userExperiment4$delegate", "userExperiment5", "getUserExperiment5", "userExperiment5$delegate", "userWarmColorMap", "getUserWarmColorMap", "userWarmColorMap$delegate", "attachIsAnchor", "", "anchor", "enable", "getBackgroundColorString", "getBackgroundResId", "", "getColorConfig", "type", "getCurrentExperiment", "getFontSizeInPx", "getFontStyle", "getLayoutPadding", "ExperimentInfo", "MessageColorConfig", "StyleType", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.m.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MessageStyleFormatter {
    private static boolean b;
    public static final MessageStyleFormatter a = new MessageStyleFormatter();
    private static final kotlin.g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(i.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(o.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(h.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(j.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g h = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(k.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g i = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(l.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g j = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(m.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g k = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(n.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g m = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(glide.a, Function0.class, "com.byted.broadcast.lite"));
    private static final kotlin.g n = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(g.a, Function0.class, "com.byted.broadcast.lite"));
    private static final Rect o = new Rect(6, 2, 6, 2);

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$StyleType;", "", "(Ljava/lang/String;I)V", "CHAT", "GIFT", "INTERACT", "SYSTEM", "DEFAULT", "ENTER", "RED_BOX", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum c {
        CHAT,
        GIFT,
        INTERACT,
        SYSTEM,
        DEFAULT,
        ENTER,
        RED_BOX;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }
    }

    @JvmStatic
    public static final String b() {
        return "#33000000";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<c, b> f() {
        return (HashMap) ZeusTransformUtils.preCheckCast(c.a(), HashMap.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<c, b> g() {
        return (HashMap) ZeusTransformUtils.preCheckCast(d.a(), HashMap.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<c, b> h() {
        return (HashMap) ZeusTransformUtils.preCheckCast(e.a(), HashMap.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<c, b> i() {
        return (HashMap) ZeusTransformUtils.preCheckCast(glide.a(), HashMap.class, "com.byted.broadcast.lite");
    }

    private final a j() {
        return (a) ZeusTransformUtils.preCheckCast(g.a(), a.class, "com.byted.broadcast.lite");
    }

    private final a k() {
        return (a) ZeusTransformUtils.preCheckCast(h.a(), a.class, "com.byted.broadcast.lite");
    }

    private final a l() {
        return (a) ZeusTransformUtils.preCheckCast(i.a(), a.class, "com.byted.broadcast.lite");
    }

    private final a m() {
        return (a) ZeusTransformUtils.preCheckCast(j.a(), a.class, "com.byted.broadcast.lite");
    }

    private final a n() {
        return (a) ZeusTransformUtils.preCheckCast(k.a(), a.class, "com.byted.broadcast.lite");
    }

    private final a o() {
        return (a) ZeusTransformUtils.preCheckCast(l.a(), a.class, "com.byted.broadcast.lite");
    }

    private final a p() {
        return (a) ZeusTransformUtils.preCheckCast(m.a(), a.class, "com.byted.broadcast.lite");
    }

    private final a q() {
        return (a) ZeusTransformUtils.preCheckCast(n.a(), a.class, "com.byted.broadcast.lite");
    }

    private MessageStyleFormatter() {
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$MessageColorConfig;", "", "nameColor", "", "contentColor", "(II)V", "getContentColor", "()I", "getNameColor", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private final int a;
        private final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public /* synthetic */ b(int i, int i2, int i3, kotlin.jvm.internal.g gVar) {
            this(i, (i3 & 2) != 0 ? i : i2);
        }

        /* renamed from: a, reason: from getter */
        public final int getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B=\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "", "colorMap", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$StyleType;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$MessageColorConfig;", "Lkotlin/collections/HashMap;", "fontSize", "", "fontStyle", "", "(Ljava/util/HashMap;FI)V", "getColorMap", "()Ljava/util/HashMap;", "getFontSize", "()F", "setFontSize", "(F)V", "getFontStyle", "()I", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private final HashMap<c, b> a;
        private float b;
        private final int c;

        public a(HashMap<c, b> hashMap, float f, int i) {
            kotlin.jvm.internal.l.d(hashMap, "colorMap");
            this.a = hashMap;
            this.b = f;
            this.c = i;
        }

        public final HashMap<c, b> a() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final float getB() {
            return this.b;
        }

        public /* synthetic */ a(HashMap hashMap, float f, int i, int i2, kotlin.jvm.internal.g gVar) {
            this(hashMap, (i2 & 2) != 0 ? 14.0f : f, (i2 & 4) != 0 ? 1 : i);
        }

        /* renamed from: c, reason: from getter */
        public final int getC() {
            return this.c;
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$StyleType;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$MessageColorConfig;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<HashMap<c, b>> {
        public static final i a = new i();

        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<c, b> invoke() {
            HashMap<c, b> hashMap = new HashMap<>();
            int i = 0;
            int i2 = 2;
            kotlin.jvm.internal.g gVar = null;
            hashMap.put(c.SYSTEM, new b(Color.parseColor("#D9F9FF"), i, i2, gVar));
            hashMap.put(c.CHAT, new b(Color.parseColor("#D9F9FF"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.ENTER, new b(Color.parseColor("#B3FFFFFF"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.INTERACT, new b(Color.parseColor("#B3FFFFFF"), i, i2, gVar));
            hashMap.put(c.GIFT, new b(Color.parseColor("#B3FFFFFF"), i, i2, gVar));
            hashMap.put(c.RED_BOX, new b(Color.parseColor("#B3FFFFFF"), i, i2, gVar));
            hashMap.put(c.DEFAULT, new b(Color.parseColor("#D9F9FF"), i, i2, gVar));
            return hashMap;
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$StyleType;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$MessageColorConfig;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o extends kotlin.jvm.internal.m implements Function0<HashMap<c, b>> {
        public static final o a = new o();

        o() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<c, b> invoke() {
            HashMap<c, b> hashMap = new HashMap<>();
            int i = 0;
            int i2 = 2;
            kotlin.jvm.internal.g gVar = null;
            hashMap.put(c.SYSTEM, new b(Color.parseColor("#FFE5B2"), i, i2, gVar));
            hashMap.put(c.CHAT, new b(Color.parseColor("#FFE5B2"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.ENTER, new b(Color.parseColor("#B3FFFFFF"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.INTERACT, new b(Color.parseColor("#B3FFFFFF"), i, i2, gVar));
            hashMap.put(c.GIFT, new b(Color.parseColor("#B3FFFFFF"), i, i2, gVar));
            hashMap.put(c.RED_BOX, new b(Color.parseColor("#B3FFFFFF"), i, i2, gVar));
            hashMap.put(c.DEFAULT, new b(Color.parseColor("#FFE5B2"), i, i2, gVar));
            return hashMap;
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$StyleType;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$MessageColorConfig;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<HashMap<c, b>> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<c, b> invoke() {
            HashMap<c, b> hashMap = new HashMap<>();
            int i = 0;
            int i2 = 2;
            kotlin.jvm.internal.g gVar = null;
            hashMap.put(c.SYSTEM, new b(Color.parseColor("#D9F9FF"), i, i2, gVar));
            hashMap.put(c.CHAT, new b(Color.parseColor("#D9F9FF"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.ENTER, new b(Color.parseColor("#B3FFFFFF"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.INTERACT, new b(Color.parseColor("#D9F9FF"), i, i2, gVar));
            hashMap.put(c.GIFT, new b(Color.parseColor("#FFD4D9"), i, i2, gVar));
            hashMap.put(c.RED_BOX, new b(Color.parseColor("#FFD4D9"), i, i2, gVar));
            hashMap.put(c.DEFAULT, new b(Color.parseColor("#D9F9FF"), i, i2, gVar));
            return hashMap;
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$StyleType;", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$MessageColorConfig;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<HashMap<c, b>> {
        public static final h a = new h();

        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<c, b> invoke() {
            HashMap<c, b> hashMap = new HashMap<>();
            int i = 0;
            int i2 = 2;
            kotlin.jvm.internal.g gVar = null;
            hashMap.put(c.SYSTEM, new b(Color.parseColor("#FFE5B2"), i, i2, gVar));
            hashMap.put(c.CHAT, new b(Color.parseColor("#FFE6B3"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.ENTER, new b(Color.parseColor("#B3FFFFFF"), Color.parseColor("#FFFFFF")));
            hashMap.put(c.INTERACT, new b(Color.parseColor("#FFE5B2"), i, i2, gVar));
            hashMap.put(c.GIFT, new b(Color.parseColor("#FFB3BD"), i, i2, gVar));
            hashMap.put(c.RED_BOX, new b(Color.parseColor("#FFB3BD"), i, i2, gVar));
            hashMap.put(c.DEFAULT, new b(Color.parseColor("#FFE5B2"), i, i2, gVar));
            return hashMap;
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<a> {
        public static final j a = new j();

        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.f(), 15.0f, 0, 4, null);
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function0<a> {
        public static final k a = new k();

        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.g(), 15.0f, 0, 4, null);
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<a> {
        public static final l a = new l();

        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.g(), 14.0f, 0, 4, null);
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<a> {
        public static final m a = new m();

        m() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.f(), 16.0f, 0, 4, null);
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n extends kotlin.jvm.internal.m implements Function0<a> {
        public static final n a = new n();

        n() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.g(), 16.0f, 0, 4, null);
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<a> {
        public static final e a = new e();

        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.h(), 16.0f, 0, 4, null);
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<a> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.i(), 16.0f, 0, 4, null);
        }
    }

    /* compiled from: MessageStyleFormatter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/util/MessageStyleFormatter$ExperimentInfo;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.m.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<a> {
        public static final g a = new g();

        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(MessageStyleFormatter.a.i(), 15.0f, 0, 4, null);
        }
    }

    @JvmStatic
    public static final void a(boolean z) {
        b = z;
    }

    @JvmStatic
    public static final int a() {
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_message_item_format, "drawable", "ttlive_bg_message_item_format");
    }

    @JvmStatic
    public static final Rect c() {
        return o;
    }

    @JvmStatic
    public static final int d() {
        return a.c(b).getC();
    }

    @JvmStatic
    public static final b a(c cVar, boolean z) {
        HashMap<c, b> a2 = a.c(z).a();
        b bVar = (b) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, "com.byted.broadcast.lite")).get(cVar), b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = a2.get(c.DEFAULT);
        if (bVar2 == null) {
            kotlin.jvm.internal.l.a();
        }
        kotlin.jvm.internal.l.b(bVar2, "colorMap[StyleType.DEFAULT]!!");
        return (b) ZeusTransformUtils.preCheckCast(bVar2, b.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final int b(boolean z) {
        return (int) an.b(a.c(z).getB());
    }

    private final a c(boolean z) {
        if (z) {
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_ANCHOR;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_ANCHOR");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            return (num != null && num.intValue() == 1) ? o() : (num != null && num.intValue() == 2) ? p() : (num != null && num.intValue() == 3) ? q() : o();
        }
        SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_USER;
        kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_USER");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        return (num2 != null && num2.intValue() == 1) ? j() : (num2 != null && num2.intValue() == 2) ? k() : (num2 != null && num2.intValue() == 3) ? l() : (num2 != null && num2.intValue() == 4) ? m() : (num2 != null && num2.intValue() == 5) ? n() : j();
    }

    @JvmStatic
    public static final boolean e() {
        if (b) {
            SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_ANCHOR;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_ANCHOR");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0) {
                return false;
            }
        } else {
            SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_USER;
            kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_COMMENT_NEW_STYLE_USER");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num2 != null && num2.intValue() == 0) {
                return false;
            }
        }
        return true;
    }
}
