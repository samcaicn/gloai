package com.tencent.liteav.videobase.videobase;

import androidx.annotation.NonNull;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class e {
    private final Map<com.tencent.liteav.videobase.videobase.a, h> a = new HashMap();
    private com.tencent.liteav.videobase.frame.e b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a {
        void onFrameConverted(int i, PixelFrame pixelFrame);
    }

    public final void a(com.tencent.liteav.videobase.videobase.a aVar, GLConstants.PixelBufferType pixelBufferType, GLConstants.PixelFormatType pixelFormatType, int i, a aVar2) {
        h hVar = this.a.get(aVar);
        if (hVar == null) {
            hVar = new h(aVar);
            com.tencent.liteav.videobase.frame.e eVar = this.b;
            if (eVar != null) {
                hVar.a(eVar);
            }
            this.a.put(aVar, hVar);
        }
        List<h.a> list = hVar.e.get(pixelFormatType);
        if (list == null) {
            list = new ArrayList<>();
            hVar.e.put(pixelFormatType, list);
        }
        for (h.a aVar3 : list) {
            if (aVar3.b == i && aVar3.c == aVar2) {
                return;
            }
        }
        list.add(new h.a(pixelBufferType, i, aVar2));
    }

    public final void a(int i, a aVar) {
        ArrayList<com.tencent.liteav.videobase.videobase.a> arrayList = new ArrayList();
        for (Map.Entry<com.tencent.liteav.videobase.videobase.a, h> entry : this.a.entrySet()) {
            entry.getValue().a(i, aVar);
            if (!(!entry.getValue().e.isEmpty())) {
                arrayList.add(entry.getKey());
            }
        }
        for (com.tencent.liteav.videobase.videobase.a aVar2 : arrayList) {
            h hVar = this.a.get(aVar2);
            if (hVar != null) {
                hVar.a();
            }
            this.a.remove(aVar2);
        }
    }

    public final void a(@NonNull com.tencent.liteav.videobase.frame.e eVar) {
        this.b = eVar;
        Iterator<h> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a(eVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe A[EDGE_INSN: B:85:0x00fe->B:40:0x00fe BREAK  A[LOOP:1: B:33:0x00ea->B:37:0x00fb], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r25, com.tencent.liteav.videobase.frame.d r27) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videobase.videobase.e.a(long, com.tencent.liteav.videobase.frame.d):void");
    }

    public final void a() {
        Iterator<h> it = this.a.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }
}
