package com.bytedance.ies.web.jsbridge2;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.af;
import com.bytedance.ies.web.jsbridge2.ag;
import com.bytedance.ies.web.jsbridge2.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PermissionChecker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ae {
    private final Set<String> a;
    private final Set<String> b;
    private final ag c;
    private final af d;
    private n.b e;
    private n.d f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ae(af afVar, Set<String> set, Set<String> set2) {
        Set set3 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set set4 = (Set) ZeusTransformUtils.wrapperContextForParams(set2, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (ag) ZeusTransformUtils.preCheckCast(y.b.c(), ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = afVar;
        this.a = new LinkedHashSet(set3);
        this.b = new LinkedHashSet(set4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized ah a(boolean z, String str, c cVar, List<TimeLineEvent> list) throws af.a {
        String str2;
        String a;
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TimeLineEvent.a.a().a(TimeLineEvent.b.a, str).a(TimeLineEvent.b.u, Boolean.valueOf(z)).a(TimeLineEvent.b.w, cVar.getName()).a(TimeLineEvent.b.x, cVar.getClass().getSimpleName()).a(TimeLineEvent.b.y, cVar.getPermissionGroup()).a(TimeLineEvent.b.ax, list2);
        ag agVar = this.c;
        if (agVar != null) {
            n.c b = agVar.b();
            try {
                if (b != null) {
                    try {
                        a = b.a(str);
                    } catch (Exception e) {
                        j.b("PermissionCheckUriFilter process exception: " + e.getMessage());
                        str2 = (str == null || TextUtils.isEmpty(str)) ? "After permissionCheckUriFilter process, url becomes null or empty, revert to previous url" : "After permissionCheckUriFilter process, url becomes null or empty, revert to previous url";
                    }
                    if (a != null && !TextUtils.isEmpty(a)) {
                        str = a;
                        TimeLineEvent.a.a().a(TimeLineEvent.b.r, str).a(TimeLineEvent.b.ay, list2);
                    }
                    j.b(str2);
                    TimeLineEvent.a.a().a(TimeLineEvent.b.r, str).a(TimeLineEvent.b.ay, list2);
                }
            } catch (Throwable th) {
                if (str == null || TextUtils.isEmpty(str)) {
                    j.b("After permissionCheckUriFilter process, url becomes null or empty, revert to previous url");
                }
                throw th;
            }
        }
        n.d dVar = this.f;
        if (dVar != null) {
            dVar.a(cVar.getName(), str);
        }
        Uri parse = Uri.parse(str);
        String host = parse.getHost();
        boolean contains = this.b.contains(cVar.getName());
        TimeLineEvent.a.a().a(TimeLineEvent.b.z, contains ? ah.PUBLIC.toString() : TimeLineEvent.b.h).a(TimeLineEvent.b.t, this.b).a(TimeLineEvent.b.aC, list2);
        if (host == null) {
            TimeLineEvent.a.a().a(TimeLineEvent.b.p, TimeLineEvent.b.h).a(TimeLineEvent.b.az, list2);
            r3 = contains ? ah.PUBLIC : null;
            n.d dVar2 = this.f;
            if (dVar2 != null) {
                dVar2.a(contains, "jsb_auth", cVar.getName(), str);
            }
            return r3;
        }
        boolean z2 = true;
        if (cVar.getPermissionGroup() != ah.SECURE) {
            Iterator<String> it = this.a.iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!parse.getHost().equals(str3)) {
                    if (host.endsWith("." + str3)) {
                    }
                }
                n.d dVar3 = this.f;
                if (dVar3 != null) {
                    dVar3.a(true, "jsb_auth", cVar.getName(), str);
                }
                TimeLineEvent.a.a().a(TimeLineEvent.b.z, ah.PRIVATE.toString()).a(TimeLineEvent.b.p, host).a(TimeLineEvent.b.s, this.a).a(TimeLineEvent.b.aA, list2);
                return ah.PRIVATE;
            }
            TimeLineEvent.a.a().a(TimeLineEvent.b.z, TimeLineEvent.b.h).a(TimeLineEvent.b.p, host).a(TimeLineEvent.b.s, this.a).a(TimeLineEvent.b.aA, list2);
        }
        n.b bVar = this.e;
        if (bVar != null && bVar.a(str)) {
            boolean a2 = this.e.a(str, cVar.getName());
            TimeLineEvent.a.a().a(TimeLineEvent.b.z, a2 ? TimeLineEvent.b.h : ah.PRIVATE.toString()).a(TimeLineEvent.b.D, Boolean.valueOf(a2)).a(TimeLineEvent.b.aB, list2);
            if (!a2) {
                n.d dVar4 = this.f;
                if (dVar4 != null) {
                    dVar4.a(true, "open_jsb_auth", cVar.getName(), str);
                }
                return ah.PRIVATE;
            }
        }
        if (z) {
            try {
                r3 = a(str, cVar, list2);
                if (r3 == null && !contains && this.d != null) {
                    TimeLineEvent.a.a().a(TimeLineEvent.b.k, this.d.b(af.a(host))).a(TimeLineEvent.b.aF, list2);
                }
            } catch (af.a e2) {
                n.d dVar5 = this.f;
                if (dVar5 != null) {
                    dVar5.a(false, "jsb_auth_exp", cVar.getName(), str);
                }
                throw e2;
            }
        }
        if (r3 == null && contains) {
            r3 = ah.PUBLIC;
        }
        n.d dVar6 = this.f;
        if (dVar6 != null) {
            if (r3 == null) {
                z2 = false;
            }
            dVar6.a(z2, "jsb_auth", cVar.getName(), str);
        }
        TimeLineEvent.a.a().a(TimeLineEvent.b.z, r3 == null ? TimeLineEvent.b.h : r3.toString()).a(TimeLineEvent.b.aH, list2);
        return r3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Collection<String> collection) {
        this.a.addAll((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Collection<String> collection) {
        this.b.addAll((Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(n.b bVar) {
        this.e = (n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(n.d dVar) {
        this.f = (n.d) ZeusTransformUtils.wrapperContextForParams(dVar, n.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ag.a aVar) {
        ag.a aVar2 = (ag.a) ZeusTransformUtils.wrapperContextForParams(aVar, ag.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ag agVar = this.c;
        if (agVar != null) {
            agVar.a(aVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ag.a aVar) {
        ag.a aVar2 = (ag.a) ZeusTransformUtils.wrapperContextForParams(aVar, ag.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ag agVar = this.c;
        if (agVar != null) {
            agVar.b(aVar2);
        }
    }

    private synchronized ah a(String str, c cVar, List<TimeLineEvent> list) throws af.a {
        List<TimeLineEvent> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.d == null) {
            TimeLineEvent.a.a().a(TimeLineEvent.b.z, TimeLineEvent.b.h).a(TimeLineEvent.b.k, TimeLineEvent.b.h).a(TimeLineEvent.b.aD, list2);
            return null;
        }
        ag agVar = this.c;
        if (agVar != null && !agVar.a()) {
            TimeLineEvent.a.a().a(TimeLineEvent.b.l, TimeLineEvent.b.i).a(TimeLineEvent.b.aI, list2);
            throw new af.a("Permission configuration has not been fetched");
        }
        af.c a = this.d.a(str, list2);
        if (a.a == cVar.getPermissionGroup() && a.a == ah.SECURE && !a.b.contains(cVar.getName())) {
            return null;
        }
        if (a.c.contains(cVar.getName())) {
            return null;
        }
        if (a.b.contains(cVar.getName())) {
            return ah.PRIVATE;
        }
        if (a.a.compareTo(cVar.getPermissionGroup()) < 0) {
            return null;
        }
        return a.a;
    }
}
