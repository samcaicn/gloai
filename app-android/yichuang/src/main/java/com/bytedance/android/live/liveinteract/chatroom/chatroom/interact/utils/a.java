package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils;

import android.util.Base64;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.g.h;
import com.bytedance.android.live.liveinteract.multianchor.g.i;
import com.bytedance.android.live.liveinteract.multianchor.g.j;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.tools.pbadapter.a.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LinkCommonUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007\u001a\u0006\u0010\t\u001a\u00020\n\u001a\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a\u0006\u0010\u0010\u001a\u00020\f\u001a\u000e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u001a\u0006\u0010\u0017\u001a\u00020\f\u001a\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u001a\u0006\u0010\u0019\u001a\u00020\f\u001a\u0006\u0010\u001a\u001a\u00020\f\u001a\u0010\u0010\u001b\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001d0\u001c\u001a\n\u0010\u001e\u001a\u00020\f*\u00020\u001d\u001a\f\u0010\u001f\u001a\u0004\u0018\u00010 *\u00020!\u001a\u0014\u0010\"\u001a\u00020\u001d*\u00020!2\b\b\u0002\u0010#\u001a\u00020\f\u001a*\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001d0%j\b\u0012\u0004\u0012\u00020\u001d`&*\b\u0012\u0004\u0012\u00020!0'2\b\b\u0002\u0010#\u001a\u00020\f\u001a\u001c\u0010(\u001a\u00020\u0013*\u00020\u001d2\u0006\u0010)\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\f¨\u0006*"}, d2 = {"buildUser", "Lcom/bytedance/android/live/base/model/user/User;", "userId", "", "secId", "name", "calculateDuration", "", "startTime", "currentScene", "", "isAudienceInteractLinkMode", "", "linkMicMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "isVideoRoomLinkMode", "isVideoTalkScene", "isVoiceRoomLinkMode", "logThrowable", "", "tag", "t", "", "selfIsTalkRoomAdmin", "selfUserId", "supportInteractAudience", "supportVideoTalkRoom", "getAppLogLinkCnt", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "isSelf", "parseListUserExtra", "Lcom/bytedance/android/live/liveinteract/multianchor/model/ListUserExtra;", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "toLinkPlayerInfo", "useContent", "toLinkPlayerInfoList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "", "updateByLinkUser", "linkUser", "liveinteract-impl_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {
    public static final boolean e() {
        return false;
    }

    public static final boolean f() {
        return false;
    }

    public static final String a() {
        return ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().b();
    }

    public static final boolean b() {
        return ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().h();
    }

    public static /* synthetic */ com.bytedance.android.live.liveinteract.plantform.model.d a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(eVar, z);
    }

    public static final com.bytedance.android.live.liveinteract.plantform.model.d a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar, boolean z) {
        l.d(eVar, "$this$toLinkPlayerInfo");
        com.bytedance.android.live.liveinteract.plantform.model.d dVar = new com.bytedance.android.live.liveinteract.plantform.model.d();
        dVar.a(eVar.f5656a);
        dVar.a(eVar.f5658c);
        dVar.a(eVar.d);
        dVar.b(eVar.e);
        dVar.c = eVar.f;
        dVar.d = eVar.g;
        dVar.b(eVar.h);
        dVar.c(eVar.j);
        dVar.E = eVar.m;
        dVar.F = eVar.n;
        if (z) {
            h hVar = eVar.s;
            if ((hVar != null ? hVar.f5669c : null) != null) {
                j jVar = eVar.s.f5669c;
                if (jVar != null) {
                    dVar.a(jVar.f5673a);
                    dVar.i = jVar.f5674b;
                    dVar.M = jVar.d;
                    dVar.L = jVar.f5675c;
                    dVar.N = jVar.e;
                }
                return dVar;
            }
        }
        i a2 = a(eVar);
        if (a2 != null) {
            dVar.a(a2.f5670a);
            dVar.i = a2.f5671b;
            dVar.M = a2.d;
            dVar.L = a2.f5672c;
            dVar.N = a2.e;
        }
        return dVar;
    }

    public static final i a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar) {
        l.d(eVar, "$this$parseListUserExtra");
        if (eVar.t != null) {
            return eVar.t;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(eVar.r, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        try {
            com.bytedance.android.tools.pbadapter.a.b protoDecoder = ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(i.class);
            l.b(protoDecoder, "ServiceManager.getServic…istUserExtra::class.java)");
            eVar.t = (i) ZeusTransformUtils.preCheckCast(protoDecoder.decode(new g().a(com.bytedance.android.tools.pbadapter.a.d.a(Base64.decode(eVar.r, 0)))), i.class, "com.byted.broadcast.lite");
            return eVar.t;
        } catch (Exception e) {
            com.bytedance.android.live.core.b.a.e("ttlive_msg", e.toString());
            return null;
        }
    }

    public static /* synthetic */ void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar, com.bytedance.android.live.liveinteract.multianchor.g.e eVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        a(dVar, eVar, z);
    }

    public static final void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar, com.bytedance.android.live.liveinteract.multianchor.g.e eVar, boolean z) {
        l.d(dVar, "$this$updateByLinkUser");
        l.d(eVar, "linkUser");
        dVar.a(eVar.f5656a);
        dVar.a(eVar.f5658c);
        dVar.a(eVar.d);
        dVar.b(eVar.e);
        dVar.c = eVar.f;
        dVar.d = eVar.g;
        dVar.b(eVar.h);
        dVar.c(eVar.j);
        dVar.E = eVar.m;
        dVar.F = eVar.n;
        h hVar = eVar.s;
        j jVar = hVar != null ? hVar.f5669c : null;
        if (z && jVar != null) {
            dVar.a(jVar.f5673a);
            dVar.i = jVar.f5674b;
            dVar.M = jVar.d;
            dVar.L = jVar.f5675c;
            dVar.N = jVar.e;
            return;
        }
        i a2 = a(eVar);
        if (a2 != null) {
            dVar.a(a2.f5670a);
            dVar.i = a2.f5671b;
            dVar.M = a2.d;
            dVar.N = a2.e;
            dVar.L = a2.f5672c;
        }
    }

    public static /* synthetic */ ArrayList a(List list, boolean z, int i, Object obj) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            z = false;
        }
        return a((List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e>) list2, z);
    }

    public static final ArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> a(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "$this$toLinkPlayerInfoList");
        ArrayList<com.bytedance.android.live.liveinteract.plantform.model.d> arrayList = new ArrayList<>();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            arrayList.add(a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), z));
        }
        return arrayList;
    }

    public static final boolean a(ca caVar) {
        l.d(caVar, "linkMicMessage");
        int a2 = caVar.a();
        return a2 == 5 || a2 == 9 || a2 == 10 || caVar.h == 8;
    }

    public static final boolean b(ca caVar) {
        l.d(caVar, "linkMicMessage");
        int a2 = caVar.a();
        return a2 == 8 || a2 == 12 || caVar.h == 16;
    }

    public static final boolean c(ca caVar) {
        l.d(caVar, "linkMicMessage");
        return caVar.a() == 4 || caVar.h == 1;
    }

    public static final long a(long j) {
        return System.currentTimeMillis() - j;
    }

    public static final boolean c() {
        return d() == 8 || d() == 12;
    }

    public static final int d() {
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        return ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
    }

    public static final User a(String str, String str2, String str3) {
        l.d(str, "userId");
        l.d(str2, "secId");
        l.d(str3, "name");
        User user = new User();
        user.setId(str);
        user.setSecUid(str2);
        user.setNickName(str3);
        return user;
    }

    public static final int a(com.bytedance.android.live.liveinteract.plantform.a.h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar) {
        com.bytedance.android.live.liveinteract.plantform.a.h hVar2 = (com.bytedance.android.live.liveinteract.plantform.a.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.liveinteract.plantform.a.h.class, "com.byted.broadcast.lite");
        l.d(hVar2, "$this$getAppLogLinkCnt");
        List c2 = hVar2.c();
        l.b(c2, "onlineUserList");
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            l.b(dVar, "it");
            User a2 = dVar.a();
            l.b(a2, "it.user");
            if ((l.a(a2.getId(), a()) ^ true) && dVar.h() != 1) {
                collection.add(obj);
            }
        }
        return ((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite")).size();
    }
}
