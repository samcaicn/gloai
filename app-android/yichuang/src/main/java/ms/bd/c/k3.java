package ms.bd.c;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k3 {
    private static k3 a;
    private Context b;
    private List<Integer> c;

    private k3(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = ZeusTransformUtils.wrapperContext(null, "com.byted.broadcast.lite");
        this.c = new ArrayList();
        this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public static k3 a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (a == null) {
            synchronized (k3.class) {
                if (a == null) {
                    a = new k3(context2);
                }
            }
        }
        return a;
    }

    public int a() {
        if (ZeusTransformUtils.registerReceiver(this.b, null, new IntentFilter((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "f2ac70", new byte[]{118, 62, 22, 5, 7, 46, 97, 93, 57, 61, 99, 53, 28, 3, 70, 38, 102, 7, 57, 60, 121, 126, 48, 54, 60, 19, 64, 33, 9, 12, 84, 24, 51, 57, 47, 2, 65}), String.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite") == null) {
            return -1;
        }
        return Math.round(((r0.getIntExtra((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "7ebc19", new byte[]{42, 98, 7, 18, 2}), String.class, "com.byted.broadcast.lite"), -1) / r0.getIntExtra((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "3d6382", new byte[]{49, 101, 68, 75, 2}), String.class, "com.byted.broadcast.lite"), -1)) * 100.0f) * 10.0f) / 10;
    }

    public int b() {
        Intent registerReceiver = ZeusTransformUtils.registerReceiver(this.b, null, new IntentFilter((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "9a57cb", new byte[]{41, 109, 66, 81, 83, 124, 62, 14, 109, 105, 60, 102, 72, 87, 18, 116, 57, 84, 109, 104, 38, 45, 100, 98, 104, 65, 31, 114, 93, 88, 11, 75, 103, 109, 123, 80, 30}), String.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite");
        if (registerReceiver == null) {
            return -1;
        }
        int intExtra = registerReceiver.getIntExtra((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "5a558e", new byte[]{55, 119, 71, 85, 18, 97}), String.class, "com.byted.broadcast.lite"), -1);
        return (intExtra == 2 || intExtra == 5) ? 1 : 0;
    }

    public int c() {
        Intent registerReceiver = ZeusTransformUtils.registerReceiver(this.b, null, new IntentFilter((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "3b758e", new byte[]{35, 110, 64, 83, 8, 123, 52, 13, 111, 107, 54, 101, 74, 85, 73, 115, 51, 87, 111, 106, 44, 46, 102, 96, 51, 70, 21, 113, 95, 90, 1, 72, 101, 111, 32, 87, 20}), String.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite");
        if (registerReceiver == null) {
            return -1;
        }
        return registerReceiver.getIntExtra((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "1f62df", new byte[]{48, 104, 80, 65, 92, 116, 54}), String.class, "com.byted.broadcast.lite"), -1);
    }

    public void d() {
        int i;
        int c;
        int a2;
        try {
            synchronized (this) {
                c = c();
                a2 = a();
            }
            i = (c * 10000) + a2;
        } catch (Exception unused) {
            i = -10001;
        }
        Integer valueOf = Integer.valueOf(i);
        if (valueOf == null) {
            return;
        }
        this.c.add(valueOf);
        try {
            int size = this.c.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.c.subList(size - 10, size));
                this.c.clear();
                this.c = arrayList;
            }
        } catch (Throwable unused2) {
        }
    }

    public synchronized int[] e() {
        int size = this.c.size();
        if (size <= 0) {
            return new int[0];
        }
        if (size == 1) {
            return new int[]{((Integer) ZeusTransformUtils.preCheckCast(this.c.get(0), Integer.class, "com.byted.broadcast.lite")).intValue()};
        }
        try {
            List<Integer> list = this.c;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List<Integer> subList = list.subList(i, size);
            int[] iArr = new int[subList.size()];
            for (int i2 = 0; i2 < subList.size(); i2++) {
                iArr[i2] = ((Integer) ZeusTransformUtils.preCheckCast(subList.get(i2), Integer.class, "com.byted.broadcast.lite")).intValue();
            }
            return iArr;
        } catch (Throwable unused) {
            return new int[0];
        }
    }

    public int f() {
        Intent registerReceiver = ZeusTransformUtils.registerReceiver(this.b, null, new IntentFilter((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "0db595", new byte[]{32, 104, 21, 83, 9, 43, 55, 11, 58, 107, 53, 99, 31, 85, 72, 35, 48, 81, 58, 106, 47, 40, 51, 96, 50, 22, 22, 119, 10, 90, 2, 78, 48, 111, 33, 7, 23}), String.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite");
        if (registerReceiver == null) {
            return -1;
        }
        return registerReceiver.getIntExtra((String) ZeusTransformUtils.preCheckCast(l.a(MediaPlayer.MEDIA_INFO_DUMMY_PLAYER_SESSON_STOP, 0, 0L, "260fad", new byte[]{43, 49, 66, 30, 74, 123}), String.class, "com.byted.broadcast.lite"), -1);
    }
}
