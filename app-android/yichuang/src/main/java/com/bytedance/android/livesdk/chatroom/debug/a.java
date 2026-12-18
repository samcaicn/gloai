package com.bytedance.android.livesdk.chatroom.debug;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.model.ae;
import com.bytedance.android.livesdk.message.model.bb;
import com.bytedance.android.livesdk.message.model.cp;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.b.a.c_.d;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: ChatroomDebugHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements g {
    private String a;
    private final Set<InterfaceC0058a> b = new HashSet();
    private long c;
    private long d;
    private long e;
    private long f;

    /* compiled from: ChatroomDebugHelper.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0058a {
        void onMessageReceive(MessageType messageType, long j);
    }

    public static boolean a() {
        if (TTLiveSDKContext.getHostService() == null || TTLiveSDKContext.getHostService().b() == null || TTLiveSDKContext.getHostService().b().appConfig() == null) {
            return false;
        }
        return TTLiveSDKContext.getHostService().b().appConfig().isShowDebugInfo();
    }

    public a() {
        d a = ba.a();
        a.a(MessageType.GIFT.getIntType(), this);
        a.a(MessageType.CHAT.getIntType(), this);
        a.a(MessageType.DIGG.getIntType(), this);
        a.a(MessageType.MEMBER.getIntType(), this);
    }

    public void b() {
        if (ba.a() != null) {
            ba.a().a(this);
        }
    }

    public void a(String str) {
        this.a = str;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        a(MessageType.GIFT, this.c);
        a(MessageType.CHAT, this.d);
        a(MessageType.DIGG, this.e);
        a(MessageType.MEMBER, this.f);
    }

    public void a(InterfaceC0058a interfaceC0058a) {
        this.b.add((InterfaceC0058a) ZeusTransformUtils.wrapperContextForParams(interfaceC0058a, InterfaceC0058a.class, "com.byted.broadcast.lite"));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        User a;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (a()) {
            int i = AnonymousClass1.a[((i) ZeusTransformUtils.preCheckCast(bVar2, i.class, "com.byted.broadcast.lite")).getMessageType().ordinal()];
            if (i == 1) {
                if (b(((bb) ZeusTransformUtils.preCheckCast(bVar2, bb.class, "com.byted.broadcast.lite")).i().getId())) {
                    this.c++;
                    a(MessageType.GIFT, this.c);
                    return;
                }
                return;
            }
            if (i == 2) {
                User a2 = ((ae) ZeusTransformUtils.preCheckCast(bVar2, ae.class, "com.byted.broadcast.lite")).a();
                if (a2 == null || !b(a2.getId())) {
                    return;
                }
                this.e++;
                a(MessageType.DIGG, this.e);
                return;
            }
            if (i == 3) {
                if (b(((s) ZeusTransformUtils.preCheckCast(bVar2, s.class, "com.byted.broadcast.lite")).b().getId())) {
                    this.d++;
                    a(MessageType.CHAT, this.d);
                    return;
                }
                return;
            }
            if (i == 4 && (a = ((cp) ZeusTransformUtils.preCheckCast(bVar2, cp.class, "com.byted.broadcast.lite")).a()) != null && b(a.getId())) {
                this.f++;
                a(MessageType.MEMBER, this.f);
            }
        }
    }

    /* compiled from: ChatroomDebugHelper.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.debug.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MessageType.values().length];
            a = iArr;
            try {
                iArr[MessageType.GIFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MessageType.DIGG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MessageType.CHAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MessageType.MEMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void a(MessageType messageType, long j) {
        Iterator<InterfaceC0058a> it = this.b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0058a) ZeusTransformUtils.preCheckCast(it.next(), InterfaceC0058a.class, "com.byted.broadcast.lite")).onMessageReceive(messageType, j);
        }
    }

    private boolean b(String str) {
        return TextUtils.equals(str, this.a);
    }
}
