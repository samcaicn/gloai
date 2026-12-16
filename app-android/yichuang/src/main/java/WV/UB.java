package WV;

import android.media.NotProvisionedException;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.UUID;
import org.chromium.base.Callback;
import org.chromium.media.MediaDrmBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UB implements Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ MediaDrmBridge c;

    public /* synthetic */ UB(MediaDrmBridge mediaDrmBridge, long j, int i) {
        this.a = i;
        this.b = j;
        this.c = mediaDrmBridge;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [long] */
    /* JADX WARN: Type inference failed for: r1v6, types: [long] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, org.chromium.media.MediaDrmBridge] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [org.chromium.media.MediaDrmBridge] */
    /* JADX WARN: Type inference failed for: r7v4, types: [org.chromium.media.MediaDrmBridge] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        ?? r1;
        long j = this.b;
        switch (this.a) {
            case 0:
                C1208iC c1208iC = (C1208iC) obj;
                ?? r7 = this.c;
                if (c1208iC == null) {
                    UUID uuid = MediaDrmBridge.l;
                    byte[] bArr = new byte[0];
                    r7.o(j, new C1208iC(bArr, bArr, null));
                    return;
                }
                long j2 = this.b;
                UUID uuid2 = MediaDrmBridge.l;
                Log.i("cr_media", "loadSession(" + c1208iC + ")");
                try {
                    byte[] q = r7.q();
                    if (q == null) {
                        r7.n(j2, "Failed to open session to load license.", 1100005L);
                        r7 = r7;
                    } else {
                        C1335kC c1335kC = r7.g;
                        C1271jC a = c1335kC.a(c1208iC);
                        c1208iC.b = q;
                        c1335kC.b.put(ByteBuffer.wrap(q), a);
                        C1271jC a2 = r7.g.a(c1208iC);
                        if (a2 == null) {
                            r7.n(j2, "Internal error: No info for session: ".concat(String.valueOf(c1208iC)), 1100002L);
                            r7 = r7;
                        } else {
                            int i = a2.c;
                            r1 = 3;
                            r1 = 3;
                            int i2 = 0;
                            try {
                                if (i == 3) {
                                    Log.w("cr_media", "Persistent license is waiting for release ack.");
                                    r7.o(j2, c1208iC);
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(new MediaDrmBridge.KeyStatus(MediaDrmBridge.m, 1));
                                    Object[] array = arrayList.toArray();
                                    boolean j3 = r7.j();
                                    r7 = r7;
                                    if (j3) {
                                        r1 = j2;
                                        j2 = r7.c;
                                        r7 = 1;
                                        try {
                                            J.N.VJOOOZZ(1, j2, r7, c1208iC.a, array, false, true);
                                        } catch (NotProvisionedException e) {
                                            e = e;
                                            r7 = r7;
                                            r7.m(c1208iC, r1, e);
                                            return;
                                        } catch (IllegalStateException e2) {
                                            e = e2;
                                            r7 = r7;
                                            r7.m(c1208iC, r1, e);
                                            return;
                                        }
                                    }
                                } else {
                                    r7.k = new C0948eC(c1208iC);
                                    r7.a.restoreKeys(c1208iC.b, c1208iC.c);
                                    r7.o(j2, c1208iC);
                                    ArrayList arrayList2 = r7.k.b;
                                    int size = arrayList2.size();
                                    while (i2 < size) {
                                        Object obj2 = arrayList2.get(i2);
                                        i2++;
                                        ((Runnable) obj2).run();
                                    }
                                    arrayList2.clear();
                                    r7.k = null;
                                    r7 = r7;
                                }
                            } catch (NotProvisionedException e3) {
                                e = e3;
                            } catch (IllegalStateException e4) {
                                e = e4;
                            }
                        }
                    }
                    return;
                } catch (NotProvisionedException e5) {
                    e = e5;
                    r1 = j2;
                } catch (IllegalStateException e6) {
                    e = e6;
                    r1 = j2;
                }
            default:
                if (!((Boolean) obj).booleanValue()) {
                    Log.w("cr_media", "Failed to clear persistent storage for non-exist license");
                }
                UUID uuid3 = MediaDrmBridge.l;
                MediaDrmBridge mediaDrmBridge = this.c;
                mediaDrmBridge.getClass();
                byte[] bArr2 = new byte[0];
                mediaDrmBridge.o(j, new C1208iC(bArr2, bArr2, null));
                return;
        }
    }
}
