package f.a.c;

import android.media.MediaExtractor;
import android.media.MediaFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class r4 {
    public String a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public int f550c;

    /* renamed from: d, reason: collision with root package name */
    public long f551d;

    /* renamed from: e, reason: collision with root package name */
    public int f552e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f553f = false;

    public r4(String str) {
        this.a = str;
    }

    public final boolean a() {
        try {
            MediaExtractor mediaExtractor = new MediaExtractor();
            mediaExtractor.setDataSource(this.a);
            int i = 0;
            while (true) {
                if (i >= mediaExtractor.getTrackCount()) {
                    break;
                }
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i);
                if (trackFormat.getString("mime").startsWith("video/")) {
                    this.b = trackFormat.getInteger("width");
                    this.f550c = trackFormat.getInteger("height");
                    this.f551d = trackFormat.getLong("durationUs");
                    trackFormat.getInteger("frame-rate");
                    this.f552e = 0;
                    try {
                        this.f552e = trackFormat.getInteger("rotation-degrees");
                    } catch (Exception unused) {
                    }
                    mediaExtractor.selectTrack(i);
                    this.f553f = true;
                    break;
                }
                i++;
            }
            mediaExtractor.release();
            return this.f550c > 0 && this.b > 0;
        } catch (Exception unused2) {
            s.d("video Error. MCodecInfo error. " + this.a);
            return false;
        }
    }

    public final boolean b() {
        return this.f553f && this.b > 0 && this.f550c > 0;
    }
}
