package org.chromium.content.browser;

import WV.C1339kG;
import WV.C1403lG;
import java.util.Arrays;
import java.util.HashSet;
import org.chromium.content_public.browser.MediaSession;
import org.chromium.services.media_session.MediaImage;
import org.chromium.services.media_session.MediaMetadata;
import org.chromium.services.media_session.MediaPosition;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class MediaSessionImpl extends MediaSession {
    public C1403lG a;
    public C1339kG b;

    /* JADX WARN: Type inference failed for: r1v1, types: [org.chromium.content.browser.MediaSessionImpl, java.lang.Object] */
    public static MediaSessionImpl create(long j) {
        ?? obj = new Object();
        C1403lG c1403lG = new C1403lG();
        obj.a = c1403lG;
        obj.b = new C1339kG(c1403lG);
        return obj;
    }

    public final boolean hasObservers() {
        boolean z;
        if (this.a.c == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final void mediaSessionActionsChanged(int[] iArr) {
        HashSet hashSet = new HashSet();
        for (int i : iArr) {
            hashSet.add(Integer.valueOf(i));
        }
        C1339kG c1339kG = this.b;
        c1339kG.b();
        if (!c1339kG.hasNext()) {
            return;
        }
        c1339kG.next().getClass();
        throw new ClassCastException();
    }

    public final void mediaSessionArtworkChanged(MediaImage[] mediaImageArr) {
        Arrays.asList(mediaImageArr);
        C1339kG c1339kG = this.b;
        c1339kG.b();
        if (!c1339kG.hasNext()) {
            return;
        }
        c1339kG.next().getClass();
        throw new ClassCastException();
    }

    public final void mediaSessionDestroyed() {
        C1339kG c1339kG = this.b;
        c1339kG.b();
        if (!c1339kG.hasNext()) {
            c1339kG.b();
            if (!c1339kG.hasNext()) {
                this.a.clear();
                return;
            } else {
                c1339kG.next().getClass();
                throw new ClassCastException();
            }
        }
        c1339kG.next().getClass();
        throw new ClassCastException();
    }

    public final void mediaSessionMetadataChanged(MediaMetadata mediaMetadata) {
        C1339kG c1339kG = this.b;
        c1339kG.b();
        if (!c1339kG.hasNext()) {
            return;
        }
        c1339kG.next().getClass();
        throw new ClassCastException();
    }

    public final void mediaSessionPositionChanged(MediaPosition mediaPosition) {
        C1339kG c1339kG = this.b;
        c1339kG.b();
        if (!c1339kG.hasNext()) {
            return;
        }
        c1339kG.next().getClass();
        throw new ClassCastException();
    }

    public final void mediaSessionStateChanged(boolean z, boolean z2) {
        C1339kG c1339kG = this.b;
        c1339kG.b();
        if (!c1339kG.hasNext()) {
            return;
        }
        c1339kG.next().getClass();
        throw new ClassCastException();
    }
}
