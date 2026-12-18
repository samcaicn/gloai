package glide.w_.a.h;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.six.common.photos.PhotoBean;
import glide.w_.a.m.e;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: AlbumModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {

    /* renamed from: f, reason: collision with root package name */
    public static final LinkedHashMap<String, List<PhotoBean>> f417f = new LinkedHashMap<>();
    public static final List<PhotoBean> g = new ArrayList();
    public final List<PhotoBean> a = new ArrayList();
    public final List<PhotoBean> b = new ArrayList();
    public final List<String> c = new ArrayList();
    public Thread d;
    public String e;

    /* compiled from: AlbumModel.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ InterfaceC0237b b;

        public a(Context context, InterfaceC0237b interfaceC0237b) {
            this.a = context;
            this.b = interfaceC0237b;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.c.clear();
            b.f417f.clear();
            b.g.clear();
            b.this.k(this.a, this.b);
            InterfaceC0237b interfaceC0237b = this.b;
            if (interfaceC0237b != null) {
                interfaceC0237b.a();
            }
        }
    }

    /* compiled from: AlbumModel.java */
    /* renamed from: glide.w_.a.h.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0237b {
        void a();

        void b();
    }

    public static void e(List<PhotoBean> list) {
        List<PhotoBean> list2 = g;
        list2.clear();
        list2.addAll(list);
    }

    public LinkedHashMap<String, List<PhotoBean>> f() {
        return f417f;
    }

    public String g() {
        return this.e;
    }

    public List<PhotoBean> h() {
        return this.a;
    }

    public List<PhotoBean> i() {
        return this.b;
    }

    public List<PhotoBean> j() {
        return g;
    }

    public final void k(Context context, InterfaceC0237b interfaceC0237b) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = Build.VERSION.SDK_INT;
        glide.w_.a.m.a.b("aaxx", "initAlbum:");
        Cursor query = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), i5 >= 16 ? new String[]{"_id", "_data", "_display_name", "date_modified", "mime_type", "width", "height", "_size", "duration"} : new String[]{"_id", "_data", "_display_name", "date_modified", "mime_type", "_size", "duration"}, "(media_type=? OR media_type=?) AND _size>0", new String[]{String.valueOf(1), String.valueOf(3)}, "date_modified DESC");
        this.e = "所有图片/视频";
        if (!c.c) {
            this.e = "所有视频";
        }
        if (!c.a) {
            this.e = "所有图片";
        }
        f417f.put(this.e, g);
        if (query != null) {
            while (query.moveToNext()) {
                if (this.d.isInterrupted()) {
                    query.close();
                    return;
                }
                int columnIndex = query.getColumnIndex("_data");
                int columnIndex2 = query.getColumnIndex("_display_name");
                int columnIndex3 = query.getColumnIndex("date_modified");
                int columnIndex4 = query.getColumnIndex("mime_type");
                int columnIndex5 = query.getColumnIndex("_size");
                int columnIndex6 = query.getColumnIndex("duration");
                if (i5 >= 16) {
                    i = query.getColumnIndex("width");
                    i2 = query.getColumnIndex("height");
                } else {
                    i = 0;
                    i2 = 0;
                }
                String string = query.getString(columnIndex);
                String string2 = query.getString(columnIndex2);
                long j = query.getLong(columnIndex3);
                String string3 = query.getString(columnIndex4);
                long j2 = query.getLong(columnIndex5);
                long j3 = query.getLong(columnIndex6);
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string3)) {
                    boolean contains = string3.contains("video");
                    boolean contains2 = string3.contains("image");
                    if (c.a || !contains) {
                        if (contains2) {
                            String lowerCase = string.toLowerCase();
                            if (c.b || !lowerCase.endsWith("gif")) {
                                if (c.c || e.v(lowerCase)) {
                                    if (lowerCase.endsWith("webp")) {
                                    }
                                }
                            }
                        }
                        if (!string.toLowerCase().endsWith("3gp") && !string.toLowerCase().endsWith("avi") && !string.toLowerCase().endsWith("flv") && !string.toLowerCase().endsWith("mpg") && !string.toLowerCase().endsWith("webm") && !string.toLowerCase().endsWith("wmv") && !string.toLowerCase().endsWith("mkv")) {
                            if (contains || i5 < 16) {
                                i3 = 0;
                                i4 = 0;
                            } else {
                                i3 = query.getInt(i);
                                i4 = query.getInt(i2);
                            }
                            File file = new File(string);
                            if (file.exists() && file.isFile()) {
                                PhotoBean photoBean = new PhotoBean(string2, string, j, i3, i4, j2, j3, string3);
                                try {
                                    g.add(photoBean);
                                    if (contains2) {
                                        this.a.add(photoBean);
                                    }
                                    if (contains) {
                                        this.b.add(photoBean);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                String name = file.getParentFile().getName();
                                Iterator it = new ArrayList(this.c).iterator();
                                boolean z = false;
                                while (it.hasNext()) {
                                    if (((String) it.next()).equals(name)) {
                                        z = true;
                                    }
                                }
                                if (z) {
                                    List<PhotoBean> list = f417f.get(name);
                                    if (list != null) {
                                        list.add(photoBean);
                                    }
                                } else {
                                    try {
                                        this.c.add(name);
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(photoBean);
                                        f417f.put(name, arrayList);
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (g.size() % 100 == 0 && interfaceC0237b != null) {
                                    interfaceC0237b.b();
                                }
                            }
                        }
                    }
                }
            }
            f417f.put(this.e, g);
            query.close();
        }
    }

    public synchronized void l(Context context, InterfaceC0237b interfaceC0237b) {
        Thread thread = new Thread(new a(context, interfaceC0237b));
        this.d = thread;
        thread.start();
    }

    public void m() {
        Thread thread = this.d;
        if (thread == null || !thread.isAlive()) {
            return;
        }
        this.d.interrupt();
    }
}
