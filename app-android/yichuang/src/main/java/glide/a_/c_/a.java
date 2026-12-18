package glide.a_.c_;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import java.io.IOException;

/* JADX WARN: Classes with same name are omitted:
  /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex
 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class a extends glide.a_.c_.f6.b {

    /* renamed from: a, reason: collision with root package name */
    public String f75060a;

    /* renamed from: d, reason: collision with root package name */
    public int f75063d;

    /* renamed from: e, reason: collision with root package name */
    public int f75064e;

    /* renamed from: f, reason: collision with root package name */
    public String f75065f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f75066g;

    /* renamed from: i, reason: collision with root package name */
    public d f75068i;

    /* renamed from: l, reason: collision with root package name */
    public g f75071l;

    /* renamed from: b, reason: collision with root package name */
    public int f75061b = 0;

    /* renamed from: c, reason: collision with root package name */
    public Bitmap f75062c = null;

    /* renamed from: j, reason: collision with root package name */
    public Thread f75069j = null;

    /* renamed from: k, reason: collision with root package name */
    public int f75070k = -1;

    /* renamed from: h, reason: collision with root package name */
    public final int f75067h = 2;

    public a(Bitmap bitmap) {
        this.f75066g = bitmap;
    }

    public a(String str) {
        this.f75065f = str;
    }

    @Override // glide.a_.c_.f6.b
    public final void c() {
        synchronized (this) {
            g gVar = this.f75071l;
            if (gVar != null) {
                gVar.b();
                this.f75071l = null;
            }
            Thread thread = this.f75069j;
            if (thread != null) {
                try {
                    thread.join(5000L);
                } catch (InterruptedException unused) {
                    this.f75062c = null;
                }
            }
            int i2 = this.f75070k;
            if (i2 != -1) {
                d1.f(i2);
                this.f75070k = -1;
            }
            Bitmap bitmap = this.f75062c;
            if (bitmap != null && this.f75067h == 1) {
                bitmap.recycle();
                this.f75062c = null;
            }
        }
    }

    public final Bitmap d(String str) {
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        if (decodeFile == null) {
            return null;
        }
        if (this.f75061b == 0) {
            return decodeFile;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f75061b);
        Bitmap createBitmap = Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
        decodeFile.recycle();
        return createBitmap;
    }

    public final void e(d dVar) {
        this.f75068i = dVar;
        if (this.f75067h != 2) {
            e2.a().b(new b(this));
            return;
        }
        Bitmap bitmap = this.f75066g;
        this.f75062c = bitmap;
        this.f75063d = bitmap.getWidth();
        this.f75064e = this.f75066g.getHeight();
        d dVar2 = this.f75068i;
        Bitmap bitmap2 = this.f75066g;
        dVar2.a(this, bitmap2 != null && !bitmap2.isRecycled() && this.f75066g.getWidth() > 0 && this.f75066g.getHeight() > 0);
    }

    public final boolean f() {
        Bitmap d2;
        String str = this.f75065f;
        this.f75060a = str;
        String v = c5.v(str);
        if (("jpg".equalsIgnoreCase(v) || "JPEG".equalsIgnoreCase(v) || "heic".equalsIgnoreCase(v)) ? h(this.f75065f) : false) {
            d2 = null;
        } else {
            try {
                d2 = d(this.f75065f);
                if (d2 == null) {
                    return false;
                }
                this.f75063d = d2.getWidth();
                this.f75064e = d2.getHeight();
            } catch (Exception unused) {
                s.d("not support this bitmap path:" + this.f75065f);
                return false;
            }
        }
        Bitmap bitmap = d2;
        int i2 = this.f75063d;
        int i3 = this.f75064e;
        if (i2 * i3 <= 2764800) {
            return i();
        }
        boolean z = i2 * i3 > 11520000;
        if (z) {
            l2 d3 = i2 > i3 ? c5.d(i2, i3, 1920, 1080) : c5.d(i2, i3, 1080, 1920);
            StringBuilder sb = new StringBuilder("input is big picture(");
            sb.append(this.f75063d);
            sb.append("x");
            sb.append(this.f75064e);
            sb.append(") ,scale size to: ");
            sb.append(d3.f75407a);
            sb.append(" x ");
            sb.append(d3.f75408b);
            sb.append(" Type:");
            sb.append(z ? " SOFT SCALE" : "GPU Scale");
            s.f(sb.toString());
            float f2 = d3.f75407a;
            this.f75063d = (int) f2;
            float f3 = d3.f75408b;
            this.f75064e = (int) f3;
            Thread thread = new Thread(new c(this, bitmap, this.f75065f, (int) f2, (int) f3));
            this.f75069j = thread;
            thread.start();
        } else if (bitmap == null) {
            return i();
        }
        return true;
    }

    public final int g() {
        Bitmap j2 = j();
        if (j2 == null) {
            s.d("LSOBitmapAsset getBitmapTexId error. getBitmap is null....");
            return -1;
        }
        this.f75070k = d1.b(j2, -1, false);
        if (j2.getWidth() * j2.getHeight() <= this.f75063d * this.f75064e) {
            return this.f75070k;
        }
        g gVar = this.f75071l;
        if (gVar != null) {
            gVar.b();
        }
        g gVar2 = new g(this.f75063d, this.f75064e, c5.q(this.f75063d), c5.q(this.f75064e));
        this.f75071l = gVar2;
        return gVar2.a(this.f75070k);
    }

    public final boolean h(String str) {
        ExifInterface exifInterface;
        int i2;
        try {
            exifInterface = new ExifInterface(str);
        } catch (IOException unused) {
            exifInterface = null;
        }
        if (exifInterface != null) {
            int parseInt = Integer.parseInt(exifInterface.getAttribute("ImageWidth"));
            int parseInt2 = Integer.parseInt(exifInterface.getAttribute("ImageLength"));
            int attributeInt = exifInterface.getAttributeInt("Orientation", 0);
            this.f75063d = parseInt;
            this.f75064e = parseInt2;
            if (attributeInt != 3) {
                if (attributeInt == 6) {
                    i2 = 90;
                } else if (attributeInt != 8) {
                    this.f75061b = 0;
                } else {
                    i2 = 270;
                }
                this.f75061b = i2;
                this.f75063d = parseInt2;
                this.f75064e = parseInt;
            } else {
                this.f75061b = 180;
            }
        }
        return this.f75063d > 0 && this.f75064e > 0;
    }

    public final boolean i() {
        Bitmap d2 = d(this.f75060a);
        if (d2 != null) {
            this.f75062c = d2;
            this.f75063d = d2.getWidth();
            int height = d2.getHeight();
            this.f75064e = height;
            if (this.f75063d > 0 && height > 0) {
                return true;
            }
        }
        return false;
    }

    public final Bitmap j() {
        synchronized (this) {
            Bitmap bitmap = this.f75062c;
            if (bitmap != null && !bitmap.isRecycled()) {
                return this.f75062c;
            }
            Thread thread = this.f75069j;
            if (thread != null) {
                try {
                    thread.join(5000L);
                } catch (InterruptedException unused) {
                    this.f75062c = null;
                }
            }
            if (this.f75062c == null && this.f75060a != null) {
                s.k("get bitmap empty. current decode from path to display,path:" + this.f75060a + " size:" + this.f75063d + "x" + this.f75064e);
                this.f75062c = d(this.f75060a);
            }
            return this.f75062c;
        }
    }
}
