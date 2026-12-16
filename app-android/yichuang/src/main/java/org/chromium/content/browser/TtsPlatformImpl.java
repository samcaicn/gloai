package org.chromium.content.browser;

import WV.AbstractC0721ah;
import WV.C1419lW;
import WV.C1547nW;
import WV.C1739qW;
import WV.C1802rW;
import android.speech.tts.TextToSpeech;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TtsPlatformImpl {
    public long a;
    public final C1739qW b;
    public final HashMap c;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.qW, java.lang.Object] */
    public TtsPlatformImpl(long j) {
        this.a = j;
        ?? obj = new Object();
        obj.f = j;
        obj.c = false;
        TextToSpeech textToSpeech = new TextToSpeech(AbstractC0721ah.a, new C1547nW(obj, 0));
        obj.a = textToSpeech;
        this.b = obj;
        this.c = new HashMap();
        textToSpeech.setOnUtteranceProgressListener(new C1419lW(this));
    }

    public static TtsPlatformImpl create(long j) {
        return new TtsPlatformImpl(j);
    }

    public final void destroy() {
        this.a = 0L;
    }

    public final int getVoiceCount() {
        return this.b.b.size();
    }

    public final String getVoiceLanguage(int i) {
        return ((C1802rW) this.b.b.get(i)).b;
    }

    public final String getVoiceName(int i) {
        return ((C1802rW) this.b.b.get(i)).a;
    }

    public final boolean isInitialized() {
        return this.b.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    /* JADX WARN: Type inference failed for: r1v8, types: [WV.mW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [WV.qW, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean speak(int r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, float r13, float r14, float r15) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.content.browser.TtsPlatformImpl.speak(int, java.lang.String, java.lang.String, java.lang.String, float, float, float):boolean");
    }

    public final void stop() {
        C1739qW c1739qW = this.b;
        if (c1739qW.c) {
            c1739qW.a.stop();
        }
        if (c1739qW.e != null) {
            c1739qW.e = null;
        }
        Iterator it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            C1739qW c1739qW2 = (C1739qW) ((Map.Entry) it.next()).getValue();
            if (c1739qW2.c) {
                c1739qW2.a.stop();
            }
            if (c1739qW2.e != null) {
                c1739qW2.e = null;
            }
        }
    }
}
