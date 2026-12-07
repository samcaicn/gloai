package com.yunke.rpa.capture;
public final class ScreenShotService extends android.app.Service {
    private final String a;
    private android.media.projection.MediaProjection b;

    public ScreenShotService()
    {
        this.a = com.yunke.rpa.capture.ScreenShotService.getSimpleName();
        return;
    }

    private final android.media.projection.MediaProjection a(int p4, android.content.Intent p5)
    {
        String v0_1;
        String v0_3 = this.getSystemService("media_projection");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        int v4_2 = ((android.media.projection.MediaProjectionManager) v0_3).getMediaProjection(p4, p5);
        String v5_1 = this.a;
        if (v4_2 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("getMediaProjection mMediaProjection!=null ");
        v1_1.append(v0_1);
        com.yunke.util.j.a(v5_1, v1_1.toString());
        if (v4_2 == 0) {
            return 0;
        } else {
            return v4_2;
        }
    }

    public final String b()
    {
        return this.a;
    }

    public android.os.IBinder onBind(android.content.Intent p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("An operation is not implemented: ");
        v0_1.append("Not yet implemented");
        throw new kotlin.NotImplementedError(v0_1.toString());
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.common.utils.x.d(this);
        return;
    }

    public int onStartCommand(android.content.Intent p9, int p10, int p11)
    {
        if (p9 != 0) {
            String v5_0;
            int v1 = 0;
            String v0_4 = p9.getIntExtra("code", 0);
            String v2_3 = ((android.content.Intent) p9.getParcelableExtra("data"));
            String v3_2 = this.a;
            if (v2_3 == null) {
                v5_0 = 0;
            } else {
                v5_0 = 1;
            }
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("resultCode=");
            v6_1.append(v0_4);
            v6_1.append(" resultData!=null ");
            v6_1.append(v5_0);
            com.yunke.util.j.a(v3_2, v6_1.toString());
            if ((v0_4 == -1) && (v2_3 != null)) {
                String v0_1 = this.a(v0_4, v2_3);
                this.b = v0_1;
                String v2_0 = this.a;
                if (v0_1 != null) {
                    v1 = 1;
                }
                String v0_3 = new StringBuilder();
                v0_3.append("mMediaProjection!=null ");
                v0_3.append(v1);
                com.yunke.util.j.a(v2_0, v0_3.toString());
            }
        }
        return super.onStartCommand(p9, p10, p11);
    }
}
