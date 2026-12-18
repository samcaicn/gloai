package com.bytedance.android.live.textmessage.foldstrategy;

import com.bytedance.android.live.textmessage.foldstrategy.a.a;
import com.bytedance.android.livesdk.chatroom.textmessage.a_.v2.FoldStrategyV2;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: IFoldStrategy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface b {
    void a(boolean z, boolean z2);

    boolean a();

    boolean a(i iVar, Room room, boolean z);

    boolean b();

    /* compiled from: IFoldStrategy.java */
    /* renamed from: com.bytedance.android.live.textmessage.c.b$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public final /* synthetic */ class CC {
        public static void $default$a(b bVar, boolean z, boolean z2) {
        }

        public static boolean $default$a(b bVar) {
            return true;
        }

        public static boolean $default$b(b bVar) {
            return false;
        }

        public static boolean a(int i, boolean z) {
            return !z && i == 2;
        }

        public static b a(Room room, Boolean bool, a aVar) {
            a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
            if (aVar2 == null) {
                aVar2 = a.CC.c();
            }
            return new FoldStrategyV2(room, bool.booleanValue(), aVar2);
        }
    }
}
