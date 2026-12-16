package com.bytedance.android.livesdk.widget.recyclerview;

import com.bytedance.android.livesdk.widget.recyclerview.a;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: OpReorderer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    final a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpReorderer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        a.b a(int i, int i2, int i3, Object obj);

        void a(a.b bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<a.b> list) {
        List<a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        while (true) {
            int b = b(list2);
            if (b == -1) {
                return;
            } else {
                a(list2, b, b + 1);
            }
        }
    }

    private void a(List<a.b> list, int i, int i2) {
        List<a.b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a.b bVar = (a.b) ZeusTransformUtils.preCheckCast(list2.get(i), a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a.b bVar2 = (a.b) ZeusTransformUtils.preCheckCast(list2.get(i2), a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i3 = bVar2.a;
        if (i3 == 1) {
            c(list2, i, bVar, i2, bVar2);
        } else if (i3 == 2) {
            a(list2, i, bVar, i2, bVar2);
        } else {
            if (i3 != 4) {
                return;
            }
            b(list2, i, bVar, i2, bVar2);
        }
    }

    void a(List<a.b> list, int i, a.b bVar, int i2, a.b bVar2) {
        boolean z;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z2 = false;
        if (bVar.b < bVar.d) {
            if (bVar2.b == bVar.b && bVar2.d == bVar.d - bVar.b) {
                z = false;
                z2 = true;
            } else {
                z = false;
            }
        } else if (bVar2.b == bVar.d + 1 && bVar2.d == bVar.b - bVar.d) {
            z = true;
            z2 = true;
        } else {
            z = true;
        }
        if (bVar.d < bVar2.b) {
            bVar2.b--;
        } else if (bVar.d < bVar2.b + bVar2.d) {
            bVar2.d--;
            bVar.a = 2;
            bVar.d = 1;
            if (bVar2.d == 0) {
                list2.remove(i2);
                this.a.a(bVar2);
                return;
            }
            return;
        }
        a.b bVar3 = null;
        if (bVar.b <= bVar2.b) {
            bVar2.b++;
        } else if (bVar.b < bVar2.b + bVar2.d) {
            bVar3 = this.a.a(2, bVar.b + 1, (bVar2.b + bVar2.d) - bVar.b, null);
            bVar2.d = bVar.b - bVar2.b;
        }
        if (z2) {
            list2.set(i, bVar2);
            list2.remove(i2);
            this.a.a(bVar);
            return;
        }
        if (z) {
            if (bVar3 != null) {
                if (bVar.b > bVar3.b) {
                    bVar.b -= bVar3.d;
                }
                if (bVar.d > bVar3.b) {
                    bVar.d -= bVar3.d;
                }
            }
            if (bVar.b > bVar2.b) {
                bVar.b -= bVar2.d;
            }
            if (bVar.d > bVar2.b) {
                bVar.d -= bVar2.d;
            }
        } else {
            if (bVar3 != null) {
                if (bVar.b >= bVar3.b) {
                    bVar.b -= bVar3.d;
                }
                if (bVar.d >= bVar3.b) {
                    bVar.d -= bVar3.d;
                }
            }
            if (bVar.b >= bVar2.b) {
                bVar.b -= bVar2.d;
            }
            if (bVar.d >= bVar2.b) {
                bVar.d -= bVar2.d;
            }
        }
        list2.set(i, bVar2);
        if (bVar.b != bVar.d) {
            list2.set(i2, bVar);
        } else {
            list2.remove(i2);
        }
        if (bVar3 != null) {
            list2.add(i, bVar3);
        }
    }

    private void c(List<a.b> list, int i, a.b bVar, int i2, a.b bVar2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i3 = bVar.d < bVar2.b ? -1 : 0;
        if (bVar.b < bVar2.b) {
            i3++;
        }
        if (bVar2.b <= bVar.b) {
            bVar.b += bVar2.d;
        }
        if (bVar2.b <= bVar.d) {
            bVar.d += bVar2.d;
        }
        bVar2.b += i3;
        list2.set(i, bVar2);
        list2.set(i2, bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void b(java.util.List<com.bytedance.android.livesdk.widget.recyclerview.a.b> r8, int r9, com.bytedance.android.livesdk.widget.recyclerview.a.b r10, int r11, com.bytedance.android.livesdk.widget.recyclerview.a.b r12) {
        /*
            r7 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            java.util.List r8 = (java.util.List) r8
            int r0 = r10.d
            int r1 = r12.b
            r2 = 4
            r3 = 0
            r4 = 1
            if (r0 >= r1) goto L19
            int r0 = r12.b
            int r0 = r0 - r4
            r12.b = r0
            goto L32
        L19:
            int r0 = r10.d
            int r1 = r12.b
            int r5 = r12.d
            int r1 = r1 + r5
            if (r0 >= r1) goto L32
            int r0 = r12.d
            int r0 = r0 - r4
            r12.d = r0
            com.bytedance.android.livesdk.widget.recyclerview.m$a r0 = r7.a
            int r1 = r10.b
            java.lang.Object r5 = r12.c
            com.bytedance.android.livesdk.widget.recyclerview.a$b r0 = r0.a(r2, r1, r4, r5)
            goto L33
        L32:
            r0 = r3
        L33:
            int r1 = r10.b
            int r5 = r12.b
            if (r1 > r5) goto L3f
            int r1 = r12.b
            int r1 = r1 + r4
            r12.b = r1
            goto L60
        L3f:
            int r1 = r10.b
            int r5 = r12.b
            int r6 = r12.d
            int r5 = r5 + r6
            if (r1 >= r5) goto L60
            int r1 = r12.b
            int r3 = r12.d
            int r1 = r1 + r3
            int r3 = r10.b
            int r1 = r1 - r3
            com.bytedance.android.livesdk.widget.recyclerview.m$a r3 = r7.a
            int r5 = r10.b
            int r5 = r5 + r4
            java.lang.Object r4 = r12.c
            com.bytedance.android.livesdk.widget.recyclerview.a$b r3 = r3.a(r2, r5, r1, r4)
            int r2 = r12.d
            int r2 = r2 - r1
            r12.d = r2
        L60:
            r8.set(r11, r10)
            int r10 = r12.d
            if (r10 <= 0) goto L6b
            r8.set(r9, r12)
            goto L73
        L6b:
            r8.remove(r9)
            com.bytedance.android.livesdk.widget.recyclerview.m$a r10 = r7.a
            r10.a(r12)
        L73:
            if (r0 == 0) goto L78
            r8.add(r9, r0)
        L78:
            if (r3 == 0) goto L7d
            r8.add(r9, r3)
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.recyclerview.m.b(java.util.List, int, com.bytedance.android.livesdk.widget.recyclerview.a$b, int, com.bytedance.android.livesdk.widget.recyclerview.a$b):void");
    }

    private int b(List<a.b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = false;
        for (int size = list2.size() - 1; size >= 0; size--) {
            if (((a.b) ZeusTransformUtils.preCheckCast(list2.get(size), a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a != 8) {
                z = true;
            } else if (z) {
                return size;
            }
        }
        return -1;
    }
}
