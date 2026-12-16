package com.baidu.tiny.yu.nz.yu;

import ab.yu.yu.yu.d;
import ab.yu.yu.yu.g;
import android.content.Context;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.P.c;
import com.baidu.tiny.yu.nz.f;
import com.baidu.tiny.yu.nz.j;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    private static List<c> a = new LinkedList();

    public static List<c> a() {
        return a;
    }

    public static void a(Context context, ArrayList<c> arrayList) {
        InputStream inputStream;
        ab.yu.yu.ab.a.c(Tiny.TAG, "loadInnerPluginInfo");
        try {
            inputStream = context.getAssets().open("inner-plugins-builtin.xml");
        } catch (FileNotFoundException e) {
            inputStream = null;
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            String a2 = d.a(inputStream, ab.yu.yu.yu.b.a);
            a = f.a(a2);
            if (arrayList != null) {
                arrayList.addAll(a);
                ab.yu.yu.ab.a.c(Tiny.TAG, "addAll parsed plugins");
            }
            if (j.a(context).isEmpty()) {
                j.a(context, a2);
                ab.yu.yu.ab.a.c(Tiny.TAG, "set query cache");
            }
        } catch (FileNotFoundException e2) {
            ab.yu.yu.ab.a.b(Tiny.TAG, "inner-plugins-builtin.xml not found");
            g.a(inputStream);
        } catch (Throwable th2) {
            th = th2;
            ab.yu.yu.ab.a.a(Tiny.TAG, th.getMessage(), th);
            g.a(inputStream);
        }
        g.a(inputStream);
    }
}
