package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioLayerUIHelper$ensureImageLocal$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $imagePath;
    final synthetic String $localPath;
    int label;

    public StudioLayerUIHelper$ensureImageLocal$1(String p1, String p2, kotlin.coroutines.c p3)
    {
        this.$imagePath = p1;
        this.$localPath = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$ensureImageLocal$1(this.$imagePath, this.$localPath, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioLayerUIHelper$ensureImageLocal$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v5_2 = new IllegalStateException;
            v5_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_2;
        } else {
            int v5_4;
            kotlin.e.b(p6);
            Throwable v6_2 = new java.net.URL(this.$imagePath).openConnection();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2, "null cannot be cast to non-null type java.net.HttpURLConnection");
            Throwable v6_3 = ((java.net.HttpURLConnection) v6_2);
            v6_3.setConnectTimeout(10000);
            v6_3.setReadTimeout(30000);
            if (v6_3.getResponseCode() != 200) {
                int v5_1 = v6_3.getResponseCode();
                Throwable v6_5 = new StringBuilder();
                v6_5.append("restoreImage: HTTP ");
                v6_5.append(v5_1);
                v5_4 = android.util.Log.e("IMG_FIX", v6_5.toString());
            } else {
                Throwable v0_7 = new java.io.File(this.$localPath);
                int v5_6 = v0_7.getParentFile();
                if (v5_6 != 0) {
                    d4.a.a(v5_6.mkdirs());
                }
                v5_4 = v6_3.getInputStream();
                try {
                    Throwable v6_8 = new java.io.FileOutputStream(v0_7);
                    try {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                        kotlin.io.a.b(v5_4, v6_8, 0, 2, 0);
                    } catch (Throwable v0_8) {
                        try {
                            throw v0_8;
                        } catch (Throwable v1_2) {
                            kotlin.io.b.a(v6_8, v0_8);
                            throw v1_2;
                        }
                    }
                    kotlin.io.b.a(v6_8, 0);
                    kotlin.io.b.a(v5_4, 0);
                    int v5_8 = v0_7.length();
                    Throwable v0_10 = new StringBuilder();
                    v0_10.append("restoreImage: download OK ");
                    v0_10.append(v5_8);
                    v0_10.append(" bytes");
                    v5_4 = android.util.Log.d("IMG_FIX", v0_10.toString());
                } catch (Throwable v6_9) {
                    try {
                        throw v6_9;
                    } catch (Throwable v0_11) {
                        kotlin.io.b.a(v5_4, v6_9);
                        throw v0_11;
                    }
                }
            }
            return d4.a.c(v5_4);
        }
    }
}
